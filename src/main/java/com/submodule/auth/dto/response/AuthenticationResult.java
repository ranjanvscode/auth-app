package com.submodule.auth.dto.response;

public record AuthenticationResult(
        AuthResponse response,
        String refreshToken
) {
}
