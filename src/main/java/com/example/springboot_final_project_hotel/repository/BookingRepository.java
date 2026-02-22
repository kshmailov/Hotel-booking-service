package com.example.springboot_final_project_hotel.repository;

import com.example.springboot_final_project_hotel.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    @Query("""
           select (count(b) > 0) from Booking b
           where b.room.id = :roomId
             and b.checkIn < :checkOut
             and :checkIn < b.checkOut
           """)
    boolean existsOverlappingBooking(Long roomId, LocalDate checkIn, LocalDate checkOut);
}
