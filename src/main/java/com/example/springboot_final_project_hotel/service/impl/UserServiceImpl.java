package com.example.springboot_final_project_hotel.service.impl;

import com.example.springboot_final_project_hotel.entity.Role;
import com.example.springboot_final_project_hotel.entity.User;
import com.example.springboot_final_project_hotel.exception.ClientException;
import com.example.springboot_final_project_hotel.exception.NotFoundException;
import com.example.springboot_final_project_hotel.kafka.StatsEventProducer;
import com.example.springboot_final_project_hotel.kafka.event.UserRegisteredEvent;
import com.example.springboot_final_project_hotel.mapper.UserMapper;
import com.example.springboot_final_project_hotel.repository.UserRepository;
import com.example.springboot_final_project_hotel.service.UserService;
import com.example.springboot_final_project_hotel.web.model.UpsertUserRequest;
import com.example.springboot_final_project_hotel.web.model.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final StatsEventProducer statsEventProducer;

    @Override
    @Transactional(readOnly = true)
    public UserResponse getById(Long id) {
        return userRepository.findById(id)
                .map(userMapper::toResponse)
                .orElseThrow(() -> new NotFoundException("User not found: id=" + id));
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse findByUsername(String username) {
        return userRepository.findByUsername(username)
                .map(userMapper::toResponse)
                .orElseThrow(() -> new NotFoundException("User not found: username=" + username));
    }

    @Override
    @Transactional
    public UserResponse create(UpsertUserRequest request, Role role) {

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new ClientException("Username already exists: " + request.getUsername());
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ClientException("Email already exists: " + request.getEmail());
        }

        User user = userMapper.toEntity(request);
        user.setRole(role);
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        User saved = userRepository.save(user);

        statsEventProducer.sendUserRegistered(
                new UserRegisteredEvent(saved.getId(), Instant.now())
        );

        return userMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public UserResponse update(Long id, UpsertUserRequest request) {
        User existing = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found: id=" + id));

        if (!existing.getUsername().equals(request.getUsername()) && userRepository.existsByUsername(request.getUsername())) {
            throw new ClientException("Username already exists: " + request.getUsername());
        }
        if (!existing.getEmail().equals(request.getEmail()) && userRepository.existsByEmail(request.getEmail())) {
            throw new ClientException("Email already exists: " + request.getEmail());
        }

        userMapper.updateEntityFromRequest(request, existing);
        existing.setPassword(passwordEncoder.encode(request.getPassword()));

        return userMapper.toResponse(userRepository.save(existing));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        userRepository.findById(id)
                .ifPresentOrElse(
                        userRepository::delete,
                        () -> { throw new NotFoundException("User not found: id=" + id); }
                );
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByUsernameAndEmail(String username, String email) {
        return userRepository.existsByUsernameAndEmail(username, email);
    }
}
