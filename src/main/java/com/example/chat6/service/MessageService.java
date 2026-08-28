package com.example.chat6.service;

import com.example.chat6.dto.MessageRequestDto;
import com.example.chat6.dto.MessageResponseDto;
import com.example.chat6.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface MessageService {

    MessageResponseDto sendMessage(UUID chatId, MessageRequestDto messageRequestDto, User user);

    Page<MessageResponseDto> getMessages(Pageable pageable, UUID chatId);
}
