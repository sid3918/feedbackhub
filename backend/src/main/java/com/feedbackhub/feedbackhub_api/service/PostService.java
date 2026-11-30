package com.feedbackhub.feedbackhub_api.service;

import com.feedbackhub.feedbackhub_api.dto.CreatePostRequest;
import com.feedbackhub.feedbackhub_api.dto.PostResponse;
import com.feedbackhub.feedbackhub_api.dto.UpdatePostRequest;
import com.feedbackhub.feedbackhub_api.dto.UpdateStatusRequest;
import com.feedbackhub.feedbackhub_api.entity.Post;
import com.feedbackhub.feedbackhub_api.exception.PostNotFoundException;
import com.feedbackhub.feedbackhub_api.repository.PostRepository;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PostService {

    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    @Transactional(readOnly = true)
    public List<PostResponse> getAllPosts() {
        Sort sort = Sort.by(Sort.Order.desc("voteCount"), Sort.Order.desc("createdAt"));
        return postRepository.findAll(sort).stream()
                .map(PostResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public PostResponse getPostById(Long id) {
        return PostResponse.from(findPost(id));
    }

    @Transactional
    public PostResponse createPost(CreatePostRequest request) {
        Post post = new Post(
                request.boardId(),
                request.authorId(),
                request.title().trim(),
                request.description());
        return PostResponse.from(postRepository.save(post));
    }

    @Transactional
    public PostResponse updatePost(Long id, UpdatePostRequest request) {
        Post post = findPost(id);
        post.updateDetails(request.title().trim(), request.description());
        return PostResponse.from(postRepository.saveAndFlush(post));
    }

    @Transactional
    public PostResponse updateStatus(Long id, UpdateStatusRequest request) {
        Post post = findPost(id);
        post.changeStatus(request.status());
        return PostResponse.from(postRepository.saveAndFlush(post));
    }

    @Transactional
    public void deletePost(Long id) {
        if (!postRepository.existsById(id)) {
            throw new PostNotFoundException(id);
        }
        postRepository.deleteById(id);
    }

    private Post findPost(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new PostNotFoundException(id));
    }
}