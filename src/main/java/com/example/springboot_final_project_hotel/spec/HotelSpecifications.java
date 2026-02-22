package com.example.springboot_final_project_hotel.spec;

import com.example.springboot_final_project_hotel.entity.Hotel;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;

public final class HotelSpecifications {

    public static Specification<Hotel> idEq(Long id) {
        return (root, query, cb) -> id == null ? null : cb.equal(root.get("id"), id);
    }

    public static Specification<Hotel> nameLike(String name) {
        return (root, query, cb) ->
                (name == null || name.isBlank()) ? null :
                        cb.like(cb.lower(root.get("name")), "%" + name.trim().toLowerCase() + "%");
    }

    public static Specification<Hotel> adTitleLike(String adTitle) {
        return (root, query, cb) ->
                (adTitle == null || adTitle.isBlank()) ? null :
                        cb.like(cb.lower(root.get("adTitle")), "%" + adTitle.trim().toLowerCase() + "%");
    }

    public static Specification<Hotel> cityLike(String city) {
        return (root, query, cb) ->
                (city == null || city.isBlank()) ? null :
                        cb.like(cb.lower(root.get("city")), "%" + city.trim().toLowerCase() + "%");
    }

    public static Specification<Hotel> addressLike(String address) {
        return (root, query, cb) ->
                (address == null || address.isBlank()) ? null :
                        cb.like(cb.lower(root.get("address")), "%" + address.trim().toLowerCase() + "%");
    }

    public static Specification<Hotel> distanceGte(BigDecimal from) {
        return (root, query, cb) -> from == null ? null : cb.greaterThanOrEqualTo(root.get("distanceFromCenterKm"), from);
    }

    public static Specification<Hotel> distanceLte(BigDecimal to) {
        return (root, query, cb) -> to == null ? null : cb.lessThanOrEqualTo(root.get("distanceFromCenterKm"), to);
    }

    public static Specification<Hotel> ratingGte(BigDecimal from) {
        return (root, query, cb) -> from == null ? null : cb.greaterThanOrEqualTo(root.get("rating"), from);
    }

    public static Specification<Hotel> ratingLte(BigDecimal to) {
        return (root, query, cb) -> to == null ? null : cb.lessThanOrEqualTo(root.get("rating"), to);
    }

    public static Specification<Hotel> ratingsCountGte(Integer from) {
        return (root, query, cb) -> from == null ? null : cb.ge(root.get("ratingsCount"), from);
    }

    public static Specification<Hotel> ratingsCountLte(Integer to) {
        return (root, query, cb) -> to == null ? null : cb.le(root.get("ratingsCount"), to);
    }
}
