package com.submodule.auth.exception.jwt;

import com.submodule.auth.exception.base.AuthAppException;

public class RefreshTokenExpiredException extends AuthAppException {
    public RefreshTokenExpiredException(String message) {
        super(message);
    }
    public RefreshTokenExpiredException() {
        super("refresh token expired");
    }
}
