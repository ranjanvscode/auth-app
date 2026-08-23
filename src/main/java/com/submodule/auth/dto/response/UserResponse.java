package com.submodule.auth.dto.response;

import com.submodule.auth.dto.RoleDto;
import com.submodule.auth.enums.Provider;
import lombok.Builder;

import java.time.Instant;
import java.util.Set;
import java.util.UUID;

@Builder
public record UserResponse(

        UUID id,
        String name,
        String gender,
        String email,
        boolean emailVerified,
        String phoneNumber,
        boolean phoneVerified,
        String imageUrl,
        boolean enabled,
        Provider provider,
        Instant createdDate,
        Instant updateDate,
        Set<RoleDto> roles
) {}
