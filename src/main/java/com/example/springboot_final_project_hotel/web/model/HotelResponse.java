package com.example.springboot_final_project_hotel.web.model;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HotelResponse {

    private Long id;

    private String name;

    private String adTitle;

    private String city;

    private String address;

    private BigDecimal distanceFromCenterKm;

    private BigDecimal rating;

    private int ratingsCount;



}
