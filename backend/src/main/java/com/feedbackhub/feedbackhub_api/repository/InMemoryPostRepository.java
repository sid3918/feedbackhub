package com.feedbackhub.feedbackhub_api.repository;

import com.feedbackhub.feedbackhub_api.model.Post;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class InMemoryPostRepository implements PostRepository {

    private final List<Post> store = List.of(
            new Post(1, "Add dark mode", "Please add a dark theme", 25),
            new Post(2, "Fix payment failure", "Payment fails sometimes", 40)
    );

    @Override
    public List<Post> findAll() {
        return store;
    }

    @Override
    public Optional<Post> findById(int id) {
        return store.stream().filter(p -> p.getId() == id).findFirst();
    }
}