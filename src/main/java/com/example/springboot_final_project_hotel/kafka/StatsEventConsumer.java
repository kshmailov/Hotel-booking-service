package com.example.springboot_final_project_hotel.kafka;

import com.example.springboot_final_project_hotel.entity.StatEventDocument;
import com.example.springboot_final_project_hotel.kafka.event.RoomBookedEvent;
import com.example.springboot_final_project_hotel.kafka.event.UserRegisteredEvent;
import com.example.springboot_final_project_hotel.repository.StatEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StatsEventConsumer {

    private final StatEventRepository repository;

    @KafkaListener(
            topics = "${app.kafka.topics.user-registered}",
            containerFactory = "userRegisteredKafkaListenerFactory"
    )
    public void onUserRegistered(UserRegisteredEvent event) {
        repository.save(
                StatEventDocument.builder()
                        .type("USER_REGISTERED")
                        .userId(event.getUserId())
                        .occurredAt(event.getOccurredAt())
                        .build()
        );
    }

    @KafkaListener(
            topics = "${app.kafka.topics.room-booked}",
            containerFactory = "roomBookedKafkaListenerFactory"
    )
    public void onRoomBooked(RoomBookedEvent event) {
        repository.save(
                StatEventDocument.builder()
                        .type("ROOM_BOOKED")
                        .userId(event.getUserId())
                        .checkIn(event.getCheckIn())
                        .checkOut(event.getCheckOut())
                        .occurredAt(event.getOccurredAt())
                        .build()
        );
    }
}
