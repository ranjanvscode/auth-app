package com.submodule.auth.dto.response;

public record AuthResponse(

        UserResponse user,

        TokenResponse token

) {
}
