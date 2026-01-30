package com.izipay.user.domain.usuario;

import io.swagger.v3.oas.annotations.media.Schema;

public enum UserStatus {

    @Schema(description = "Usuario activo")
    ACTIVE,

    @Schema(description = "Usuario inactivo")
    INACTIVE
}