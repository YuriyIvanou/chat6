package com.example.chat6.controller;

import com.example.chat6.dto.ChatDirectRequestDto;
import com.example.chat6.dto.ChatResponseDto;
import com.example.chat6.entity.User;
import com.example.chat6.service.ChatServiceImpl;
import lombok.AllArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/chats")
@AllArgsConstructor
public class ChatController {

    private ChatServiceImpl chatService;

    // TODO:
    @PostMapping("/direct")
    public ChatResponseDto createDirectChat(@RequestBody ChatDirectRequestDto request, @AuthenticationPrincipal User user){
        return chatService.createDirect(user.getUserId(),request.directUserId() );
    }

    // TODO: @AuthenticationPrincipal User user добавить, список чатов конкретного пользователя
    @GetMapping
    public List<ChatResponseDto> getChats(){
        return chatService.getAllChats();
    }
}
