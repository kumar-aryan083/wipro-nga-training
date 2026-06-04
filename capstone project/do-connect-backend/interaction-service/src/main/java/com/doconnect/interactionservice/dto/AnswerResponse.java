package com.doconnect.interactionservice.dto;

public class AnswerResponse {

    private Long id;
    private boolean approved;
    private boolean active;

    public Long getId() {
        return id;
    }

    public boolean isApproved() {
        return approved;
    }

    public boolean isActive() {
        return active;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setApproved(boolean approved) {
        this.approved = approved;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}