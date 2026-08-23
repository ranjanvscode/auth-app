package com.submodule.auth.controller;

import com.submodule.auth.dto.response.UserResponse;
import com.submodule.auth.enums.Provider;
import com.submodule.auth.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/users")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminUserController {

    private final UserService userService;

    @GetMapping
    public Page<UserResponse> getUsers(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Provider provider,
            @RequestParam(required = false) Boolean enabled,
            @RequestParam(required = false) Boolean emailVerified,
            @RequestParam(required = false) Boolean phoneVerified,
            Pageable pageable
    ) {
        return userService.getUsers(
                search,
                provider,
                enabled,
                emailVerified,
                phoneVerified,
                pageable
        );
    }

    @GetMapping("/{id}")
    public UserResponse getUser(@PathVariable String id) {
        return userService.getUserById(id);
    }
}
