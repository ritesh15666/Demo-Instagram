package com.example.demoinstagram.model;

public class User {
    private String id;
    private String username;
    private String fullName;
    private String email;
    private String profileImage;
    private String bio;

    public User(String id, String username, String fullName, String email, String profileImage, String bio) {
        this.id = id;
        this.username = username;
        this.fullName = fullName;
        this.email = email;
        this.profileImage = profileImage;
        this.bio = bio;
    }

    public String getId() { return id; }
    public String getUsername() { return username; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getProfileImage() { return profileImage; }
    public String getBio() { return bio; }
}
