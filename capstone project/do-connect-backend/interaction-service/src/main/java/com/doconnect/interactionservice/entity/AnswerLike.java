package com.doconnect.interactionservice.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "answer_likes",
        uniqueConstraints = @UniqueConstraint(columnNames = {"answerId", "userId"})
)
public class AnswerLike {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long answerId;
    private Long userId;
    private LocalDateTime createdAt = LocalDateTime.now();

    public AnswerLike() {
    }

    public AnswerLike(Long answerId, Long userId) {
        this.answerId = answerId;
        this.userId = userId;
    }

    public Long getId() {
        return id;
    }

    public Long getAnswerId() {
        return answerId;
    }

    public Long getUserId() {
        return userId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setAnswerId(Long answerId) {
        this.answerId = answerId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}