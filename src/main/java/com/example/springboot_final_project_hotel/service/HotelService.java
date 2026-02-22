package com.example.springboot_final_project_hotel.service;

import com.example.springboot_final_project_hotel.web.model.HotelResponse;
import com.example.springboot_final_project_hotel.web.model.PageResponse;
import com.example.springboot_final_project_hotel.web.model.UpsertHotelRequest;
import org.springframework.data.domain.Pageable;


public interface HotelService {

    HotelResponse getById(Long id);

    HotelResponse create(UpsertHotelRequest request);

    HotelResponse update(Long id, UpsertHotelRequest request);

    void delete(Long id);

    PageResponse<HotelResponse> getAll(int page, int size, String sort);

    HotelResponse updateRating(Long hotelId, int newMark);

    PageResponse<HotelResponse> search(
            Long id,
            String name,
            String adTitle,
            String city,
            String address,
            java.math.BigDecimal distanceFrom,
            java.math.BigDecimal distanceTo,
            java.math.BigDecimal ratingFrom,
            java.math.BigDecimal ratingTo,
            Integer ratingsCountFrom,
            Integer ratingsCountTo,
            int page,
            int size,
            String sort
    );




}
