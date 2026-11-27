package com.feedbackhub.feedbackhub_api.model;

public class Post {
    private int id;
    private String title;
    private String description;
    private int votes;

    public Post(int id, String title, String description, int votes) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.votes = votes;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public int getVotes() { return votes; }
}