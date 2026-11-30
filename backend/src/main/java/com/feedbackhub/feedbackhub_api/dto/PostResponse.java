package com.feedbackhub.feedbackhub_api.dto;

import com.feedbackhub.feedbackhub_api.entity.Post;
import com.feedbackhub.feedbackhub_api.entity.PostStatus;
import java.time.LocalDateTime;

public record PostResponse(
        Long id,
        Long boardId,
        Long authorId,
        String title,
        String description,
        PostStatus status,
        int voteCount,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static PostResponse from(Post post) {
        return new PostResponse(
                post.getId(),
                post.getBoardId(),
                post.getAuthorId(),
                post.getTitle(),
                post.getDescription(),
                post.getStatus(),
                post.getVoteCount(),
                post.getCreatedAt(),
                post.getUpdatedAt()
        );
    }
}