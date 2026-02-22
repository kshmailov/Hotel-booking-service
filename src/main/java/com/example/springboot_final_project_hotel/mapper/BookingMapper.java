package com.example.springboot_final_project_hotel.mapper;

import com.example.springboot_final_project_hotel.entity.Booking;
import com.example.springboot_final_project_hotel.web.model.BookingResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BookingMapper {

    @Mapping(target = "roomId", source = "room.id")
    @Mapping(target = "userId", source = "user.id")
    BookingResponse toResponse(Booking booking);
}
