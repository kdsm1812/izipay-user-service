package com.izipay.user;

import com.izipay.user.application.dto.UserRequest;
import com.izipay.user.application.dto.UserResponse;
import com.izipay.user.application.mapper.UserMapper;
import com.izipay.user.application.service.UserServiceImpl;
import com.izipay.user.domain.exception.EmailAlreadyExistsException;
import com.izipay.user.domain.usuario.UserStatus;
import com.izipay.user.domain.usuario.User;
import com.izipay.user.infrastructure.persistence.UserJpaRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.UUID;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserJpaRepository repository;

    @Mock
    private UserMapper mapper;

    @InjectMocks
    private UserServiceImpl service;

    @Test
    void shouldCreateUserSuccessfully() {
        UserRequest request = new UserRequest("John", "Doe", "john@doe.com");
        User entity = new User(UUID.randomUUID(), "John", "Doe", "john@doe.com", UserStatus.ACTIVE, Instant.now(), Instant.now());

        Mockito.when(repository.existsByEmail(request.getEmail())).thenReturn(false);
        Mockito.when(mapper.toEntity(request)).thenReturn(entity);
        Mockito.when(repository.save(entity)).thenReturn(entity);
        Mockito.when(mapper.toResponse(entity)).thenReturn(new UserResponse(entity.getId(), entity.getFirstName(), entity.getLastName(), entity.getEmail(), entity.getStatus(), entity.getCreatedAt(), entity.getUpdatedAt()));

        UserResponse response = service.create(request);

        Assertions.assertNotNull(response.getId());
        Mockito.verify(repository).save(entity);
    }

    @Test
    void shouldThrowExceptionWhenEmailExists() {
        UserRequest request = new UserRequest("John", "Doe", "john@doe.com");
        Mockito.when(repository.existsByEmail(request.getEmail())).thenReturn(true);

        Assertions.assertThrows(EmailAlreadyExistsException.class, () -> service.create(request));
    }
}