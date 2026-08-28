package com.example.chat6.service;


import com.example.chat6.dto.RegisterResponse;
import com.example.chat6.dto.LoginRequest;
import com.example.chat6.dto.LoginResponse;
import com.example.chat6.dto.RegisterRequest;
import com.example.chat6.entity.AuthCredentials;
import com.example.chat6.entity.User;
import com.example.chat6.repository.UserRepository;
import com.example.chat6.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    // TODO: Создать собственные кастомные исключения (например, UsernameAlreadyExistsException, BadCredentialsException).

    @Override
    public RegisterResponse register(RegisterRequest registerRequest) {
        if (userRepository.existsByUsername(registerRequest.username())) {
            throw new RuntimeException("Username is already used" + registerRequest.username());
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
        return new RegisterResponse("Successfully registered");
    }

    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.username(),
                        loginRequest.password()
                )
        );
        User user = userRepository.findByUsername(loginRequest.username())
                .orElseThrow(() -> new RuntimeException("Incorrect username or password"));
        return new LoginResponse(jwtService.generateToken(user));
    }
}
