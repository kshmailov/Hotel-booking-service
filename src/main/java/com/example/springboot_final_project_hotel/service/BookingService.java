package com.example.springboot_final_project_hotel.service;

import com.example.springboot_final_project_hotel.web.model.BookingRequest;
import com.example.springboot_final_project_hotel.web.model.BookingResponse;
import com.example.springboot_final_project_hotel.web.model.PageResponse;


public interface BookingService {

    BookingResponse book(BookingRequest request);

    PageResponse<BookingResponse> getAll(int page, int size);

}
