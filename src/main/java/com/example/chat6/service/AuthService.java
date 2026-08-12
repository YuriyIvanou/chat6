package com.example.chat6.service;


import com.example.chat6.dto.AuthResponse;
import com.example.chat6.dto.RegisterRequest;
import com.example.chat6.entity.AuthCredentials;
import com.example.chat6.entity.User;
import com.example.chat6.repository.UserRepository;
import com.example.chat6.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;


    public AuthResponse register(RegisterRequest registerRequest) {
        if(userRepository.existsByUsername(registerRequest.username())){
            throw new RuntimeException("Username is already in use" + registerRequest.username());
        }

        User user = new User();
        user.setUsername(registerRequest.username());
        AuthCredentials credentials = new AuthCredentials();
        credentials.setPasswordHash(passwordEncoder.encode(registerRequest.password()));
        credentials.setEmail(registerRequest.email());
        credentials.setLogin(registerRequest.login());
        user.setAuthCredentials(credentials);
        credentials.setUser(user);
        userRepository.save(user);

        return new AuthResponse(jwtService.generateToken(user));
    }


}
