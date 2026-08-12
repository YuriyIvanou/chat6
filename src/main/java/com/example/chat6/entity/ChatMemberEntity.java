package com.example.chat6.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "chat_member")
@Setter
@Getter
public class ChatMemberEntity {
    @Id
    private long id;
    private String name;
    private boolean isGroup;

    @ManyToOne
    @JoinTable(name = "user_id")
    private User user;
}

