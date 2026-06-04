package com.doconnect.chatservice.service;

import com.doconnect.chatservice.dto.ChatMessageRequest;
import com.doconnect.chatservice.entity.ChatMessage;
import com.doconnect.chatservice.exception.ResourceNotFoundException;
import com.doconnect.chatservice.repository.ChatMessageRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class ChatService {

    private final ChatMessageRepository chatMessageRepository;

    public ChatService(ChatMessageRepository chatMessageRepository) {
        this.chatMessageRepository = chatMessageRepository;
    }

    public ChatMessage sendMessage(ChatMessageRequest request) {
        if (request.getSenderId().equals(request.getReceiverId())) {
            throw new RuntimeException("Sender and receiver cannot be same");
        }

        ChatMessage message = new ChatMessage();
        message.setSenderId(request.getSenderId());
        message.setReceiverId(request.getReceiverId());
        message.setMessage(request.getMessage());
        message.setActive(true);

        return chatMessageRepository.save(message);
    }

    public List<ChatMessage> getAllMessages() {
        return chatMessageRepository.findAll();
    }

    public ChatMessage getMessageById(Long id) {
        return findMessageEntityById(id);
    }

    public List<ChatMessage> getConversation(Long userOneId, Long userTwoId) {
        List<ChatMessage> sent = chatMessageRepository.findBySenderIdAndReceiverIdAndActiveTrue(userOneId, userTwoId);
        List<ChatMessage> received = chatMessageRepository.findBySenderIdAndReceiverIdAndActiveTrue(userTwoId, userOneId);

        sent.addAll(received);

        return sent.stream()
                .sorted(Comparator.comparing(ChatMessage::getCreatedAt))
                .toList();
    }

    public List<ChatMessage> getUserMessages(Long userId) {
        return chatMessageRepository.findBySenderIdOrReceiverId(userId, userId)
                .stream()
                .sorted(Comparator.comparing(ChatMessage::getCreatedAt))
                .toList();
    }

    public List<ChatMessage> getInbox(Long userId) {
        return chatMessageRepository.findByReceiverIdAndActiveTrue(userId)
                .stream()
                .sorted(Comparator.comparing(ChatMessage::getCreatedAt))
                .toList();
    }

    public List<ChatMessage> getSentMessages(Long userId) {
        return chatMessageRepository.findBySenderIdAndActiveTrue(userId)
                .stream()
                .sorted(Comparator.comparing(ChatMessage::getCreatedAt))
                .toList();
    }

    public ChatMessage updateMessage(Long id, ChatMessageRequest request) {
        ChatMessage message = findMessageEntityById(id);

        message.setSenderId(request.getSenderId());
        message.setReceiverId(request.getReceiverId());
        message.setMessage(request.getMessage());

        return chatMessageRepository.save(message);
    }

    public ChatMessage deactivateMessage(Long id) {
        ChatMessage message = findMessageEntityById(id);
        message.setActive(false);

        return chatMessageRepository.save(message);
    }

    private ChatMessage findMessageEntityById(Long id) {
        return chatMessageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Message not found with id: " + id));
    }
}