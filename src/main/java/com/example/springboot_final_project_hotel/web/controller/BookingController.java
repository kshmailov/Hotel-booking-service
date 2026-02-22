package com.example.springboot_final_project_hotel.web.controller;

import com.example.springboot_final_project_hotel.service.BookingService;
import com.example.springboot_final_project_hotel.web.model.BookingRequest;
import com.example.springboot_final_project_hotel.web.model.BookingResponse;
import com.example.springboot_final_project_hotel.web.model.PageResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequiredArgsConstructor
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<BookingResponse> book(@RequestBody @Valid BookingRequest dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bookingService.book(dto));
    }

    @GetMapping
    public ResponseEntity<PageResponse<BookingResponse>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(bookingService.getAll(page, size));
    }
}
