package com.submodule.auth.controller;

import com.submodule.auth.dto.request.LoginRequest;
import com.submodule.auth.dto.request.LogoutRequest;
import com.submodule.auth.dto.request.RefreshTokenRequest;
import com.submodule.auth.dto.request.RegisterRequest;
import com.submodule.auth.dto.response.AuthResponse;
import com.submodule.auth.dto.response.MessageResponse;
import com.submodule.auth.dto.response.TokenResponse;
import com.submodule.auth.dto.response.UserResponse;
import com.submodule.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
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
    private final AuthenticationManager authenticationManager;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> registerUser(@Valid @RequestBody RegisterRequest registerRequest) {

        return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(registerRequest));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/refresh")
    public ResponseEntity<TokenResponse> refresh(@Valid @RequestBody RefreshTokenRequest  refreshTokenRequest) {
        return ResponseEntity.ok(authService.refresh(refreshTokenRequest));
    }

    @PostMapping("/logout")
    public ResponseEntity<MessageResponse> logout(@Valid @RequestBody LogoutRequest request) {

        MessageResponse response = authService.logout(request);

        return ResponseEntity.ok(response);
    }
}
