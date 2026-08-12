package com.example.chat6.service;

import com.example.chat6.dto.UserCreateDto;
import com.example.chat6.dto.UserResponseDto;

import java.util.List;

// Интерфейс для гибкости (полиморфизм)
public interface UserService {

    UserResponseDto createUser(UserCreateDto request);
    List<UserResponseDto> getAllUsers();
}
