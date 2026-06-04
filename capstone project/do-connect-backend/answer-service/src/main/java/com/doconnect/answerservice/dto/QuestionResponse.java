package com.doconnect.answerservice.dto;

public class QuestionResponse {

    private Long id;
    private boolean approved;
    private boolean active;
    private boolean resolved;

    public Long getId() {
        return id;
    }

    public boolean isApproved() {
        return approved;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isResolved() {
        return resolved;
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

    public void setResolved(boolean resolved) {
        this.resolved = resolved;
    }
}