package com.example.demoinstagram.messages;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.demoinstagram.R;
import com.example.demoinstagram.model.User;
import com.example.demoinstagram.repository.SafeHerRepository;

import java.util.List;

public class MessagesFragment extends Fragment {

    private RecyclerView recyclerView;
    private SafeHerRepository repository;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_messages, container, false);
        repository = SafeHerRepository.getInstance();

        recyclerView = view.findViewById(R.id.recyclerViewMessages);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        MessagesAdapter adapter = new MessagesAdapter(repository.getUsers());
        recyclerView.setAdapter(adapter);

        return view;
    }

    private class MessagesAdapter extends RecyclerView.Adapter<MessagesAdapter.ViewHolder> {
        private List<User> list;

        public MessagesAdapter(List<User> list) {
            this.list = list;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(getContext()).inflate(R.layout.item_message, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            User user = list.get(position);
            holder.tvUsername.setText(user.getUsername());
            Glide.with(getContext()).load(user.getProfileImage()).circleCrop().into(holder.ivUser);

            holder.itemView.setOnClickListener(v -> {
                Intent intent = new Intent(getContext(), ChatActivity.class);
                intent.putExtra("username", user.getUsername());
                startActivity(intent);
            });
        }

        @Override
        public int getItemCount() {
            return list.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            ImageView ivUser;
            TextView tvUsername, tvLast;

            ViewHolder(View itemView) {
                super(itemView);
                ivUser = itemView.findViewById(R.id.ivMsgUser);
                tvUsername = itemView.findViewById(R.id.tvMsgUsername);
                tvLast = itemView.findViewById(R.id.tvMsgLast);
            }
        }
    }
}
