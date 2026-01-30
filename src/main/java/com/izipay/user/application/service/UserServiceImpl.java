package com.izipay.user.application.service;

import com.izipay.user.application.dto.UserRequest;
import com.izipay.user.application.dto.UserResponse;
import com.izipay.user.application.exception.ResourceNotFoundException;
import com.izipay.user.application.mapper.UserMapper;
import com.izipay.user.domain.exception.EmailAlreadyExistsException;
import com.izipay.user.domain.usuario.User;
import com.izipay.user.infrastructure.persistence.UserJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;


@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;
    private final UserJpaRepository repository;

    public UserResponse create(UserRequest request) {
        if (repository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException(request.getEmail());
        }
        User saved = repository.save(userMapper.toEntity(request));
        return userMapper.toResponse(saved);
    }

    public List<UserResponse> findAll() {
        return repository.findAll().stream()
                .map(userMapper::toResponse)
                .toList();
    }

    public UserResponse findById(UUID id) {
        return repository.findById(id)
                .map(userMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    public UserResponse findByEmail(String email) {
        return repository.findByEmail(email)
                .map(userMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    public UserResponse update(UUID id, UserRequest request) {
        User entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        userMapper.updateFromRequest(request, entity);

        return userMapper.toResponse(repository.save(entity));
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("User not found");
        }
        repository.deleteById(id);
    }
}