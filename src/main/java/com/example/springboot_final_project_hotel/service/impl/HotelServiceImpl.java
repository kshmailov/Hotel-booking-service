package com.example.springboot_final_project_hotel.service.impl;

import com.example.springboot_final_project_hotel.entity.Hotel;
import com.example.springboot_final_project_hotel.exception.NotFoundException;
import com.example.springboot_final_project_hotel.mapper.HotelMapper;
import com.example.springboot_final_project_hotel.repository.HotelRepository;
import com.example.springboot_final_project_hotel.service.HotelService;
import com.example.springboot_final_project_hotel.web.model.HotelResponse;
import com.example.springboot_final_project_hotel.web.model.PageResponse;
import com.example.springboot_final_project_hotel.web.model.UpsertHotelRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Optional;

import static com.example.springboot_final_project_hotel.spec.HotelSpecifications.*;

@Service
@RequiredArgsConstructor
public class HotelServiceImpl implements HotelService {

    private final HotelRepository hotelRepository;

    private final HotelMapper hotelMapper;

    @Override
    @Transactional(readOnly = true)
    public HotelResponse getById(Long id) {
        return hotelRepository.findById(id)
                .map(hotelMapper::toResponse)
                .orElseThrow(() ->
                        new NotFoundException("Hotel not found: id=" + id)
                );
    }

    @Override
    @Transactional
    public HotelResponse create(UpsertHotelRequest request) {
        Hotel savedHotel = Optional.of(request)
                .map(hotelMapper::toEntity)
                .map(hotel -> {
                    hotel.setRating(new BigDecimal("0.00"));
                    hotel.setRatingsCount(0);
                    return hotel;
                })
                .map(hotelRepository::save)
                .orElseThrow();

        return hotelMapper.toResponse(savedHotel);
    }

    @Override
    @Transactional
    public HotelResponse update(Long id, UpsertHotelRequest dto) {
        return hotelRepository.findById(id)
                .map(existing -> {
                    hotelMapper.updateEntityFromRequest(dto, existing);
                    return existing;
                })
                .map(hotelRepository::save)
                .map(hotelMapper::toResponse)
                .orElseThrow(() ->
                        new NotFoundException("Hotel not found: id=" + id)
                );
    }

    @Override
    @Transactional
    public void delete(Long id) {
        hotelRepository.findById(id)
                .ifPresentOrElse(
                        hotelRepository::delete,
                        () -> {
                            throw new NotFoundException("Hotel not found: id=" + id);
                        }
                );
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<HotelResponse> getAll(int page, int size, String sort) {
        Pageable pageable = PageRequest.of(
                normalizePage(page),
                normalizeSize(size),
                parseSort(sort)
        );

        Page<Hotel> result = hotelRepository.findAll(pageable);

        List<HotelResponse> content = result.getContent().stream()
                .map(hotelMapper::toResponse)
                .toList();

        return new PageResponse<>(
                content,
                result.getNumber(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages(),
                result.isFirst(),
                result.isLast()
        );
    }

    @Override
    @Transactional
    public HotelResponse updateRating(Long hotelId, int newMark) {
        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new NotFoundException("Hotel not found"));

        BigDecimal rating = hotel.getRating();
        int ratingsCount = hotel.getRatingsCount();

        if (ratingsCount == 0) {
            hotel.setRating(BigDecimal.valueOf(newMark));
            hotel.setRatingsCount(1);
        } else {
            BigDecimal totalRating = rating.multiply(BigDecimal.valueOf(ratingsCount));

            totalRating = totalRating.subtract(rating).add(BigDecimal.valueOf(newMark));

            BigDecimal newRating = totalRating.divide(BigDecimal.valueOf(ratingsCount),1, RoundingMode.HALF_UP);

            hotel.setRating(newRating);
            hotel.setRatingsCount(ratingsCount + 1);
        }

        return hotelMapper.toResponse(hotelRepository.save(hotel));
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<HotelResponse> search(Long id, String name, String adTitle, String city, String address, BigDecimal distanceFrom, BigDecimal distanceTo, BigDecimal ratingFrom, BigDecimal ratingTo, Integer ratingsCountFrom, Integer ratingsCountTo, int page, int size, String sort) {
        Pageable pageable = PageRequest.of(
                Math.max(page, 0),
                Math.min(Math.max(size, 1), 100),
                parseSort(sort)
        );

        Specification<Hotel> spec = Specification.allOf(
                idEq(id),
                nameLike(name),
                adTitleLike(adTitle),
                cityLike(city),
                addressLike(address),
                distanceGte(distanceFrom),
                distanceLte(distanceTo),
                ratingGte(ratingFrom),
                ratingLte(ratingTo),
                ratingsCountGte(ratingsCountFrom),
                ratingsCountLte(ratingsCountTo)
        );

        Page<Hotel> result = hotelRepository.findAll(spec, pageable);

        var content = result.getContent().stream()
                .map(hotelMapper::toResponse)
                .toList();

        return new PageResponse<>(
                content,
                result.getNumber(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages(),
                result.isFirst(),
                result.isLast()
        );
    }

    private int normalizePage(int page) {
        return Math.max(page, 0);
    }

    private int normalizeSize(int size) {
        int normalized = Math.max(size, 1);
        return Math.min(normalized, 100);
    }


    private Sort parseSort(String sort) {
        if (sort == null || sort.isBlank()) {
            return Sort.by(Sort.Direction.ASC, "id");
        }

        String[] parts = sort.split(",");
        String field = parts[0].trim();
        if (field.isEmpty()) {
            return Sort.by(Sort.Direction.ASC, "id");
        }

        Sort.Direction dir = (parts.length > 1 && parts[1].trim().equalsIgnoreCase("desc"))
                ? Sort.Direction.DESC
                : Sort.Direction.ASC;

        return Sort.by(dir, field);
    }


}
