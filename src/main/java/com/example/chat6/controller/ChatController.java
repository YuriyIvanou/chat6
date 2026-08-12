package com.example.chat6.controller;

import com.example.chat6.dto.MessageDto;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    // Клиент отправляет сюда: /app/sendMessage
    @MessageMapping("/send-message")
    @SendTo("/topic/messages")
    public MessageDto broadcastMessage(MessageDto messageDto) {
        return messageDto;
    }
}
