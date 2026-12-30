package com.example.demoinstagram.model;

public class Comment {
    private String id;
    private String postId;
    private String userId;
    private String username;
    private String userProfileImage;
    private String commentText;
    private String createdAt;

    public Comment(String id, String postId, String userId, String username, String userProfileImage, String commentText, String createdAt) {
        this.id = id;
        this.postId = postId;
        this.userId = userId;
        this.username = username;
        this.userProfileImage = userProfileImage;
        this.commentText = commentText;
        this.createdAt = createdAt;
    }

    public String getId() { return id; }
    public String getPostId() { return postId; }
    public String getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getUserProfileImage() { return userProfileImage; }
    public String getCommentText() { return commentText; }
    public String getCreatedAt() { return createdAt; }
}
