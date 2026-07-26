package com.submodule.auth.dto;

import com.submodule.auth.enums.Provider;
import lombok.*;

import java.time.Instant;
import java.util.Set;
import java.util.UUID;

@Builder
public record UserDto(

        UUID id,
        String name,
        String gender,
        String email,
        String phoneNumber,
        String password,
        String imageUrl,
        Instant createdDate,
        Instant updateDate,
        boolean enabled,
        Provider provider,
        String providerId,
        Set<RoleDto> roles

) {}
