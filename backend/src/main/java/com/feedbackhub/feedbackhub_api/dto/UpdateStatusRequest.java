package com.feedbackhub.feedbackhub_api.dto;

import com.feedbackhub.feedbackhub_api.entity.PostStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateStatusRequest(
        @NotNull(message = "status is required")
        PostStatus status
) {
}