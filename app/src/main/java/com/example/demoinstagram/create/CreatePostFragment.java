package com.example.demoinstagram.create;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.bumptech.glide.Glide;
import com.example.demoinstagram.R;
import com.example.demoinstagram.model.Post;
import com.example.demoinstagram.repository.SafeHerRepository;
import com.example.demoinstagram.utils.SessionManager;

public class CreatePostFragment extends Fragment {

    private ImageView ivSelectedImage;
    private Button btnSelectImage, btnPublish;
    private EditText etCaption;
    private CheckBox cbProtect, cbAllowDownload;

    private Uri selectedImageUri;
    private String sampleImageUrl = "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=800";
    private SessionManager sessionManager;
    private SafeHerRepository repository;

    private final ActivityResultLauncher<Intent> imagePickerLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    selectedImageUri = result.getData().getData();
                    Glide.with(this).load(selectedImageUri).into(ivSelectedImage);
                }
            }
    );

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_create_post, container, false);

        sessionManager = new SessionManager(getContext());
        repository = SafeHerRepository.getInstance();

        ivSelectedImage = view.findViewById(R.id.ivSelectedImage);
        btnSelectImage = view.findViewById(R.id.btnSelectImage);
        btnPublish = view.findViewById(R.id.btnPublish);
        etCaption = view.findViewById(R.id.etCaption);
        cbProtect = view.findViewById(R.id.cbProtect);
        cbAllowDownload = view.findViewById(R.id.cbAllowDownload);

        Glide.with(this).load(sampleImageUrl).into(ivSelectedImage);

        btnSelectImage.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK);
            intent.setType("image/*");
            imagePickerLauncher.launch(intent);
        });

        btnPublish.setOnClickListener(v -> {
            String caption = etCaption.getText().toString().trim();
            boolean isProtected = cbProtect.isChecked();
            boolean allowDownload = cbAllowDownload.isChecked();

            String imageUrl = selectedImageUri != null ? selectedImageUri.toString() : sampleImageUrl;
            String imageId = isProtected ? "SH-" + (100 + (int)(Math.random() * 900)) + "-2026" : "";
            String sha256 = isProtected ? "e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855" : "";

            Post newPost = new Post(
                    "post_" + System.currentTimeMillis(),
                    sessionManager.getUserId(),
                    sessionManager.getUsername(),
                    "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=500",
                    imageUrl,
                    caption,
                    imageId,
                    isProtected,
                    true,
                    allowDownload,
                    0,
                    0,
                    "Just now",
                    sha256
            );

            repository.addPost(newPost);
            Toast.makeText(getContext(), isProtected ? "Post published with SafeHer AI Protection (" + imageId + ")" : "Post published successfully!", Toast.LENGTH_LONG).show();

            etCaption.setText("");
            if (getActivity() != null) {
                com.google.android.material.bottomnavigation.BottomNavigationView bnv = getActivity().findViewById(R.id.bottomNavigationView);
                if (bnv != null) {
                    bnv.setSelectedItemId(R.id.nav_home);
                }
            }
        });

        return view;
    }
}
