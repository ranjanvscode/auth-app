package com.submodule.auth.service.impl;

import com.submodule.auth.config.JwtProperties;
import com.submodule.auth.dto.request.LoginRequest;
import com.submodule.auth.dto.request.LogoutRequest;
import com.submodule.auth.dto.request.RefreshTokenRequest;
import com.submodule.auth.dto.request.RegisterRequest;
import com.submodule.auth.dto.response.*;
import com.submodule.auth.entity.Role;
import com.submodule.auth.entity.User;
import com.submodule.auth.exception.user.EmailAlreadyExistsException;
import com.submodule.auth.mapper.UserMapper;
import com.submodule.auth.repository.UserRepository;
import com.submodule.auth.security.jwt.JwtService;
import com.submodule.auth.service.AuthService;
import com.submodule.auth.service.RefreshTokenService;
import com.submodule.auth.service.RoleService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService  jwtService;
    private final RefreshTokenService refreshTokenService;
    private final UserMapper userMapper;
    private final JwtProperties jwtProperties;
    private final RoleService roleService;


    @Override
    @Transactional
    public UserResponse register(RegisterRequest request) {
        // Check email already exists
        if (userRepository.existsByEmail(request.email())) {
            throw new EmailAlreadyExistsException(request.email());
        }

        // Convert DTO -> Entity
        User user = userMapper.toEntity(request);

        // Encode password
        user.setPassword(passwordEncoder.encode(request.password()));

        // Assign default role
        Role userRole = roleService.getDefaultUserRole();
        user.getRoles().add(userRole);

        User savedUser = userRepository.save(user);
        return userMapper.toResponse(savedUser);
    }

//    @Override
//    public AuthResponse login(LoginRequest request) {
//
//        Authentication authentication =
//                authenticationManager.authenticate(
//                        new UsernamePasswordAuthenticationToken(
//                                request.email(),
//                                request.password()
//                        )
//                );
//
//        User user = (User) authentication.getPrincipal();
//
//        String accessToken =
//                jwtService.generateAccessToken(user);
//
//        String refreshToken =
//                jwtService.generateRefreshToken(user);
//
//        refreshTokenService.save(
//                user,
//                refreshToken,
//                jwtService.getExpiration(refreshToken)
//        );
//
//        TokenResponse tokenResponse = jwtService.createTokenResponse(accessToken, refreshToken);
//        UserResponse userResponse = userMapper.toResponse(user);
//        return new AuthResponse(userResponse, tokenResponse);
//    }

    @Override
    @Transactional
    public AuthenticationResult login(LoginRequest request) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.email(),
                                request.password()
                        )
                );

        User user = (User) authentication.getPrincipal();

        String accessToken =
                jwtService.generateAccessToken(user);

        String refreshToken =
                jwtService.generateRefreshToken(user);

        refreshTokenService.save(
                user,
                refreshToken,
                jwtService.getExpiration(refreshToken)
        );

        TokenResponse tokenResponse =
                jwtService.createTokenResponse(accessToken);

        UserResponse userResponse =
                userMapper.toResponse(user);

        AuthResponse authResponse =
                new AuthResponse(
                        userResponse,
                        tokenResponse
                );

        return new AuthenticationResult(
                authResponse,
                refreshToken
        );
    }

//    @Override
//    public MessageResponse logout(LogoutRequest request) {
//        refreshTokenService.revoke(request.refreshToken());
//        return new MessageResponse("Logged out successfully.");
//    }

    @Override
    @Transactional
    public MessageResponse logout(String refreshToken) {

        refreshTokenService.revoke(refreshToken);

        return new MessageResponse(
                "Logged out successfully."
        );
    }

//    @Override
//    public TokenResponse refresh(RefreshTokenRequest request) {
//        return refreshTokenService.rotate(
//                request.refreshToken()
//        );
//    }

    @Override
    public AuthenticationResult refresh(String refreshToken) {

        TokenRotationResult result =
                refreshTokenService.rotate(refreshToken);

        TokenResponse tokenResponse =
                jwtService.createTokenResponse(
                        result.accessToken()
                );

        UserResponse userResponse =
                userMapper.toResponse(result.user());

        AuthResponse authResponse =
                new AuthResponse(
                        userResponse,
                        tokenResponse
                );

        return new AuthenticationResult(
                authResponse,
                result.refreshToken()
        );
    }
}
