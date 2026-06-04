package com.doconnect.interactionservice.service;

import com.doconnect.interactionservice.client.AnswerClient;
import com.doconnect.interactionservice.dto.AnswerResponse;
import com.doconnect.interactionservice.dto.CommentRequest;
import com.doconnect.interactionservice.dto.LikeRequest;
import com.doconnect.interactionservice.entity.AnswerComment;
import com.doconnect.interactionservice.entity.AnswerLike;
import com.doconnect.interactionservice.exception.ResourceNotFoundException;
import com.doconnect.interactionservice.repository.AnswerCommentRepository;
import com.doconnect.interactionservice.repository.AnswerLikeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InteractionService {

    private final AnswerLikeRepository answerLikeRepository;
    private final AnswerCommentRepository answerCommentRepository;
    private final AnswerClient answerClient;

    public InteractionService(AnswerLikeRepository answerLikeRepository,
                              AnswerCommentRepository answerCommentRepository,
                              AnswerClient answerClient) {
        this.answerLikeRepository = answerLikeRepository;
        this.answerCommentRepository = answerCommentRepository;
        this.answerClient = answerClient;
    }

    public AnswerLike likeAnswer(LikeRequest request) {
        validateAnswer(request.getAnswerId());

        if (answerLikeRepository.existsByAnswerIdAndUserId(request.getAnswerId(), request.getUserId())) {
            throw new RuntimeException("User already liked this answer");
        }

        AnswerLike like = new AnswerLike(request.getAnswerId(), request.getUserId());
        return answerLikeRepository.save(like);
    }

    public String unlikeAnswer(Long answerId, Long userId) {
        AnswerLike like = answerLikeRepository.findByAnswerIdAndUserId(answerId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Like not found"));

        answerLikeRepository.delete(like);
        return "Answer unliked successfully";
    }

    public long countLikes(Long answerId) {
        return answerLikeRepository.countByAnswerId(answerId);
    }

    public List<AnswerLike> getLikesByAnswer(Long answerId) {
        return answerLikeRepository.findByAnswerId(answerId);
    }

    public AnswerComment addComment(CommentRequest request) {
        validateAnswer(request.getAnswerId());

        AnswerComment comment = new AnswerComment();
        comment.setAnswerId(request.getAnswerId());
        comment.setUserId(request.getUserId());
        comment.setComment(request.getComment());
        comment.setActive(true);

        return answerCommentRepository.save(comment);
    }

    public List<AnswerComment> getActiveCommentsByAnswer(Long answerId) {
        return answerCommentRepository.findByAnswerIdAndActiveTrue(answerId);
    }

    public List<AnswerComment> getAllCommentsByAnswer(Long answerId) {
        return answerCommentRepository.findByAnswerId(answerId);
    }

    public List<AnswerComment> getCommentsByUser(Long userId) {
        return answerCommentRepository.findByUserId(userId);
    }

    public AnswerComment updateComment(Long id, CommentRequest request) {
        AnswerComment comment = findCommentEntityById(id);

        comment.setAnswerId(request.getAnswerId());
        comment.setUserId(request.getUserId());
        comment.setComment(request.getComment());

        return answerCommentRepository.save(comment);
    }

    public AnswerComment deactivateComment(Long id) {
        AnswerComment comment = findCommentEntityById(id);
        comment.setActive(false);

        return answerCommentRepository.save(comment);
    }

    public AnswerComment activateComment(Long id) {
        AnswerComment comment = findCommentEntityById(id);
        comment.setActive(true);

        return answerCommentRepository.save(comment);
    }

    private void validateAnswer(Long answerId) {
        AnswerResponse answer = answerClient.getAnswerById(answerId);

        if (answer == null || answer.getId() == null) {
            throw new RuntimeException("Answer does not exist");
        }

        if (!answer.isApproved()) {
            throw new RuntimeException("Cannot interact with unapproved answer");
        }

        if (!answer.isActive()) {
            throw new RuntimeException("Cannot interact with inactive answer");
        }
    }

    private AnswerComment findCommentEntityById(Long id) {
        return answerCommentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Comment not found with id: " + id));
    }
}
