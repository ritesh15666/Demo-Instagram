package com.example.demoinstagram.post;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.demoinstagram.R;
import com.example.demoinstagram.model.Post;
import com.example.demoinstagram.repository.SafeHerRepository;
import com.example.demoinstagram.utils.SessionManager;

public class PostDetailsActivity extends AppCompatActivity {

    private ImageView ivDetailImage;
    private TextView tvDetailUsername, tvDetailCaption, tvDetailImageId, tvDetailHash, tvDetailDownloadPermission;
    private Button btnDetailDownload;
    private LinearLayout layoutProtectionCard;

    private SafeHerRepository repository;
    private SessionManager sessionManager;
    private Post currentPost;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_post_details);

        repository = SafeHerRepository.getInstance();
        sessionManager = new SessionManager(this);

        String postId = getIntent().getStringExtra("post_id");
        for (Post p : repository.getPosts()) {
            if (p.getId().equals(postId)) {
                currentPost = p;
                break;
            }
        }

        ivDetailImage = findViewById(R.id.ivDetailImage);
        tvDetailUsername = findViewById(R.id.tvDetailUsername);
        tvDetailCaption = findViewById(R.id.tvDetailCaption);
        tvDetailImageId = findViewById(R.id.tvDetailImageId);
        tvDetailHash = findViewById(R.id.tvDetailHash);
        tvDetailDownloadPermission = findViewById(R.id.tvDetailDownloadPermission);
        btnDetailDownload = findViewById(R.id.btnDetailDownload);
        layoutProtectionCard = findViewById(R.id.layoutProtectionCard);

        if (currentPost != null) {
            tvDetailUsername.setText("@" + currentPost.getUsername());
            tvDetailCaption.setText(currentPost.getCaption());
            Glide.with(this).load(currentPost.getImageUrl()).into(ivDetailImage);

            if (currentPost.isProtected()) {
                layoutProtectionCard.setVisibility(View.VISIBLE);
                tvDetailImageId.setText("Image ID: " + currentPost.getImageId());
                tvDetailHash.setText("SHA-256: " + currentPost.getSha256Hash());
                tvDetailDownloadPermission.setText("Downloads Allowed: " + (currentPost.isAllowDownload() ? "Yes" : "No"));
            } else {
                layoutProtectionCard.setVisibility(View.GONE);
            }

            btnDetailDownload.setOnClickListener(v -> {
                if (!currentPost.isAllowDownload()) {
                    Toast.makeText(this, "Downloading is disabled by the image owner.", Toast.LENGTH_SHORT).show();
                    return;
                }
                repository.recordDownload(currentPost, sessionManager.getUserId(), sessionManager.getUsername());
                Toast.makeText(this, "Image downloaded successfully! Notification sent to owner.", Toast.LENGTH_LONG).show();
            });
        }
    }
}
