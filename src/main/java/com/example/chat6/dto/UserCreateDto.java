package com.example.chat6.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserCreateDto {
    @NotBlank(message = "Name can not be null")
    private String username;

    @NotBlank(message = "password can noy be null")
    private String password;

    @Email(message = "incorrect email")
    private String email;

    @NotBlank(message = "login can not be null")
    private String login;
}
