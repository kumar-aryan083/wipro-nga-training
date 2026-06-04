package com.doconnect.chatservice.repository;

import com.doconnect.chatservice.entity.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {

    List<ChatMessage> findBySenderIdAndReceiverIdAndActiveTrue(Long senderId, Long receiverId);

    List<ChatMessage> findByReceiverIdAndSenderIdAndActiveTrue(Long receiverId, Long senderId);

    List<ChatMessage> findBySenderIdOrReceiverId(Long senderId, Long receiverId);

    List<ChatMessage> findByReceiverIdAndActiveTrue(Long receiverId);

    List<ChatMessage> findBySenderIdAndActiveTrue(Long senderId);
}