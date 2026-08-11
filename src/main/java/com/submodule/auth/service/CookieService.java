package com.submodule.auth.service;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseCookie;

public interface CookieService {

    ResponseCookie createRefreshTokenCookie(String refreshToken);

    ResponseCookie deleteRefreshTokenCookie();

    String extractRefreshToken(HttpServletRequest request);

}
