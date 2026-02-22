package com.example.springboot_final_project_hotel.mapper;

import com.example.springboot_final_project_hotel.entity.Hotel;
import com.example.springboot_final_project_hotel.web.model.HotelResponse;
import com.example.springboot_final_project_hotel.web.model.UpsertHotelRequest;
import org.mapstruct.*;

import java.math.BigDecimal;

@Mapper(componentModel = "spring")
public interface HotelMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "rating", ignore = true)
    @Mapping(target = "ratingsCount", ignore = true)
    Hotel toEntity(UpsertHotelRequest request);

    HotelResponse toResponse(Hotel hotel);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "rating", ignore = true)
    @Mapping(target = "ratingsCount", ignore = true)
    void updateEntityFromRequest(UpsertHotelRequest dto, @MappingTarget Hotel hotel);

    @AfterMapping
    default void ensureDefaults(@MappingTarget Hotel hotel) {
        if (hotel.getRating() == null) hotel.setRating(new BigDecimal("0.00"));
    }

}
