package com.submodule.auth.service;

import com.submodule.auth.dto.UserDto;
import com.submodule.auth.dto.request.UpdateUserRequest;
import com.submodule.auth.dto.response.UserResponse;
import com.submodule.auth.enums.Provider;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface UserService{

    UserResponse updateUser(UpdateUserRequest updateUserRequest, String id);
    void deleteUser(String userId);
    UserDto getUser(UserDto userDto);
    UserResponse getUserById(String userId);
    UserResponse getUserByEmail(String email);
    boolean isUserExistByEmail(String email);
    boolean isUserExistById(String id);
    Page<UserResponse> getUsers(
            String search,
            Provider provider,
            Boolean enabled,
            Boolean emailVerified,
            Boolean phoneVerified,
            Pageable pageable
    );
}