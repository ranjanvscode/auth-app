package com.submodule.auth.exception.base;

public abstract class AuthAppException extends RuntimeException {

    public AuthAppException(String message) {
        super(message);
    }
}
