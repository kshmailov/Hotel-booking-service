package com.example.springboot_final_project_hotel.service;

import com.example.springboot_final_project_hotel.web.model.PageResponse;
import com.example.springboot_final_project_hotel.web.model.RoomResponse;
import com.example.springboot_final_project_hotel.web.model.UpsertRoomRequest;

import java.math.BigDecimal;
import java.time.LocalDate;

public interface RoomService {

    RoomResponse getById(Long id);

    RoomResponse create(UpsertRoomRequest request);

    RoomResponse update(Long id, UpsertRoomRequest request);

    void delete(Long id);

    PageResponse<RoomResponse> search(
            Long id,
            String title,
            BigDecimal priceFrom,
            BigDecimal priceTo,
            Integer guests,
            LocalDate checkIn,
            LocalDate checkOut,
            Long hotelId,
            int page,
            int size
    );
}
