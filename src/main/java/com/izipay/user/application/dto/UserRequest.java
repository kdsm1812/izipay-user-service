package com.izipay.user.application.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class UserRequest {

    @NotBlank
    @Schema(description = "Nombre del usuario", example = "Juan")
    private String firstName;

    @NotBlank
    @Schema(description = "Apellido del usuario", example = "Pérez")
    private String lastName;

    @NotBlank
    @Email
    @Schema(description = "Correo electrónico", example = "juan@email.com")
    private String email;
}