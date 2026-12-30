package com.example.demoinstagram.profile;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.demoinstagram.R;
import com.example.demoinstagram.auth.LoginActivity;
import com.example.demoinstagram.model.Post;
import com.example.demoinstagram.post.PostDetailsActivity;
import com.example.demoinstagram.repository.SafeHerRepository;
import com.example.demoinstagram.utils.SessionManager;

import java.util.List;

public class ProfileFragment extends Fragment {

    private ImageView ivProfilePic, btnProfileMenu;
    private TextView tvProfileUsernameTop, tvProfileFullName, tvProfileBio, tvPostsCount;
    private Button btnEditProfile, btnLogout;
    private RecyclerView recyclerViewProfilePosts;

    private SessionManager sessionManager;
    private SafeHerRepository repository;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        sessionManager = new SessionManager(getContext());
        repository = SafeHerRepository.getInstance();

        ivProfilePic = view.findViewById(R.id.ivProfilePic);
        tvProfileUsernameTop = view.findViewById(R.id.tvProfileUsernameTop);
        tvProfileFullName = view.findViewById(R.id.tvProfileFullName);
        tvProfileBio = view.findViewById(R.id.tvProfileBio);
        tvPostsCount = view.findViewById(R.id.tvPostsCount);
        btnEditProfile = view.findViewById(R.id.btnEditProfile);
        btnLogout = view.findViewById(R.id.btnLogout);
        btnProfileMenu = view.findViewById(R.id.btnProfileMenu);
        recyclerViewProfilePosts = view.findViewById(R.id.recyclerViewProfilePosts);

        loadProfileData();

        List<Post> userPosts = repository.getPostsForUser(sessionManager.getUserId());
        tvPostsCount.setText(String.valueOf(userPosts.size()));

        recyclerViewProfilePosts.setLayoutManager(new GridLayoutManager(getContext(), 3));
        ProfilePostsAdapter adapter = new ProfilePostsAdapter(userPosts);
        recyclerViewProfilePosts.setAdapter(adapter);

        btnEditProfile.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), EditProfileActivity.class);
            startActivity(intent);
        });

        btnProfileMenu.setOnClickListener(v -> Toast.makeText(getContext(), "Account settings", Toast.LENGTH_SHORT).show());

        btnLogout.setOnClickListener(v -> {
            sessionManager.logout();
            Intent intent = new Intent(getContext(), LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        return view;
    }

    private void loadProfileData() {
        if (sessionManager != null && tvProfileUsernameTop != null) {
            tvProfileUsernameTop.setText(sessionManager.getUsername());
            tvProfileFullName.setText(sessionManager.getFullName());
            tvProfileBio.setText(sessionManager.getBio());
            Glide.with(this).load(sessionManager.getAvatarUrl()).circleCrop().into(ivProfilePic);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        loadProfileData();
    }

    private class ProfilePostsAdapter extends RecyclerView.Adapter<ProfilePostsAdapter.ViewHolder> {
        private List<Post> list;

        public ProfilePostsAdapter(List<Post> list) {
            this.list = list;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            ImageView iv = new ImageView(parent.getContext());
            iv.setLayoutParams(new ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, 350
            ));
            iv.setScaleType(ImageView.ScaleType.CENTER_CROP);
            iv.setPadding(2, 2, 2, 2);
            return new ViewHolder(iv);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            Post post = list.get(position);
            Glide.with(holder.itemView.getContext()).load(post.getImageUrl()).into(holder.iv);
            holder.itemView.setOnClickListener(v -> {
                Intent intent = new Intent(getContext(), PostDetailsActivity.class);
                intent.putExtra("post_id", post.getId());
                holder.itemView.getContext().startActivity(intent);
            });
        }

        @Override
        public int getItemCount() {
            return list.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            ImageView iv;
            ViewHolder(View itemView) {
                super(itemView);
                iv = (ImageView) itemView;
            }
        }
    }
}
