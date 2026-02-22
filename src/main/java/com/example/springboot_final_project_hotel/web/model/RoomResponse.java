package com.example.springboot_final_project_hotel.web.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RoomResponse {

    private Long id;

    private Long hotelId;

    private String name;

    private String description;

    private String roomNumber;

    private BigDecimal price;

    private int maxOccupancy;

    private Set<LocalDate> unavailableDates;
}
