package com.example.chat6.service;

import com.example.chat6.dto.MessageRequestDto;
import com.example.chat6.dto.MessageResponseDto;
import com.example.chat6.entity.Chat;
import com.example.chat6.entity.Message;
import com.example.chat6.entity.User;
import com.example.chat6.repository.ChatRepository;
import com.example.chat6.repository.MessageRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MessageServiceImpl implements MessageService {

    final private MessageRepository messageRepository;
    final private ChatRepository chatRepository;

    @Transactional
    public MessageResponseDto sendMessage(UUID chatId, MessageRequestDto messageRequestDto, User user) {
        Chat chat = chatRepository.getReferenceById(chatId);

        Message message = new Message();
        message.setChat(chat);
        message.setUser(user);
        message.setCreatedAt(Instant.now());
        message.setContent(messageRequestDto.content());
        Message savedMessage = messageRepository.save(message);

        return mapMessageToResponse(savedMessage);
    }

    @Transactional
    public Page<MessageResponseDto> getMessages(Pageable pageable, UUID chatId) {
        return messageRepository
                .findByChatId(chatId, pageable)
                .map(this::mapMessageToResponse);
    }


    private MessageResponseDto mapMessageToResponse(Message message) {

        return new MessageResponseDto(
                message.getId(),
                message.getCreatedAt(),
                message.getChat().getId(),
                message.getUser().getUserId(),
                message.getContent());
    }
}
