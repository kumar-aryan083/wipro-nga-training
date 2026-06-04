package com.doconnect.chatservice.controller;

import com.doconnect.chatservice.dto.ChatMessageRequest;
import com.doconnect.chatservice.entity.ChatMessage;
import com.doconnect.chatservice.service.ChatService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chats")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public ChatMessage sendMessage(@Valid @RequestBody ChatMessageRequest request) {
        return chatService.sendMessage(request);
    }

    @GetMapping
    public List<ChatMessage> getAllMessages() {
        return chatService.getAllMessages();
    }

    @GetMapping("/{id}")
    public ChatMessage getMessageById(@PathVariable Long id) {
        return chatService.getMessageById(id);
    }

    @GetMapping("/conversation")
    public List<ChatMessage> getConversation(@RequestParam Long userOneId,
                                             @RequestParam Long userTwoId) {
        return chatService.getConversation(userOneId, userTwoId);
    }

    @GetMapping("/user/{userId}")
    public List<ChatMessage> getUserMessages(@PathVariable Long userId) {
        return chatService.getUserMessages(userId);
    }

    @GetMapping("/inbox/{userId}")
    public List<ChatMessage> getInbox(@PathVariable Long userId) {
        return chatService.getInbox(userId);
    }

    @GetMapping("/sent/{userId}")
    public List<ChatMessage> getSentMessages(@PathVariable Long userId) {
        return chatService.getSentMessages(userId);
    }

    @PutMapping("/{id}")
    public ChatMessage updateMessage(@PathVariable Long id,
                                     @Valid @RequestBody ChatMessageRequest request) {
        return chatService.updateMessage(id, request);
    }

    @DeleteMapping("/{id}")
    public ChatMessage deactivateMessage(@PathVariable Long id) {
        return chatService.deactivateMessage(id);
    }
}
