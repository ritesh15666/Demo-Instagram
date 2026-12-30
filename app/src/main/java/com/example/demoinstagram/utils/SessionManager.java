package com.example.demoinstagram.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {
    private static final String PREF_NAME = "SafeHerSocialSession";
    private static final String KEY_USER_ID = "user_id";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_FULL_NAME = "full_name";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_LOGGED_IN = "is_logged_in";
    private static final String KEY_BIO = "bio";
    private static final String KEY_AVATAR_URL = "avatar_url";

    private SharedPreferences prefs;
    private SharedPreferences.Editor editor;

    public SessionManager(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = prefs.edit();
    }

    public void createLoginSession(String userId, String username, String fullName, String email) {
        editor.putBoolean(KEY_LOGGED_IN, true);
        editor.putString(KEY_USER_ID, userId);
        editor.putString(KEY_USERNAME, username);
        editor.putString(KEY_FULL_NAME, fullName);
        editor.putString(KEY_EMAIL, email);
        editor.apply();
    }

    public void updateProfile(String username, String fullName, String bio, String avatarUrl) {
        editor.putString(KEY_USERNAME, username);
        editor.putString(KEY_FULL_NAME, fullName);
        if (bio != null) editor.putString(KEY_BIO, bio);
        if (avatarUrl != null) editor.putString(KEY_AVATAR_URL, avatarUrl);
        editor.apply();
    }

    public boolean isLoggedIn() {
        return prefs.getBoolean(KEY_LOGGED_IN, false);
    }

    public String getUserId() {
        return prefs.getString(KEY_USER_ID, "user_a");
    }

    public String getUsername() {
        return prefs.getString(KEY_USERNAME, "student01");
    }

    public String getFullName() {
        return prefs.getString(KEY_FULL_NAME, "Student A (Owner)");
    }

    public String getEmail() {
        return prefs.getString(KEY_EMAIL, "student01@safeher.ai");
    }

    public String getBio() {
        return prefs.getString(KEY_BIO, "SafeHer AI Protected Creator & Researcher. Share Freely. Stay Protected.");
    }

    public String getAvatarUrl() {
        return prefs.getString(KEY_AVATAR_URL, "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=500");
    }

    public void logout() {
        editor.clear();
        editor.apply();
    }
}
