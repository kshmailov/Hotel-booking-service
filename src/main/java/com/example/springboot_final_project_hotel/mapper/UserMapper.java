package com.example.springboot_final_project_hotel.mapper;

import com.example.springboot_final_project_hotel.entity.User;
import com.example.springboot_final_project_hotel.web.model.UpsertUserRequest;
import com.example.springboot_final_project_hotel.web.model.UserResponse;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "role", ignore = true) // роль задаём в сервисе из параметра
    User toEntity(UpsertUserRequest request);

    UserResponse toResponse(User user);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "role", ignore = true)
    void updateEntityFromRequest(UpsertUserRequest request, @MappingTarget User user);
}
