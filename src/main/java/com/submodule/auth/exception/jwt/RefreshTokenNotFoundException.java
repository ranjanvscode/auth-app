package com.submodule.auth.exception.jwt;

import com.submodule.auth.exception.base.AuthAppException;

public class RefreshTokenNotFoundException extends AuthAppException {
    public RefreshTokenNotFoundException() {
        super("Refresh token not found");
    }
}
