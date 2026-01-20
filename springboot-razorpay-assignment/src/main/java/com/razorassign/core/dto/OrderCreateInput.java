package com.razorassign.core.dto;

import jakarta.validation.constraints.NotBlank;

public class OrderCreateInput {

    @NotBlank
    private String userId;

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
