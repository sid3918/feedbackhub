package com.feedbackhub.feedbackhub_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreatePostRequest(
        @NotNull(message = "boardId is required")
        Long boardId,

        @NotNull(message = "authorId is required")
        Long authorId,

        @NotBlank(message = "title must not be blank")
        @Size(max = 200, message = "title must be at most 200 characters")
        String title,

        @Size(max = 5000, message = "description must be at most 5000 characters")
        String description
) {
}