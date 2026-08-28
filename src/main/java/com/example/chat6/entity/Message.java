package com.example.chat6.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "message", uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "chat_id"}))
@Getter
@Setter

public class Message {

    @Id
    @Column(name = "message_id")
    @GeneratedValue
    private UUID Id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "chat_id", nullable = false)
    private Chat chat;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "content")
    private String content;

    @Column(name = "created_at")
    private Instant createdAt;
}
