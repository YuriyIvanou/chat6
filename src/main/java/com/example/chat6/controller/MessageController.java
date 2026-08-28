package com.example.chat6.controller;

import com.example.chat6.dto.MessageRequestDto;
import com.example.chat6.dto.MessageResponseDto;
import com.example.chat6.entity.User;
import com.example.chat6.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/chats/{chatId}/messages")
@RequiredArgsConstructor
public class MessageController {
    private final MessageService messageService;

    @PostMapping
    public MessageResponseDto addMessage(
            @PathVariable UUID chatId,
            @RequestBody MessageRequestDto requestDto,
            @AuthenticationPrincipal User user) {
        return messageService.sendMessage(chatId, requestDto, user);
    }

    @GetMapping
    public ResponseEntity<List<MessageResponseDto>> getMessages(
            @PageableDefault(size = 3, sort = "createdAt") Pageable pageable,
            @PathVariable UUID chatId) {
        Page<MessageResponseDto> messages = messageService.getMessages(pageable, chatId);
        return ResponseEntity.ok(messages.getContent());
    }
}
