package com.example.chat6.config;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

//not used
@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        // Включает встроенный брокер для отправки сообщений клиентам (подписки)
        config.enableSimpleBroker("/topic");

        // Префикс для входящих сообщений, которые идут на @MessageMapping в контроллер
        config.setApplicationDestinationPrefixes("/app");
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // Точка подключения для клиентов (Handshake) Разрешаем CORS со всех доменов для тестов.
        registry.addEndpoint("/chat-websocket").setAllowedOriginPatterns("*");
    }
}
