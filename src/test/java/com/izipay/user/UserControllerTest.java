package com.izipay.user;

import com.izipay.user.application.dto.UserResponse;
import com.izipay.user.application.service.UserService;
import com.izipay.user.domain.usuario.UserStatus;
import com.izipay.user.infrastructure.web.UserController;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.http.RequestEntity;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.time.Instant;
import java.util.UUID;

@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService service;

    @Test
    void shouldReturn201WhenCreateUser() throws Exception {
        UserResponse response = new UserResponse(UUID.randomUUID(), "John", "Doe", "john@doe.com", UserStatus.ACTIVE, Instant.now(), Instant.now());
        Mockito.when(service.create(ArgumentMatchers.any())).thenReturn(response);

        mockMvc.perform(MockMvcRequestBuilders.post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "firstName":"John",
                                    "lastName":"Doe",
                                    "email":"john@doe.com"
                                }
                                """))
                .andExpect(MockMvcResultMatchers.status().isCreated());
    }
}