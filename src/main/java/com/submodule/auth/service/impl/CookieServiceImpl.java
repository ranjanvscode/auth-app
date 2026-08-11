package com.submodule.auth.service.impl;

import com.submodule.auth.config.JwtProperties;
import com.submodule.auth.service.CookieService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CookieServiceImpl implements CookieService {

    private final JwtProperties jwtProperties;

    @Override
    public ResponseCookie createRefreshTokenCookie(String refreshToken) {

        return ResponseCookie.from(
                        jwtProperties.getRefreshTokenCookieName(),
                        refreshToken
                )
                .httpOnly(jwtProperties.isCookieHttpOnly())
                .secure(jwtProperties.isCookieSecure())
                .sameSite(jwtProperties.getCookieSameSite())
                .path("/")
                .maxAge(jwtProperties.getRefreshTtlSeconds())
                .build();
    }

    @Override
    public ResponseCookie deleteRefreshTokenCookie() {

        return ResponseCookie.from(
                        jwtProperties.getRefreshTokenCookieName(),
                        ""
                )
                .httpOnly(jwtProperties.isCookieHttpOnly())
                .secure(jwtProperties.isCookieSecure())
                .sameSite(jwtProperties.getCookieSameSite())
                .path("/")
                .maxAge(0)
                .build();
    }

    @Override
    public String extractRefreshToken(HttpServletRequest request) {

        Cookie[] cookies = request.getCookies();

        if (cookies == null) {
            return null;
        }

        for (Cookie cookie : cookies) {

            if (jwtProperties.getRefreshTokenCookieName().equals(cookie.getName())) {
                return cookie.getValue();
            }
        }

        return null;
    }
}