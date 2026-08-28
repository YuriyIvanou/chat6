package com.example.chat6.service;

import com.example.chat6.dto.ChatDirectRequestDto;
import com.example.chat6.dto.ChatResponseDto;

import java.util.UUID;

// TODO:
public interface ChatService {

    ChatResponseDto createPrivate(ChatDirectRequestDto request);

    ChatResponseDto getChat(UUID id);
}
