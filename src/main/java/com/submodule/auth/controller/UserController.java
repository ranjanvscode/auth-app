package com.submodule.auth.controller;

import com.submodule.auth.dto.request.RegisterRequest;
import com.submodule.auth.dto.request.UpdateUserRequest;
import com.submodule.auth.dto.response.UserResponse;
import com.submodule.auth.entity.User;
import com.submodule.auth.mapper.UserMapper;
import com.submodule.auth.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/user")
@AllArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {

        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/email/{emailId}")
    public ResponseEntity<UserResponse> getUserByEmail(@PathVariable String emailId) {
        return ResponseEntity.ok(userService.getUserByEmail(emailId));
    }

    @GetMapping("/me")
    public UserResponse me(Authentication authentication) {

        User user = (User) authentication.getPrincipal();

        return userMapper.toResponse(user);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable String id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteUserById(@PathVariable String id) {
        userService.deleteUser(id);
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<UserResponse> updateUser(@RequestBody UpdateUserRequest updateUserRequest ,@PathVariable String id){
        return ResponseEntity.ok(userService.updateUser(updateUserRequest,id));
    }
}
