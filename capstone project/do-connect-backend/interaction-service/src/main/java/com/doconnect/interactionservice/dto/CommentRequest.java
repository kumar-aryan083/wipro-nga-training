package com.doconnect.interactionservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CommentRequest {

    @NotNull
    private Long answerId;

    @NotNull
    private Long userId;

    @NotBlank
    private String comment;

    public Long getAnswerId() {
        return answerId;
    }

    public Long getUserId() {
        return userId;
    }

    public String getComment() {
        return comment;
    }

    public void setAnswerId(Long answerId) {
        this.answerId = answerId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}