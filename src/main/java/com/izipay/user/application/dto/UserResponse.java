package com.izipay.user.application.dto;

import com.izipay.user.domain.usuario.UserStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;
import java.util.UUID;

@Getter
@AllArgsConstructor
public class UserResponse {
    @Schema(
            description = "Identificador único del usuario",
            example = "3fa85f64-5717-4562-b3fc-2c963f66afa6"
    )
    private UUID id;

    @Schema(
            description = "Nombre del usuario",
            example = "Juan"
    )
    private String firstName;

    @Schema(
            description = "Apellido del usuario",
            example = "Pérez"
    )
    private String lastName;

    @Schema(
            description = "Correo electrónico del usuario",
            example = "juan.perez@email.com"
    )
    private String email;

    @Schema(
            description = "Estado actual del usuario",
            example = "ACTIVE"
    )
    private UserStatus status;

    @Schema(
            description = "Fecha y hora de creación del usuario (UTC)",
            example = "2024-01-15T10:30:00Z"
    )
    private Instant createdAt;

    @Schema(
            description = "Fecha y hora de última actualización (UTC)",
            example = "2024-01-20T18:45:00Z"
    )
    private Instant updatedAt;
}