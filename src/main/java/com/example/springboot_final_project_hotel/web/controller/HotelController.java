package com.example.springboot_final_project_hotel.web.controller;

import com.example.springboot_final_project_hotel.service.HotelService;
import com.example.springboot_final_project_hotel.web.model.HotelResponse;
import com.example.springboot_final_project_hotel.web.model.PageResponse;
import com.example.springboot_final_project_hotel.web.model.UpdateHotelRatingRequest;
import com.example.springboot_final_project_hotel.web.model.UpsertHotelRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/hotels")
public class HotelController {

    private final HotelService hotelService;


    @GetMapping("/{id}")
    public ResponseEntity<HotelResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(hotelService.getById(id));
    }

    @PostMapping
    public ResponseEntity<HotelResponse> create(
            @RequestBody @Valid UpsertHotelRequest request
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(hotelService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<HotelResponse> update(
            @PathVariable Long id,
            @RequestBody @Valid UpsertHotelRequest request
    ) {
        return ResponseEntity.ok(hotelService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        hotelService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<PageResponse<HotelResponse>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id,asc") String sort
    ) {
        return ResponseEntity.ok(hotelService.getAll(page, size, sort));
    }

    @PatchMapping("/{id}/rating")
    public ResponseEntity<HotelResponse> updateRating(
            @PathVariable Long id,
            @Valid @RequestBody UpdateHotelRatingRequest request
    ) {
        return ResponseEntity.ok(
                hotelService.updateRating(id, request.getNewMark())
        );
    }

    @GetMapping("/search")
    public ResponseEntity<PageResponse<HotelResponse>> search(
            @RequestParam(required = false) Long id,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String adTitle,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String address,

            @RequestParam(required = false) BigDecimal distanceFrom,
            @RequestParam(required = false) BigDecimal distanceTo,

            @RequestParam(required = false) BigDecimal ratingFrom,
            @RequestParam(required = false) BigDecimal ratingTo,

            @RequestParam(required = false) Integer ratingsCountFrom,
            @RequestParam(required = false) Integer ratingsCountTo,

            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id,asc") String sort
    ) {
        return ResponseEntity.ok(
                hotelService.search(
                        id, name, adTitle, city, address,
                        distanceFrom, distanceTo,
                        ratingFrom, ratingTo,
                        ratingsCountFrom, ratingsCountTo,
                        page, size, sort
                )
        );
    }

}
