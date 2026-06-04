package com.doconnect.interactionservice.controller;

import com.doconnect.interactionservice.dto.CommentRequest;
import com.doconnect.interactionservice.dto.LikeRequest;
import com.doconnect.interactionservice.entity.AnswerComment;
import com.doconnect.interactionservice.entity.AnswerLike;
import com.doconnect.interactionservice.service.InteractionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interactions")
public class InteractionController {

    private final InteractionService interactionService;

    public InteractionController(InteractionService interactionService) {
        this.interactionService = interactionService;
    }

    @PostMapping("/likes")
    public AnswerLike likeAnswer(@Valid @RequestBody LikeRequest request) {
        return interactionService.likeAnswer(request);
    }

    @DeleteMapping("/likes")
    public String unlikeAnswer(@RequestParam Long answerId, @RequestParam Long userId) {
        return interactionService.unlikeAnswer(answerId, userId);
    }

    @GetMapping("/likes/count/{answerId}")
    public long countLikes(@PathVariable Long answerId) {
        return interactionService.countLikes(answerId);
    }

    @GetMapping("/likes/answer/{answerId}")
    public List<AnswerLike> getLikesByAnswer(@PathVariable Long answerId) {
        return interactionService.getLikesByAnswer(answerId);
    }

    @PostMapping("/comments")
    public AnswerComment addComment(@Valid @RequestBody CommentRequest request) {
        return interactionService.addComment(request);
    }

    @GetMapping("/comments/answer/{answerId}")
    public List<AnswerComment> getActiveCommentsByAnswer(@PathVariable Long answerId) {
        return interactionService.getActiveCommentsByAnswer(answerId);
    }

    @GetMapping("/comments/answer/{answerId}/all")
    public List<AnswerComment> getAllCommentsByAnswer(@PathVariable Long answerId) {
        return interactionService.getAllCommentsByAnswer(answerId);
    }

    @GetMapping("/comments/user/{userId}")
    public List<AnswerComment> getCommentsByUser(@PathVariable Long userId) {
        return interactionService.getCommentsByUser(userId);
    }

    @PutMapping("/comments/{id}")
    public AnswerComment updateComment(@PathVariable Long id, @Valid @RequestBody CommentRequest request) {
        return interactionService.updateComment(id, request);
    }

    @PutMapping("/comments/{id}/activate")
    public AnswerComment activateComment(@PathVariable Long id) {
        return interactionService.activateComment(id);
    }

    @DeleteMapping("/comments/{id}")
    public AnswerComment deactivateComment(@PathVariable Long id) {
        return interactionService.deactivateComment(id);
    }
}
