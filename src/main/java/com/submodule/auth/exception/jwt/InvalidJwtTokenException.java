package com.submodule.auth.exception.jwt;

import com.submodule.auth.exception.base.AuthAppException;

public class InvalidJwtTokenException extends AuthAppException {
    public InvalidJwtTokenException(String message) {
        super(message);
    }
}
