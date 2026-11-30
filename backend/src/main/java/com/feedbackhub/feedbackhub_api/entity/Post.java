package com.feedbackhub.feedbackhub_api.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name = "posts")
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "post_id")
    private Long id;

    @Column(name = "board_id", nullable = false)
    private Long boardId;

    @Column(name = "author_id", nullable = false)
    private Long authorId;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PostStatus status;

    @Column(name = "vote_count", nullable = false)
    private int voteCount;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // JPA requires a no-argument constructor
    protected Post() {
    }

    public Post(Long boardId, Long authorId, String title, String description) {
        this.boardId = boardId;
        this.authorId = authorId;
        this.title = title;
        this.description = description;
        this.status = PostStatus.OPEN;
        this.voteCount = 0;
    }

    public void updateDetails(String title, String description) {
        this.title = title;
        this.description = description;
    }

    public void changeStatus(PostStatus status) {
        this.status = status;
    }

    public Long getId() { return id; }
    public Long getBoardId() { return boardId; }
    public Long getAuthorId() { return authorId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public PostStatus getStatus() { return status; }
    public int getVoteCount() { return voteCount; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}