package com.submodule.auth.service;

import com.submodule.auth.dto.UserDto;
import com.submodule.auth.dto.request.RegisterRequest;
import com.submodule.auth.dto.request.UpdateUserRequest;
import com.submodule.auth.dto.response.UserResponse;
import com.submodule.auth.entity.User;

import java.util.List;

public interface UserService{

    UserResponse updateUser(UpdateUserRequest updateUserRequest, String id);
    void deleteUser(String userId);
    UserDto getUser(UserDto userDto);
    UserResponse getUserById(String userId);
    UserResponse getUserByEmail(String email);
    List<UserResponse> getAllUsers();
    boolean isUserExistByEmail(String email);
    boolean isUserExistById(String id);
}