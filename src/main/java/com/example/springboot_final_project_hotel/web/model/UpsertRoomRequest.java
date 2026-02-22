package com.example.springboot_final_project_hotel.web.model;

import jakarta.validation.constraints.*;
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
public class UpsertRoomRequest {

    @NotNull
    private Long hotelId;

    @NotBlank
    @Size(max = 255)
    private String name;

    @Size(max = 5000)
    private String description;

    @NotBlank
    @Size(max = 50)
    private String roomNumber;

    @NotNull
    @DecimalMin(value = "0.0")
    private BigDecimal price;

    @Min(1)
    private int maxOccupancy;

    private Set<LocalDate> unavailableDates;


}
