package com.submodule.auth.service;

import com.submodule.auth.dto.request.LoginRequest;
import com.submodule.auth.dto.request.LogoutRequest;
import com.submodule.auth.dto.request.RefreshTokenRequest;
import com.submodule.auth.dto.request.RegisterRequest;
import com.submodule.auth.dto.response.*;

public interface AuthService {

    UserResponse register(RegisterRequest request);

    AuthenticationResult login(LoginRequest request);

//    AuthResponse login(LoginRequest request);

//    MessageResponse logout(LogoutRequest request);

    MessageResponse logout(String refreshToken);

//    TokenResponse refresh(RefreshTokenRequest request);
    AuthenticationResult refresh(String request);
}
