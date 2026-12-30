package com.example.demoinstagram.profile;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.demoinstagram.R;
import com.example.demoinstagram.utils.SessionManager;

public class EditProfileActivity extends AppCompatActivity {

    private ImageView ivEditAvatar;
    private TextView tvChangePhoto;
    private EditText etEditFullName, etEditUsername, etEditBio, etEditWebsite;
    private Button btnSaveProfile;
    private SessionManager sessionManager;
    private String selectedAvatarUrl = null;

    private final ActivityResultLauncher<Intent> imagePickerLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    Uri imageUri = result.getData().getData();
                    if (imageUri != null) {
                        selectedAvatarUrl = imageUri.toString();
                        Glide.with(this).load(selectedAvatarUrl).circleCrop().into(ivEditAvatar);
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        sessionManager = new SessionManager(this);

        ivEditAvatar = findViewById(R.id.ivEditAvatar);
        tvChangePhoto = findViewById(R.id.tvChangePhoto);
        etEditFullName = findViewById(R.id.etEditFullName);
        etEditUsername = findViewById(R.id.etEditUsername);
        etEditBio = findViewById(R.id.etEditBio);
        etEditWebsite = findViewById(R.id.etEditWebsite);
        btnSaveProfile = findViewById(R.id.btnSaveProfile);

        etEditFullName.setText(sessionManager.getFullName());
        etEditUsername.setText(sessionManager.getUsername());
        etEditBio.setText(sessionManager.getBio());
        etEditWebsite.setText("https://safeher.ai");

        Glide.with(this).load(sessionManager.getAvatarUrl()).circleCrop().into(ivEditAvatar);

        View.OnClickListener changePhotoListener = v -> {
            Intent intent = new Intent(Intent.ACTION_PICK);
            intent.setType("image/*");
            imagePickerLauncher.launch(intent);
        };
        ivEditAvatar.setOnClickListener(changePhotoListener);
        tvChangePhoto.setOnClickListener(changePhotoListener);

        btnSaveProfile.setOnClickListener(v -> {
            String fullName = etEditFullName.getText().toString().trim();
            String username = etEditUsername.getText().toString().trim();
            String bio = etEditBio.getText().toString().trim();

            if (username.length() < 3 || username.length() > 24) {
                Toast.makeText(this, "Username must be between 3 and 24 characters", Toast.LENGTH_SHORT).show();
                return;
            }
            if (fullName.length() > 80) {
                Toast.makeText(this, "Name must be under 80 characters", Toast.LENGTH_SHORT).show();
                return;
            }
            if (bio.length() > 160) {
                Toast.makeText(this, "Bio must be under 160 characters", Toast.LENGTH_SHORT).show();
                return;
            }

            sessionManager.updateProfile(username, fullName, bio, selectedAvatarUrl);
            Toast.makeText(this, "Profile updated successfully!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
