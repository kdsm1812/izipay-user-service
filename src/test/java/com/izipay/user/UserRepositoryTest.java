package com.izipay.user;

import com.izipay.user.domain.usuario.User;
import com.izipay.user.domain.usuario.UserStatus;
import com.izipay.user.infrastructure.persistence.UserJpaRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.Optional;
import java.util.UUID;

@DataJpaTest
class UserRepositoryTest {

    @Autowired
    private UserJpaRepository repository;

    @Test
    void shouldFindByEmail() {
        User entity = new User();
        entity.setId(UUID.randomUUID());
        entity.setFirstName("John");
        entity.setLastName("Doe");
        entity.setEmail("john@doe.com");
        entity.setStatus(UserStatus.ACTIVE);

        repository.save(entity);

        Optional<User> result = repository.findByEmail("john@doe.com");
        Assertions.assertTrue(result.isPresent());
    }
}