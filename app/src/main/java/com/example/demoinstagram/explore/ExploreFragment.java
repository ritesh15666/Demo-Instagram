package com.example.demoinstagram.explore;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.demoinstagram.R;
import com.example.demoinstagram.model.Post;
import com.example.demoinstagram.post.PostDetailsActivity;
import com.example.demoinstagram.repository.SafeHerRepository;

import java.util.List;

public class ExploreFragment extends Fragment {

    private RecyclerView recyclerView;
    private SafeHerRepository repository;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_explore, container, false);
        repository = SafeHerRepository.getInstance();

        recyclerView = view.findViewById(R.id.recyclerViewExplore);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));

        List<Post> posts = repository.getPosts();
        ExploreAdapter adapter = new ExploreAdapter(posts);
        recyclerView.setAdapter(adapter);

        return view;
    }

    private class ExploreAdapter extends RecyclerView.Adapter<ExploreAdapter.ViewHolder> {
        private List<Post> list;

        public ExploreAdapter(List<Post> list) {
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
                startActivity(intent);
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
