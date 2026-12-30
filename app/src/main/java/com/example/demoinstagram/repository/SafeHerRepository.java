package com.example.demoinstagram.repository;

import com.example.demoinstagram.model.Comment;
import com.example.demoinstagram.model.NotificationItem;
import com.example.demoinstagram.model.Post;
import com.example.demoinstagram.model.ProtectedImage;
import com.example.demoinstagram.model.User;

import java.util.ArrayList;
import java.util.List;

public class SafeHerRepository {
    private static SafeHerRepository instance;

    private List<User> users = new ArrayList<>();
    private List<Post> posts = new ArrayList<>();
    private List<Comment> comments = new ArrayList<>();
    private List<NotificationItem> notifications = new ArrayList<>();
    private List<ProtectedImage> protectedImages = new ArrayList<>();

    private SafeHerRepository() {
        users.add(new User("user_a", "student01", "Student A (Owner)", "student01@safeher.ai", "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=500", "SafeHer AI Creator & Researcher. Share Freely. Stay Protected."));
        users.add(new User("user_b", "student02", "Student B (Visitor)", "student02@safeher.ai", "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=500", "Exploring SafeHer AI protected social feed."));

        protectedImages.add(new ProtectedImage("SH-001-2026", "user_a", "e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855", "p_hash_9f8a2c1", "VERIFIED_WATERMARK", "PROTECTED", "2026-12-29 10:00"));

        posts.add(new Post(
                "post_1",
                "user_a",
                "student01",
                "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=500",
                "https://images.unsplash.com/photo-1579546929518-9e396f3cc809?w=800",
                "My digital artwork protected by SafeHer AI! #SafeHerAI #SecureArt",
                "SH-001-2026",
                true,
                true,
                true,
                14,
                3,
                "2 hours ago",
                "e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855"
        ));

        posts.add(new Post(
                "post_2",
                "user_b",
                "student02",
                "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=500",
                "https://images.unsplash.com/photo-1618005182384-a83a8bd57fbe?w=800",
                "Experimenting with abstract gradients. Public and downloadable.",
                "",
                false,
                true,
                true,
                8,
                1,
                "5 hours ago",
                ""
        ));

        comments.add(new Comment("c_1", "post_1", "user_b", "student02", "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=500", "Incredible protection and artwork!", "1 hour ago"));
        comments.add(new Comment("c_2", "post_1", "user_a", "student01", "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=500", "Thank you @student02!", "30 mins ago"));

        notifications.add(new NotificationItem("n_1", "user_a", "user_b", "student02", "SH-001-2026", "post_1", "DOWNLOAD", "@student02 downloaded your protected image.", false, "10 mins ago"));
    }

    public static synchronized SafeHerRepository getInstance() {
        if (instance == null) {
            instance = new SafeHerRepository();
        }
        return instance;
    }

    public List<User> getUsers() { return users; }
    public List<Post> getPosts() { return posts; }
    public List<Comment> getComments() { return comments; }
    public List<NotificationItem> getNotifications() { return notifications; }
    public List<ProtectedImage> getProtectedImages() { return protectedImages; }

    public User authenticate(String email, String password) {
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                return u;
            }
        }
        User newUser = new User("user_" + System.currentTimeMillis(), email.split("@")[0], email.split("@")[0], email, "https://images.unsplash.com/photo-1535713875002-d1d0cf377fde?w=500", "SafeHer Social Member");
        users.add(newUser);
        return newUser;
    }

    public User register(String fullName, String username, String email, String password) {
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(email) || u.getUsername().equalsIgnoreCase(username)) {
                return null;
            }
        }
        User newUser = new User("user_" + System.currentTimeMillis(), username, fullName, email, "https://images.unsplash.com/photo-1535713875002-d1d0cf377fde?w=500", "New SafeHer Social Member");
        users.add(newUser);
        return newUser;
    }

    public void addPost(Post post) {
        posts.add(0, post);
        if (post.isProtected() && post.getImageId() != null && !post.getImageId().isEmpty()) {
            protectedImages.add(new ProtectedImage(
                    post.getImageId(),
                    post.getUserId(),
                    post.getSha256Hash(),
                    "p_hash_" + System.currentTimeMillis(),
                    "VERIFIED_WATERMARK",
                    "PROTECTED",
                    "Just now"
            ));
        }
    }

    public void addComment(Comment comment) {
        comments.add(comment);
        for (Post p : posts) {
            if (p.getId().equals(comment.getPostId())) {
                p.setCommentCount(p.getCommentCount() + 1);
                break;
            }
        }
    }

    public void recordDownload(Post post, String downloaderUserId, String downloaderUsername) {
        if (!post.getUserId().equals(downloaderUserId)) {
            NotificationItem notif = new NotificationItem(
                    "n_" + System.currentTimeMillis(),
                    post.getUserId(),
                    downloaderUserId,
                    downloaderUsername,
                    post.getImageId(),
                    post.getId(),
                    "DOWNLOAD",
                    "@" + downloaderUsername + " downloaded your protected image.",
                    false,
                    "Just now"
            );
            notifications.add(0, notif);
        }
    }

    public List<NotificationItem> getNotificationsForUser(String userId) {
        List<NotificationItem> userNotifs = new ArrayList<>();
        for (NotificationItem n : notifications) {
            if (n.getRecipientId().equals(userId)) {
                userNotifs.add(n);
            }
        }
        return userNotifs;
    }

    public List<Post> getPostsForUser(String userId) {
        List<Post> userPosts = new ArrayList<>();
        for (Post p : posts) {
            if (p.getUserId().equals(userId)) {
                userPosts.add(p);
            }
        }
        return userPosts;
    }
}
