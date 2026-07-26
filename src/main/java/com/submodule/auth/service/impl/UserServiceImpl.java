package com.submodule.auth.service.impl;

import com.submodule.auth.dto.UserDto;
import com.submodule.auth.dto.request.RegisterRequest;
import com.submodule.auth.dto.request.UpdateUserRequest;
import com.submodule.auth.dto.response.UserResponse;
import com.submodule.auth.entity.User;
import com.submodule.auth.exception.user.EmailAlreadyExistsException;
import com.submodule.auth.exception.user.UserNotFoundException;
import com.submodule.auth.util.UserHelper;
import com.submodule.auth.mapper.UserMapper;
import com.submodule.auth.repository.UserRepository;
import com.submodule.auth.service.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper  userMapper;

    @Override
    @Transactional
    public UserResponse updateUser(UpdateUserRequest updateUserRequest, String id) {
        UUID userId = UserHelper.fromStringToUUID(id);
        User user = userRepository.findById(userId).orElseThrow(UserNotFoundException::new);

        if (updateUserRequest.name() != null) {
            user.setName(updateUserRequest.name());
        }

        if (updateUserRequest.phoneNumber() != null) {
            user.setPhoneNumber(updateUserRequest.phoneNumber());
        }

        if (updateUserRequest.gender() != null) {
            user.setGender(updateUserRequest.gender());
        }

        if (updateUserRequest.imageUrl() != null) {
            user.setImageUrl(updateUserRequest.imageUrl());
        }
        userRepository.save(user);
        return userMapper.toResponse(user);
    }

    @Override
    public void deleteUser(String  userId) {
        UUID id = UserHelper.fromStringToUUID(userId);
        User user = userRepository.findById(id).orElseThrow(UserNotFoundException::new);
        userRepository.delete(user);
    }

    @Override
    public UserDto getUser(UserDto userDto) {
        return null;
    }

    @Override
    public UserResponse getUserById(String id) {
        return userMapper.toResponse(userRepository.findById(UserHelper.fromStringToUUID(id))
                          .orElseThrow(UserNotFoundException::new));
    }

    @Override
    public UserResponse getUserByEmail(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException(email));

        return userMapper.toResponse(user);
    }

    @Override
    public List<UserResponse> getAllUsers() {
        return userMapper.toResponseList(userRepository.findAll());
    }

    @Override
    public boolean isUserExistByEmail(String email) {
        return userRepository.findByEmail(email).isPresent();
    }

    @Override
    public boolean isUserExistById(String id) {
        return userRepository.findById(UserHelper.fromStringToUUID(id)).isPresent();
    }
}
