package com.izipay.user.application.service;

import com.izipay.user.application.dto.UserRequest;
import com.izipay.user.application.dto.UserResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.UUID;

public interface UserService {
    UserResponse create(@Valid UserRequest request);

    List<UserResponse> findAll();

    UserResponse findById(UUID id);

    UserResponse findByEmail(String email);

    UserResponse update(UUID id, @Valid UserRequest request);

    void delete(UUID id);
}
