package com.example.springboot_final_project_hotel.kafka;

import com.example.springboot_final_project_hotel.kafka.event.RoomBookedEvent;
import com.example.springboot_final_project_hotel.kafka.event.UserRegisteredEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StatsEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Value("${app.kafka.topics.user-registered}")
    private String userRegisteredTopic;

    @Value("${app.kafka.topics.room-booked}")
    private String roomBookedTopic;

    public void sendUserRegistered(UserRegisteredEvent event) {
        kafkaTemplate.send(userRegisteredTopic, event.getUserId().toString(), event);
    }

    public void sendRoomBooked(RoomBookedEvent event) {
        kafkaTemplate.send(roomBookedTopic, event.getUserId().toString(), event);
    }
}
