package com.example.demoinstagram.home;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.demoinstagram.R;
import com.example.demoinstagram.model.User;

import java.util.List;

public class StoryAdapter extends RecyclerView.Adapter<StoryAdapter.ViewHolder> {

    private final Context context;
    private final List<User> userList;

    public StoryAdapter(Context context, List<User> userList) {
        this.context = context;
        this.userList = userList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_story, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        if (position == 0) {
            holder.tvUsername.setText("Your Story");
            Glide.with(context).load("https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=500").circleCrop().into(holder.ivProfile);
            holder.itemView.setOnClickListener(v -> {
                Intent intent = new Intent(context, StoryViewerActivity.class);
                intent.putExtra("username", "Your Story");
                intent.putExtra("image_url", "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=800");
                context.startActivity(intent);
            });
        } else {
            User user = userList.get(position - 1);
            holder.tvUsername.setText(user.getUsername());
            Glide.with(context).load(user.getProfileImage()).circleCrop().into(holder.ivProfile);
            holder.itemView.setOnClickListener(v -> {
                Intent intent = new Intent(context, StoryViewerActivity.class);
                intent.putExtra("username", user.getUsername());
                intent.putExtra("image_url", user.getProfileImage());
                context.startActivity(intent);
            });
        }
    }

    @Override
    public int getItemCount() {
        return userList.size() + 1;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivProfile, ivStoryRing;
        TextView tvUsername;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivProfile = itemView.findViewById(R.id.ivStoryProfile);
            ivStoryRing = itemView.findViewById(R.id.ivStoryRing);
            tvUsername = itemView.findViewById(R.id.tvStoryUsername);
        }
    }
}
