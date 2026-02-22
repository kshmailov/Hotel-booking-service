package com.example.springboot_final_project_hotel.mapper;

import com.example.springboot_final_project_hotel.entity.Room;
import com.example.springboot_final_project_hotel.web.model.RoomResponse;
import com.example.springboot_final_project_hotel.web.model.UpsertRoomRequest;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface RoomMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "hotel", ignore = true)
    Room toEntity(UpsertRoomRequest dto);

    @Mapping(target = "hotelId", source = "hotel.id")
    RoomResponse toResponse(Room room);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "hotel", ignore = true)
    void updateEntityFromDto(UpsertRoomRequest  dto, @MappingTarget Room room);
}
