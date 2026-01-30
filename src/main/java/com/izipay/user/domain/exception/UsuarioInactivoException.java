package com.izipay.user.domain.exception;

public class UsuarioInactivoException extends RuntimeException {
    public UsuarioInactivoException() {
        super("The user is inactive");
    }
}