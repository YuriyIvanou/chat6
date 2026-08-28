package com.example.chat6.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class UserResponseDto {

    private UUID id;
    private String username;
    private Boolean isActive;
    private String email;
    private String login;
}
