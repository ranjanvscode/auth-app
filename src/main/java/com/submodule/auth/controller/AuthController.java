package com.submodule.auth.controller;

import com.submodule.auth.dto.request.LoginRequest;
import com.submodule.auth.dto.request.LogoutRequest;
import com.submodule.auth.dto.request.RefreshTokenRequest;
import com.submodule.auth.dto.request.RegisterRequest;
import com.submodule.auth.dto.response.*;
import com.submodule.auth.exception.jwt.InvalidJwtTokenException;
import com.submodule.auth.mapper.UserMapper;
import com.submodule.auth.security.jwt.JwtService;
import com.submodule.auth.service.AuthService;
import com.submodule.auth.service.CookieService;
import com.submodule.auth.service.RefreshTokenService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@AllArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final CookieService cookieService;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> registerUser(@Valid @RequestBody RegisterRequest registerRequest) {

        return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(registerRequest));
    }

//    @PostMapping("/login")
//    public ResponseEntity<AuthResponse> login(
//            @Valid @RequestBody LoginRequest request) {
//        return ResponseEntity.ok(authService.login(request));
//    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody LoginRequest request) {

        AuthenticationResult result =
                authService.login(request);

        ResponseCookie refreshCookie =
                cookieService.createRefreshTokenCookie(
                        result.refreshToken()
                );

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.SET_COOKIE,
                        refreshCookie.toString()
                )
                .body(result.response());
    }

//    @PostMapping("/refresh")
//    public ResponseEntity<TokenResponse> refresh(@Valid @RequestBody RefreshTokenRequest  refreshTokenRequest) {
//        return ResponseEntity.ok(authService.refresh(refreshTokenRequest));
//    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refresh(HttpServletRequest request) {

        String refreshToken =
                cookieService.extractRefreshToken(request);

        if (refreshToken == null || refreshToken.isBlank()) {
            throw new InvalidJwtTokenException(
                    "Refresh token is missing."
            );
        }

        AuthenticationResult result =
                authService.refresh(refreshToken);

        ResponseCookie refreshCookie =
                cookieService.createRefreshTokenCookie(
                        result.refreshToken()
                );

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.SET_COOKIE,
                        refreshCookie.toString()
                )
                .body(result.response());
    }

//    @PostMapping("/logout")
//    public ResponseEntity<MessageResponse> logout(@Valid @RequestBody LogoutRequest request) {
//
//        MessageResponse response = authService.logout(request);
//
//        return ResponseEntity.ok(response);
//    }

    @PostMapping("/logout")
    public ResponseEntity<MessageResponse> logout(HttpServletRequest request) {

        String refreshToken =
                cookieService.extractRefreshToken(request);

        if (refreshToken == null || refreshToken.isBlank()) {
            throw new InvalidJwtTokenException(
                    "Refresh token is missing."
            );
        }

        MessageResponse response =
                authService.logout(refreshToken);

        ResponseCookie deleteCookie =
                cookieService.deleteRefreshTokenCookie();

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.SET_COOKIE,
                        deleteCookie.toString()
                )
                .body(response);
    }
}