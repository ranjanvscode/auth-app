package com.submodule.auth.service;

import com.submodule.auth.dto.request.LoginRequest;
import com.submodule.auth.dto.request.LogoutRequest;
import com.submodule.auth.dto.request.RefreshTokenRequest;
import com.submodule.auth.dto.request.RegisterRequest;
import com.submodule.auth.dto.response.AuthResponse;
import com.submodule.auth.dto.response.MessageResponse;
import com.submodule.auth.dto.response.TokenResponse;
import com.submodule.auth.dto.response.UserResponse;

public interface AuthService {

    UserResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    MessageResponse logout(LogoutRequest request);

    TokenResponse refresh(RefreshTokenRequest request);
}
