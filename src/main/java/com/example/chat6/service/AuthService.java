package com.example.chat6.service;

import com.example.chat6.dto.RegisterResponse;
import com.example.chat6.dto.LoginRequest;
import com.example.chat6.dto.LoginResponse;
import com.example.chat6.dto.RegisterRequest;

public interface AuthService {

    RegisterResponse register(RegisterRequest registerRequest);

    LoginResponse login(LoginRequest loginRequest);
}
