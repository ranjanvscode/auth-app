package com.submodule.auth.service.impl;

import com.submodule.auth.dto.response.TokenResponse;
import com.submodule.auth.dto.response.TokenRotationResult;
import com.submodule.auth.entity.RefreshToken;
import com.submodule.auth.entity.User;
import com.submodule.auth.exception.jwt.InvalidJwtTokenException;
import com.submodule.auth.exception.jwt.RefreshTokenExpiredException;
import com.submodule.auth.exception.jwt.RefreshTokenNotFoundException;
import com.submodule.auth.exception.jwt.RefreshTokenRevokedException;
import com.submodule.auth.repository.RefreshTokenRepository;
import com.submodule.auth.service.RefreshTokenService;
import com.submodule.auth.security.jwt.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class RefreshTokenServiceImpl implements RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final JwtService jwtService;

    @Override
    public RefreshToken save(User user,
                             String refreshToken,
                             Instant expiresAt) {

        RefreshToken token = RefreshToken.builder()
                .token(refreshToken)
                .user(user)
                .expiresAt(expiresAt)
                .revoked(false)
                .createdAt(Instant.now())
                .build();

        return refreshTokenRepository.save(token);
    }

    @Override
    @Transactional(readOnly = true)
    public RefreshToken findByToken(String refreshToken) {

        return refreshTokenRepository.findByToken(refreshToken)
                .orElseThrow(RefreshTokenNotFoundException::new);
    }

    @Override
    @Transactional(readOnly = true)
    public RefreshToken validate(String refreshToken) {

        if (refreshToken == null || refreshToken.isBlank()) {
            throw new InvalidJwtTokenException("Refresh token is required.");
        }

        if (!jwtService.isRefreshToken(refreshToken)) {
            throw new InvalidJwtTokenException("Invalid refresh token.");
        }

        RefreshToken token = findByToken(refreshToken);

        if (token.isRevoked()) {
            throw new RefreshTokenRevokedException("Refresh token has been revoked.");
        }

        if (token.getExpiresAt().isBefore(Instant.now())) {
            throw  new RefreshTokenExpiredException("Refresh token has expired.");
        }

        if (!token.getUser().isEnabled()) {
            throw new InvalidJwtTokenException("User account is disabled.");
        }

        return token;
    }

    @Override
    public void revoke(String refreshToken) {

        RefreshToken token = validate(refreshToken);

        token.setRevoked(true);

        refreshTokenRepository.save(token);
    }

    @Override
    public void revokeAllByUser(User user) {

        refreshTokenRepository.findByUserAndRevokedFalse(user)
                .forEach(token -> token.setRevoked(true));
    }

    @Override
    public void deleteExpiredTokens() {
        refreshTokenRepository.deleteByExpiresAtBefore(Instant.now());
    }

//    @Override
//    public TokenResponse rotate(String refreshToken) {
//
//        RefreshToken storedToken = validate(refreshToken);
//
//        User user = storedToken.getUser();
//
//        storedToken.setRevoked(true);
//        refreshTokenRepository.save(storedToken);
//
//        String accessToken =
//                jwtService.generateAccessToken(user);
//
//        String newRefreshToken =
//                jwtService.generateRefreshToken(user);
//
//        save(
//                user,
//                newRefreshToken,
//                jwtService.getExpiration(newRefreshToken)
//        );
//
//        return jwtService.createTokenResponse(accessToken);
//    }

    @Override
    @Transactional
    public TokenRotationResult rotate(String refreshToken) {

        RefreshToken storedToken = validate(refreshToken);

        User user = storedToken.getUser();

        // Revoke old refresh token
        storedToken.setRevoked(true);
        refreshTokenRepository.save(storedToken);

        // Generate new tokens
        String accessToken =
                jwtService.generateAccessToken(user);

        String newRefreshToken =
                jwtService.generateRefreshToken(user);

        // Save new refresh token
        save(
                user,
                newRefreshToken,
                jwtService.getExpiration(newRefreshToken)
        );

        return new TokenRotationResult(
                user,
                accessToken,
                newRefreshToken
        );
    }
}