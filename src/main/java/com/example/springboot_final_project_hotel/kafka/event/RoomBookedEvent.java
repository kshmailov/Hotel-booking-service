package com.example.springboot_final_project_hotel.kafka.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RoomBookedEvent {

    private Long userId;

    private LocalDate checkIn;

    private LocalDate checkOut;

    private Instant occurredAt;
}
