package com.example.chat6.dto;

import java.time.Instant;
import java.util.UUID;

public record MessageResponseDto(
        UUID id,
        Instant createdAt,
        UUID chatId,
        UUID userId,
        String content
) {
}
