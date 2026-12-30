package com.example.demoinstagram.model;

public class Post {
    private String id;
    private String userId;
    private String username;
    private String userProfileImage;
    private String imageUrl;
    private String caption;
    private String imageId;
    private boolean isProtected;
    private boolean isPublic;
    private boolean allowDownload;
    private int likeCount;
    private boolean isLikedByMe;
    private int commentCount;
    private String createdAt;
    private String sha256Hash;

    public Post(String id, String userId, String username, String userProfileImage, String imageUrl,
                String caption, String imageId, boolean isProtected, boolean isPublic, boolean allowDownload,
                int likeCount, int commentCount, String createdAt, String sha256Hash) {
        this.id = id;
        this.userId = userId;
        this.username = username;
        this.userProfileImage = userProfileImage;
        this.imageUrl = imageUrl;
        this.caption = caption;
        this.imageId = imageId;
        this.isProtected = isProtected;
        this.isPublic = isPublic;
        this.allowDownload = allowDownload;
        this.likeCount = likeCount;
        this.commentCount = commentCount;
        this.createdAt = createdAt;
        this.sha256Hash = sha256Hash;
        this.isLikedByMe = false;
    }

    public String getId() { return id; }
    public String getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getUserProfileImage() { return userProfileImage; }
    public String getImageUrl() { return imageUrl; }
    public String getCaption() { return caption; }
    public String getImageId() { return imageId; }
    public boolean isProtected() { return isProtected; }
    public boolean isPublic() { return isPublic; }
    public boolean isAllowDownload() { return allowDownload; }
    public int getLikeCount() { return likeCount; }
    public void setLikeCount(int likeCount) { this.likeCount = likeCount; }
    public boolean isLikedByMe() { return isLikedByMe; }
    public void setLikedByMe(boolean likedByMe) { isLikedByMe = likedByMe; }
    public int getCommentCount() { return commentCount; }
    public void setCommentCount(int commentCount) { this.commentCount = commentCount; }
    public String getCreatedAt() { return createdAt; }
    public String getSha256Hash() { return sha256Hash; }
}
