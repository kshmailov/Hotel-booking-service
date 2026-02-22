package com.example.springboot_final_project_hotel.spec;

import com.example.springboot_final_project_hotel.entity.Room;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
import java.time.LocalDate;

public final class RoomSpecifications {

    public static Specification<Room> idEq(Long id) {
        return (r, q, cb) -> id == null ? null : cb.equal(r.get("id"), id);
    }

    public static Specification<Room> titleLike(String title) {
        return (r, q, cb) ->
                title == null || title.isBlank()
                        ? null
                        : cb.like(cb.lower(r.get("name")), "%" + title.toLowerCase() + "%");
    }

    public static Specification<Room> priceFrom(BigDecimal from) {
        return (r, q, cb) -> from == null ? null : cb.ge(r.get("price"), from);
    }

    public static Specification<Room> priceTo(BigDecimal to) {
        return (r, q, cb) -> to == null ? null : cb.le(r.get("price"), to);
    }

    public static Specification<Room> guestsGte(Integer guests) {
        return (r, q, cb) -> guests == null ? null : cb.ge(r.get("maxOccupancy"), guests);
    }

    public static Specification<Room> hotelIdEq(Long hotelId) {
        return (r, q, cb) ->
                hotelId == null
                        ? null
                        : cb.equal(r.get("hotel").get("id"), hotelId);
    }

    public static Specification<Room> availableBetween(
            LocalDate checkIn,
            LocalDate checkOut
    ) {
        if (checkIn == null || checkOut == null) {
            return null;
        }

        return (room, query, cb) -> {
            query.distinct(true);

            Join<Object, Object> booking = room.join("bookings", JoinType.LEFT);

            return cb.or(
                    cb.isNull(booking.get("id")),
                    cb.or(
                            cb.lessThanOrEqualTo(booking.get("checkOut"), checkIn),
                            cb.greaterThanOrEqualTo(booking.get("checkIn"), checkOut)
                    )
            );
        };
    }
}
