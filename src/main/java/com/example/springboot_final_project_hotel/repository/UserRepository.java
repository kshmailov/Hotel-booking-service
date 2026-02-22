package com.example.springboot_final_project_hotel.repository;

import com.example.springboot_final_project_hotel.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    boolean existsByUsernameAndEmail(String username, String email);


    boolean existsByUsername(String username);

    boolean existsByEmail(String email);
}
