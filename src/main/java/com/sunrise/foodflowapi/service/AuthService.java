package com.sunrise.foodflowapi.service;

import com.sunrise.foodflowapi.dto.UserRequest;
import com.sunrise.foodflowapi.dto.UserResponse;
import com.sunrise.foodflowapi.dto.auth.AuthResponse;
import com.sunrise.foodflowapi.dto.auth.LoginRequest;

public interface AuthService {

    UserResponse register(UserRequest request);
    AuthResponse login(LoginRequest request);
    void logout(String refreshToken);
    AuthResponse refresh(String refreshToken);

}
