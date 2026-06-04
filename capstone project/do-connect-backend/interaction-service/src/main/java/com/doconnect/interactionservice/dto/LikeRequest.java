package com.doconnect.interactionservice.dto;

import jakarta.validation.constraints.NotNull;

public class LikeRequest {

    @NotNull
    private Long answerId;

    @NotNull
    private Long userId;

    public Long getAnswerId() {
        return answerId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setAnswerId(Long answerId) {
        this.answerId = answerId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}