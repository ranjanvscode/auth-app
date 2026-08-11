package com.submodule.auth.dto.response;

import com.submodule.auth.entity.User;

public record TokenRotationResult(
        User user,
        String accessToken,
        String refreshToken
) {
}
