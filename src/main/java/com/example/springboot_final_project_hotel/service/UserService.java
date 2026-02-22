package com.example.springboot_final_project_hotel.service;

import com.example.springboot_final_project_hotel.entity.Role;
import com.example.springboot_final_project_hotel.web.model.UpsertUserRequest;
import com.example.springboot_final_project_hotel.web.model.UserResponse;

public interface UserService {

    UserResponse getById(Long id);

    UserResponse findByUsername(String username);

    UserResponse create(UpsertUserRequest request, Role role);

    UserResponse update(Long id, UpsertUserRequest request);

    void delete(Long id);

    boolean existsByUsernameAndEmail(String username, String email);


}
