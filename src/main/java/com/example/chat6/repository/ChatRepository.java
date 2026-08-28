package com.example.chat6.repository;

import com.example.chat6.entity.Chat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface ChatRepository extends JpaRepository<Chat, UUID> {
    // TODO: DeletedAtIsNull, soft delete

    @Query(value = """
                SELECT c.* FROM chat c
                WHERE c.is_group = false
                AND c.id IN (SELECT chat_id FROM chat_member WHERE user_id = :creatorId)
                AND c.id IN (SELECT chat_id FROM chat_member WHERE user_id = :recipientId)
                LIMIT 1
            """, nativeQuery = true)
    Optional<Chat> findDirect(@Param("creatorId") UUID creatorId, @Param("recipientId") UUID recipientId);
}
