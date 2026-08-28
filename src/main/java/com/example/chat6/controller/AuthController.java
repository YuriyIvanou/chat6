package com.example.chat6.controller;

import com.example.chat6.dto.LoginRequest;
import com.example.chat6.dto.LoginResponse;
import com.example.chat6.dto.RegisterResponse;
import com.example.chat6.dto.RegisterRequest;
import com.example.chat6.service.AuthServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/*Контроллер принимает JSON, сам(через сервис) вызывает AuthenticationManager так делают REST API поверх сессионной аутентификации.*/

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    // TODO: add redirect to login, if registration is successfully

    private final AuthServiceImpl authServiceImpl;

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(@RequestBody RegisterRequest registerRequest) {
        return ResponseEntity.ok(authServiceImpl.register(registerRequest));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        return ResponseEntity.ok(authServiceImpl.login(loginRequest));
    }
}
