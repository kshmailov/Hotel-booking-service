package com.example.springboot_final_project_hotel.entity;

import jakarta.persistence.Id;
import lombok.*;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "stats_events")
public class StatEventDocument {

    @Id
    private String id;

    private String type;

    private Long userId;

    private LocalDate checkIn;

    private LocalDate checkOut;

    private Instant occurredAt;
}
