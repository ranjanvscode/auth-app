package com.submodule.auth.exception.jwt;

import com.submodule.auth.exception.base.AuthAppException;

public class ExpiredJwtTokenException extends AuthAppException {

    public ExpiredJwtTokenException(String message) {
        super(message);
    }
}
