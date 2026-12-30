package com.example.demoinstagram.model;

public class StoryModel {
    private String id;
    private String userId;
    private String username;
    private String userProfileImage;
    private String imageUrl;
    private String caption;
    private String expiresAt;
    private String createdAt;

    public StoryModel(String id, String userId, String username, String userProfileImage, String imageUrl, String caption, String expiresAt, String createdAt) {
        this.id = id;
        this.userId = userId;
        this.username = username;
        this.userProfileImage = userProfileImage;
        this.imageUrl = imageUrl;
        this.caption = caption;
        this.expiresAt = expiresAt;
        this.createdAt = createdAt;
    }

    public String getId() { return id; }
    public String getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getUserProfileImage() { return userProfileImage; }
    public String getImageUrl() { return imageUrl; }
    public String getCaption() { return caption; }
    public String getExpiresAt() { return expiresAt; }
    public String getCreatedAt() { return createdAt; }
}
