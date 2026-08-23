package com.submodule.auth.service;

import com.submodule.auth.dto.request.LoginRequest;
import com.submodule.auth.dto.request.RegisterRequest;
import com.submodule.auth.dto.response.*;

public interface AuthService {

    UserResponse register(RegisterRequest request);

    AuthenticationResult login(LoginRequest request);

    MessageResponse logout(String refreshToken);

    AuthenticationResult refresh(String request);
}
