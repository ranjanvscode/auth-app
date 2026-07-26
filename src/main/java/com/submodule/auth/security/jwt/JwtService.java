package com.submodule.auth.security.jwt;

import com.submodule.auth.config.JwtProperties;
import com.submodule.auth.dto.response.TokenResponse;
import com.submodule.auth.entity.Role;
import com.submodule.auth.entity.User;
import com.submodule.auth.enums.RoleName;
import com.submodule.auth.exception.jwt.InvalidJwtTokenException;
import com.submodule.auth.enums.TokenType;
import com.submodule.auth.util.UserHelper;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.time.Instant;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import javax.crypto.SecretKey;

@Service
@Getter
public class JwtService {

    private final JwtProperties jwtProperties;
    private final long refreshTtlSeconds;
    private final long accessTtlSeconds;
    private final SecretKey secretKey;
    private final String issuer;

    public JwtService(JwtProperties jwtProperties) {

        this.jwtProperties = jwtProperties;
        String secret = jwtProperties.getSecret();

        if (secret == null || secret.length() < 64) {
            throw new IllegalArgumentException(
                    "JWT secret must be at least 64 hexadecimal characters."
            );
        }

        this.secretKey = Keys.hmacShaKeyFor(
                HexFormat.of().parseHex(jwtProperties.getSecret())
        );

        this.accessTtlSeconds = jwtProperties.getAccessTtlSeconds();
        this.refreshTtlSeconds = jwtProperties.getRefreshTtlSeconds();
        this.issuer = jwtProperties.getIssuer();
    }

    //Generate access token
    public String generateAccessToken(User user) {
        Instant now = Instant.now();
        List<RoleName> roles = user.getRoles() == null ? List.of() : user.getRoles().stream().map(Role::getName).toList();

        return Jwts.builder()
                .claims()
                    .id(UUID.randomUUID().toString())
                    .subject(user.getId().toString())
                    .issuer(issuer)
                    .issuedAt(Date.from(now))
                    .expiration(Date.from(now.plusSeconds(accessTtlSeconds)))
                    .add(JwtConstants.CLAIM_EMAIL, user.getEmail())
                    .add(JwtConstants.CLAIM_ROLES, roles)
                    .add(JwtConstants.CLAIM_TOKEN_TYPE, TokenType.ACCESS.name())
                    .and()
                    .signWith(secretKey)
                .compact();
    }

    //Generate refresh token
    public String generateRefreshToken(User user) {
        Instant now = Instant.now();

        return Jwts.builder()
                .claims()
                    .id(UUID.randomUUID().toString())
                    .subject(user.getId().toString())
                    .issuer(issuer)
                    .issuedAt(Date.from(now))
                    .expiration(Date.from(now.plusSeconds(refreshTtlSeconds)))
                    .add(JwtConstants.CLAIM_TOKEN_TYPE, TokenType.REFRESH.name())
                    .and()
                    .signWith(secretKey)
                .compact();
    }

    public TokenResponse createTokenResponse(String accessToken, String refreshToken) {
        return new TokenResponse(
                accessToken,
                refreshToken,
                JwtConstants.AUTH_SCHEME_BEARER,
                accessTtlSeconds,
                refreshTtlSeconds
        );
    }

    //Parse the token
    public Jws<Claims> parseToken(String token) {

        if (token == null || token.isBlank()) {
            throw new InvalidJwtTokenException("Refresh token is required.");
        }

        try {
            return Jwts.parser()
                    .verifyWith(secretKey)
                    .build()
                    .parseSignedClaims(token);
        }catch (JwtException  e) {
            throw new InvalidJwtTokenException("Invalid JWT token.");
        }
    }

    public boolean isAccessToken(String token) {
        Claims claims = parseToken(token).getPayload();
        return TokenType.ACCESS.name()
                .equals(claims.get(JwtConstants.CLAIM_TOKEN_TYPE));
    }

    public boolean isRefreshToken(String token) {
        Claims claims = parseToken(token).getPayload();
        return TokenType.REFRESH.name()
                .equals(claims.get(JwtConstants.CLAIM_TOKEN_TYPE));
    }

    public Instant getExpiration(String token) {
        return parseToken(token)
                .getPayload()
                .getExpiration()
                .toInstant();
    }

    public UUID getUserId(String token) {
        Claims claims = parseToken(token).getPayload();
        return UserHelper.fromStringToUUID(claims.getSubject());
    }

    public String getJtiId(String token) {
        return parseToken(token).getPayload().getId();
    }
}
