package com.example.chat6.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MessageRequestDto(@NotBlank @Size(max = 1000) String content) {
}
