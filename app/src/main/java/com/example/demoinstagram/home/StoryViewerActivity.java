package com.example.demoinstagram.home;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.demoinstagram.R;

public class StoryViewerActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_story_viewer);

        String username = getIntent().getStringExtra("username");
        String imageUrl = getIntent().getStringExtra("image_url");

        TextView tvUsername = findViewById(R.id.tvStoryViewerUsername);
        ImageView ivContent = findViewById(R.id.ivStoryContent);

        if (username != null) tvUsername.setText(username);
        if (imageUrl != null) {
            Glide.with(this).load(imageUrl).into(ivContent);
        } else {
            Glide.with(this).load("https://images.unsplash.com/photo-1579546929518-9e396f3cc809?w=800").into(ivContent);
        }

        ivContent.setOnClickListener(v -> finish());
    }
}
