package com.example.chat6.service;


import com.example.chat6.dto.UserCreateDto;
import com.example.chat6.dto.UserResponseDto;
import com.example.chat6.entity.AuthCredentials;
import com.example.chat6.entity.User;
import com.example.chat6.repository.AuthCredentialsRepository;
import com.example.chat6.repository.UserRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final AuthCredentialsRepository authCredentialsRepository;

    // Внедрение зависимости через конструктор (Рекомендуемый подход)
    // Аннотация @Autowired здесь не нужна, если конструктор один
    public UserServiceImpl(UserRepository userRepository, AuthCredentialsRepository authCredentialsRepository) {
        this.userRepository = userRepository;
        this.authCredentialsRepository = authCredentialsRepository;
    }
    @PreAuthorize("hasRole('ADMIN')")
    @Override
    @Transactional
    public UserResponseDto createUser(UserCreateDto request) {

        if (authCredentialsRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        if (authCredentialsRepository.existsByLogin(request.getLogin())) {
            throw new RuntimeException("Login already exists");
        }

        User userEntity = new User();
        userEntity.setUsername(request.getUsername());
        AuthCredentials credentials = new AuthCredentials();
        credentials.setLogin(request.getLogin());
        credentials.setEmail(request.getEmail());
        credentials.setPasswordHash(request.getPassword());
        credentials.setUser(userEntity);
        userEntity.setAuthCredentials(credentials);
        // Используем внедренную зависимость, не создавая её через 'new'
        User savedUser = userRepository.save(userEntity);
        return mapUserToResponse(savedUser);
    }

    @Override
    public List<UserResponseDto> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::mapUserToResponse)
                .collect(Collectors.toList());
    }

    private UserResponseDto mapUserToResponse(User userEntity) {
        UserResponseDto userResponseDto = new UserResponseDto();
        userResponseDto.setId(userEntity.getUserID());
        userResponseDto.setUsername(userEntity.getUsername());
        if (userEntity.getAuthCredentials() != null) {
            userResponseDto.setLogin(userEntity.getAuthCredentials().getLogin());
            userResponseDto.setEmail(userEntity.getAuthCredentials().getEmail());
        }
        return userResponseDto;
    }
}
