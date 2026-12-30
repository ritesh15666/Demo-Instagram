package com.example.demoinstagram.model;

public class NotificationItem {
    private String id;
    private String recipientId;
    private String senderId;
    private String senderUsername;
    private String imageId;
    private String postId;
    private String notificationType;
    private String message;
    private boolean isRead;
    private String createdAt;

    public NotificationItem(String id, String recipientId, String senderId, String senderUsername,
                            String imageId, String postId, String notificationType, String message, boolean isRead, String createdAt) {
        this.id = id;
        this.recipientId = recipientId;
        this.senderId = senderId;
        this.senderUsername = senderUsername;
        this.imageId = imageId;
        this.postId = postId;
        this.notificationType = notificationType;
        this.message = message;
        this.isRead = isRead;
        this.createdAt = createdAt;
    }

    public String getId() { return id; }
    public String getRecipientId() { return recipientId; }
    public String getSenderId() { return senderId; }
    public String getSenderUsername() { return senderUsername; }
    public String getImageId() { return imageId; }
    public String getPostId() { return postId; }
    public String getNotificationType() { return notificationType; }
    public String getMessage() { return message; }
    public boolean isRead() { return isRead; }
    public void setRead(boolean read) { isRead = read; }
    public String getCreatedAt() { return createdAt; }
}
