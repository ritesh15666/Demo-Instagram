package com.example.demoinstagram.model;

public class ProtectedImage {
    private String imageId;
    private String ownerId;
    private String sha256Hash;
    private String perceptualHash;
    private String watermarkStatus;
    private String protectionStatus;
    private String createdAt;

    public ProtectedImage(String imageId, String ownerId, String sha256Hash, String perceptualHash,
                          String watermarkStatus, String protectionStatus, String createdAt) {
        this.imageId = imageId;
        this.ownerId = ownerId;
        this.sha256Hash = sha256Hash;
        this.perceptualHash = perceptualHash;
        this.watermarkStatus = watermarkStatus;
        this.protectionStatus = protectionStatus;
        this.createdAt = createdAt;
    }

    public String getImageId() { return imageId; }
    public String getOwnerId() { return ownerId; }
    public String getSha256Hash() { return sha256Hash; }
    public String getPerceptualHash() { return perceptualHash; }
    public String getWatermarkStatus() { return watermarkStatus; }
    public String getProtectionStatus() { return protectionStatus; }
    public String getCreatedAt() { return createdAt; }
}
