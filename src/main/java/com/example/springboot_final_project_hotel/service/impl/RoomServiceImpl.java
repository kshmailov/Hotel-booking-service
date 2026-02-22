package com.example.springboot_final_project_hotel.service.impl;

import com.example.springboot_final_project_hotel.entity.Room;
import com.example.springboot_final_project_hotel.exception.NotFoundException;
import com.example.springboot_final_project_hotel.mapper.RoomMapper;
import com.example.springboot_final_project_hotel.repository.HotelRepository;
import com.example.springboot_final_project_hotel.repository.RoomRepository;
import com.example.springboot_final_project_hotel.service.RoomService;
import com.example.springboot_final_project_hotel.spec.RoomSpecifications;
import com.example.springboot_final_project_hotel.web.model.PageResponse;
import com.example.springboot_final_project_hotel.web.model.RoomResponse;
import com.example.springboot_final_project_hotel.web.model.UpsertRoomRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;

@Service
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;
    private final HotelRepository hotelRepository;
    private final RoomMapper roomMapper;

    @Override
    @Transactional(readOnly = true)
    public RoomResponse getById(Long id) {
        return roomRepository.findById(id)
                .map(roomMapper::toResponse)
                .orElseThrow(() -> new NotFoundException("Room not found: id=" + id));
    }

    @Override
    @Transactional
    public RoomResponse create(UpsertRoomRequest request) {
        var hotel = hotelRepository.findById(request.getHotelId())
                .orElseThrow(() -> new NotFoundException("Hotel not found: id=" + request.getHotelId()));

        Room room = roomMapper.toEntity(request);
        room.setHotel(hotel);

        if (room.getUnavailableDates() == null) {
            room.setUnavailableDates(new HashSet<>());
        }

        return roomMapper.toResponse(roomRepository.save(room));
    }

    @Override
    @Transactional
    public RoomResponse update(Long id, UpsertRoomRequest request) {
        Room existing = roomRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Room not found: id=" + id));

        var hotel = hotelRepository.findById(request.getHotelId())
                .orElseThrow(() -> new NotFoundException("Hotel not found: id=" + request.getHotelId()));

        roomMapper.updateEntityFromDto(request, existing);
        existing.setHotel(hotel);

        if (existing.getUnavailableDates() == null) {
            existing.setUnavailableDates(new HashSet<>());
        }

        return roomMapper.toResponse(roomRepository.save(existing));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        roomRepository.findById(id)
                .ifPresentOrElse(
                        roomRepository::delete,
                        () -> { throw new NotFoundException("Room not found: id=" + id); }
                );
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<RoomResponse> search(Long id, String title, BigDecimal priceFrom, BigDecimal priceTo, Integer guests, LocalDate checkIn, LocalDate checkOut, Long hotelId, int page, int size) {
        Pageable pageable = PageRequest.of(
                Math.max(page, 0),
                Math.min(Math.max(size, 1), 100)
        );

        Specification<Room> spec = Specification.allOf(
                RoomSpecifications.idEq(id),
                RoomSpecifications.titleLike(title),
                RoomSpecifications.priceFrom(priceFrom),
                RoomSpecifications.priceTo(priceTo),
                RoomSpecifications.guestsGte(guests),
                RoomSpecifications.hotelIdEq(hotelId),
                RoomSpecifications.availableBetween(checkIn, checkOut)
        );

        Page<Room> result = roomRepository.findAll(spec, pageable);

        return new PageResponse<>(
                result.getContent().stream()
                        .map(roomMapper::toResponse)
                        .toList(),
                result.getNumber(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages(),
                result.isFirst(),
                result.isLast()
        );
    }
}
