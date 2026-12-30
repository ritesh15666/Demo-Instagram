package com.example.demoinstagram.post;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.demoinstagram.R;
import com.example.demoinstagram.comments.CommentsActivity;
import com.example.demoinstagram.model.Post;
import com.example.demoinstagram.repository.SafeHerRepository;
import com.example.demoinstagram.utils.SessionManager;

import java.util.List;

public class PostAdapter extends RecyclerView.Adapter<PostAdapter.PostViewHolder> {

    private Context context;
    private List<Post> postList;
    private SessionManager sessionManager;
    private SafeHerRepository repository;

    public PostAdapter(Context context, List<Post> postList) {
        this.context = context;
        this.postList = postList;
        this.sessionManager = new SessionManager(context);
        this.repository = SafeHerRepository.getInstance();
    }

    @NonNull
    @Override
    public PostViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_post, parent, false);
        return new PostViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PostViewHolder holder, int position) {
        Post post = postList.get(position);

        holder.tvUsername.setText(post.getUsername());
        holder.tvCaptionUsername.setText(post.getUsername());
        holder.tvTimestamp.setText(post.getCreatedAt());
        holder.tvCaption.setText(post.getCaption());
        holder.tvLikesCount.setText(post.getLikeCount() + " likes");
        holder.tvViewComments.setText("View all " + post.getCommentCount() + " comments");

        Glide.with(context).load(post.getUserProfileImage()).circleCrop().into(holder.ivUserProfile);
        Glide.with(context).load(post.getImageUrl()).into(holder.ivPostImage);

        if (post.isProtected()) {
            holder.ivShield.setVisibility(View.VISIBLE);
            holder.layoutProtectedBadge.setVisibility(View.VISIBLE);
            holder.tvProtectedBadgeText.setText("Protected by SafeHer AI (ID: " + post.getImageId() + ")");
        } else {
            holder.ivShield.setVisibility(View.GONE);
            holder.layoutProtectedBadge.setVisibility(View.GONE);
        }

        holder.btnLike.setImageResource(post.isLikedByMe() ? android.R.drawable.star_on : android.R.drawable.star_off);
        holder.btnLike.setOnClickListener(v -> {
            post.setLikedByMe(!post.isLikedByMe());
            if (post.isLikedByMe()) {
                post.setLikeCount(post.getLikeCount() + 1);
            } else {
                post.setLikeCount(Math.max(0, post.getLikeCount() - 1));
            }
            notifyItemChanged(position);
        });

        View.OnClickListener commentClickListener = v -> {
            Intent intent = new Intent(context, CommentsActivity.class);
            intent.putExtra("post_id", post.getId());
            context.startActivity(intent);
        };
        holder.btnComment.setOnClickListener(commentClickListener);
        holder.tvViewComments.setOnClickListener(commentClickListener);

        holder.btnDownload.setOnClickListener(v -> {
            if (!post.isAllowDownload()) {
                Toast.makeText(context, "Downloading is disabled by the image owner.", Toast.LENGTH_SHORT).show();
                return;
            }

            repository.recordDownload(post, sessionManager.getUserId(), sessionManager.getUsername());
            Toast.makeText(context, "Image downloaded successfully! Notification sent to owner.", Toast.LENGTH_LONG).show();
        });

        holder.btnBookmark.setOnClickListener(v -> {
            Toast.makeText(context, "Post saved to bookmarks", Toast.LENGTH_SHORT).show();
        });

        holder.ivPostImage.setOnClickListener(v -> {
            Intent intent = new Intent(context, PostDetailsActivity.class);
            intent.putExtra("post_id", post.getId());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return postList.size();
    }

    public static class PostViewHolder extends RecyclerView.ViewHolder {
        ImageView ivUserProfile, ivPostImage, ivShield, btnLike, btnComment, btnDownload, btnBookmark;
        TextView tvUsername, tvTimestamp, tvProtectedBadgeText, tvLikesCount, tvCaptionUsername, tvCaption, tvViewComments;
        LinearLayout layoutProtectedBadge;

        public PostViewHolder(@NonNull View itemView) {
            super(itemView);
            ivUserProfile = itemView.findViewById(R.id.ivUserProfile);
            ivPostImage = itemView.findViewById(R.id.ivPostImage);
            ivShield = itemView.findViewById(R.id.ivShield);
            btnLike = itemView.findViewById(R.id.btnLike);
            btnComment = itemView.findViewById(R.id.btnComment);
            btnDownload = itemView.findViewById(R.id.btnDownload);
            btnBookmark = itemView.findViewById(R.id.btnBookmark);
            tvUsername = itemView.findViewById(R.id.tvUsername);
            tvTimestamp = itemView.findViewById(R.id.tvTimestamp);
            tvProtectedBadgeText = itemView.findViewById(R.id.tvProtectedBadgeText);
            tvLikesCount = itemView.findViewById(R.id.tvLikesCount);
            tvCaptionUsername = itemView.findViewById(R.id.tvCaptionUsername);
            tvCaption = itemView.findViewById(R.id.tvCaption);
            tvViewComments = itemView.findViewById(R.id.tvViewComments);
            layoutProtectedBadge = itemView.findViewById(R.id.layoutProtectedBadge);
        }
    }
}
