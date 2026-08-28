package com.example.chat6.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "chat_member", uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "chat_id"}))
@Setter
@Getter
public class ChatMember {

    @Id
    @GeneratedValue
    private UUID id;

    //optional = false в аннотации @ManyToOne указывает, что связь является обязательной,
    // и целевой объект (User) всегда должен существовать для данной сущности.
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "chat_id", nullable = false)
    private Chat chat;

    //Instant — это отличный выбор для логирования и системных отметок,
    // так как он хранит точку во времени в UTC (начиная с 1 января 1970 года).
    //(Когда пользователь вступил в чат,
    // чтобы не показывать ему историю сообщений до его вступления)
    @Column(name = "joined_at", nullable = false)
    private Instant joined_at;

    /*@Enumerated
    @Column
    private ChatRole;*/

    // TODO: chatRole(MEMBER , ADMIN), mute
    //  В сущности User: Нельзя, потому что роль пользователя меняется от одного чата к другому.
    //  В сущности Chat: Нельзя, потому что в одном чате находится много пользователей с разными ролями, а не одна общая роль.
    //  Назначение сущности: ChatMember — это связующая таблица (многие-ко-многим) между User и Chat.
    //  В ней хранятся данные конкретного участия: дата вступления, статус мута и как раз роль (например, owner, admin, member).
}

