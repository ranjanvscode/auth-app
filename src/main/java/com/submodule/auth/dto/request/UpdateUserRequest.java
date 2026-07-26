package com.submodule.auth.dto.request;

import com.submodule.auth.enums.Gender;
import jakarta.validation.constraints.Pattern;

public record UpdateUserRequest(

        String name,

        Gender gender,

        @Pattern(regexp = "^\\d{10}$")
        String phoneNumber,

        String imageUrl

) {}
