package com.example.chat6.repository;

import com.example.chat6.entity.ChatMember;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ChatMemberRepository extends JpaRepository<ChatMember, UUID> {
}
