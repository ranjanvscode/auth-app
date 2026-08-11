package com.submodule.auth.service;

import com.submodule.auth.dto.response.TokenResponse;
import com.submodule.auth.dto.response.TokenRotationResult;
import com.submodule.auth.entity.RefreshToken;
import com.submodule.auth.entity.User;

import java.time.Instant;

public interface RefreshTokenService {

    RefreshToken save(User user, String refreshToken, Instant expiresAt);

    RefreshToken findByToken(String refreshToken);

    RefreshToken validate(String refreshToken);

    void revoke(String refreshToken);

    void revokeAllByUser(User user);

    void deleteExpiredTokens();

//    TokenResponse rotate(String refreshToken);
    TokenRotationResult rotate(String refreshToken);
}