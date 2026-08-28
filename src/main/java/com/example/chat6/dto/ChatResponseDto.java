package com.example.chat6.dto;

import java.util.UUID;

public record ChatResponseDto(
        UUID id,
        String title,
        boolean isGroup
) {
}
