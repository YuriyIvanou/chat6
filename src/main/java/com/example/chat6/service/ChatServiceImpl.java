package com.example.chat6.service;

import com.example.chat6.dto.ChatDirectRequestDto;
import com.example.chat6.dto.ChatResponseDto;
import com.example.chat6.entity.Chat;
import com.example.chat6.entity.ChatMember;
import com.example.chat6.entity.User;
import com.example.chat6.repository.ChatMemberRepository;
import com.example.chat6.repository.ChatRepository;
import com.example.chat6.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ChatServiceImpl implements ChatService {


    private final ChatRepository chatRepository;
    private final UserRepository userRepository;
    private final ChatMemberRepository chatMemberRepository;

    @Transactional
    @Override
    public ChatResponseDto createPrivate(ChatDirectRequestDto request) {

        // TODO: проверяем что чата еще не существует, Если существует — сервис должен просто вернуть ID старого чата.

        // TODO: Создание двух записей ChatMember: В этой же транзакции создаются две связи:
        //  ChatMember №1: Ссылка на Chat + Ссылка на User А.
        //  ChatMember №2: Ссылка на Chat + Ссылка на User Б

        // TODO: Создайте кастомное исключение UserNotFoundException
        userRepository.findById(request.directUserId()).orElseThrow(() -> new RuntimeException("User not found"));
        Chat chat = new Chat();
        chat.setTitle(null); // TODO: надо назвать чат именем пользователя, или принимать от запроса название группы
        chat.setIs_group(false);
        chatRepository.save(chat);
        return toChatResponse(chat);
    }

    @Override
    public ChatResponseDto getChat(UUID id) {
        return toChatResponse(chatRepository.getReferenceById(id));
    }

    public List<ChatResponseDto> getAllChats() {
        return chatRepository
                .findAll()
                .stream()
                .map(this::toChatResponse)
                .collect(Collectors.toList());
    }

    // TODO:
    public ChatResponseDto addMember(Chat chatId, UUID userId) {
        addChatMember(chatId, userId);
        return null;
    }

    private ChatResponseDto toChatResponse(Chat chat) {
        return new ChatResponseDto(chat.getId(), chat.getTitle(), chat.getIs_group());
    }

    // TODO: 2 метода createDirect createPrivate
    @Transactional
    public ChatResponseDto createDirect(UUID creatorId, UUID recipientId) {
        Optional<Chat> existingChat = chatRepository.findDirect(creatorId, recipientId);
        if (existingChat.isPresent()) {
            return toChatResponse(existingChat.get());
        }
        Chat chat = new Chat();
        chat.setTitle(null);
        chat.setIs_group(false);
        chatRepository.save(chat);
        addChatMember(chat, creatorId);
        addChatMember(chat, recipientId);
        return toChatResponse(chat);
    }

    // TODO:
    private void addChatMember(Chat chat, UUID userId) {
        //chatMemberRepository.findById(chat.getId()).orElseThrow(() -> new RuntimeException("Chat not found"));
        //userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        User userReferenceById = userRepository.getReferenceById(userId);//без запроса к бд, создаю прокси объект
        ChatMember chatMember = new ChatMember();
        chatMember.setChat(chat);
        chatMember.setUser(userReferenceById);
        chatMember.setJoined_at(Instant.now());
        chatMemberRepository.save(chatMember);
    }
}
