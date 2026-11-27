package com.feedbackhub.feedbackhub_api.repository;

import com.feedbackhub.feedbackhub_api.model.Post;
import java.util.List;
import java.util.Optional;

public interface PostRepository {
    List<Post> findAll();
    Optional<Post> findById(int id);
}