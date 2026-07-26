package com.submodule.auth.exception.jwt;

import com.submodule.auth.exception.base.AuthAppException;

public class RefreshTokenRevokedException extends AuthAppException {

    public RefreshTokenRevokedException(String message) {
        super(message);
    }

    public RefreshTokenRevokedException() {
        super("Refresh token revoked");
    }
}
