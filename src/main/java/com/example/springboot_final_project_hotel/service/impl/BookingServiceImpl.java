package com.example.springboot_final_project_hotel.service.impl;

import com.example.springboot_final_project_hotel.entity.Booking;
import com.example.springboot_final_project_hotel.entity.Room;
import com.example.springboot_final_project_hotel.entity.User;
import com.example.springboot_final_project_hotel.exception.ClientException;
import com.example.springboot_final_project_hotel.exception.NotFoundException;
import com.example.springboot_final_project_hotel.kafka.StatsEventProducer;
import com.example.springboot_final_project_hotel.kafka.event.RoomBookedEvent;
import com.example.springboot_final_project_hotel.mapper.BookingMapper;
import com.example.springboot_final_project_hotel.repository.BookingRepository;
import com.example.springboot_final_project_hotel.repository.RoomRepository;
import com.example.springboot_final_project_hotel.repository.UserRepository;
import com.example.springboot_final_project_hotel.service.BookingService;
import com.example.springboot_final_project_hotel.web.model.BookingRequest;
import com.example.springboot_final_project_hotel.web.model.BookingResponse;
import com.example.springboot_final_project_hotel.web.model.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;


@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    private final UserRepository userRepository;
    private final BookingMapper bookingMapper;
    private final StatsEventProducer statsEventProducer;

    @Override
    @Transactional
    public BookingResponse book(BookingRequest request) {
        validateDates(request.getCheckIn(), request.getCheckOut());

        Room room = roomRepository.findById(request.getRoomId())
                .orElseThrow(() -> new NotFoundException("Room not found: id=" + request.getRoomId()));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new NotFoundException("User not found: id=" + request.getUserId()));

        boolean busy = bookingRepository.existsOverlappingBooking(
                room.getId(), request.getCheckIn(), request.getCheckOut()
        );
        if (busy) {
            throw new ClientException("Room is not available for the selected dates");
        }

        Booking booking = Booking.builder()
                .room(room)
                .user(user)
                .checkIn(request.getCheckIn())
                .checkOut(request.getCheckOut())
                .createdAt(Instant.now())
                .build();

        Booking saved = bookingRepository.save(booking);

        statsEventProducer.sendRoomBooked(
                new RoomBookedEvent(
                        user.getId(),
                        saved.getCheckIn(),
                        saved.getCheckOut(),
                        Instant.now()
                )
        );

        return bookingMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<BookingResponse> getAll(int page, int size) {
        Page<Booking> pageResult =
                bookingRepository.findAll(PageRequest.of(page, size));

        return new PageResponse<>(
                pageResult.getContent().stream()
                        .map(bookingMapper::toResponse)
                        .toList(),
                pageResult.getNumber(),
                pageResult.getSize(),
                pageResult.getTotalElements(),
                pageResult.getTotalPages(),
                pageResult.isFirst(),
                pageResult.isLast()
        );
    }

    private void validateDates(LocalDate checkIn, LocalDate checkOut) {
        if (checkIn == null || checkOut == null) {
            throw new ClientException("checkIn and checkOut are required");
        }
        if (!checkIn.isBefore(checkOut)) {
            throw new ClientException("checkIn must be before checkOut");
        }
    }
}
