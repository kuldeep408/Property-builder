package com.example.PropertyBuilder.dto;

public class AddBookmarkRequest {
    private Long userId;

    public AddBookmarkRequest() {}

    public AddBookmarkRequest(Long userId) {
        this.userId = userId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
