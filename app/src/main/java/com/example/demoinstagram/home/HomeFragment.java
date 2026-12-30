package com.example.demoinstagram.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.example.demoinstagram.R;
import com.example.demoinstagram.create.CreatePostFragment;
import com.example.demoinstagram.messages.MessagesFragment;
import com.example.demoinstagram.notifications.NotificationFragment;
import com.example.demoinstagram.post.PostAdapter;
import com.example.demoinstagram.repository.SafeHerRepository;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomeFragment extends Fragment {

    private RecyclerView recyclerViewFeed, recyclerViewStories;
    private SwipeRefreshLayout swipeRefreshLayout;
    private PostAdapter postAdapter;
    private StoryAdapter storyAdapter;
    private SafeHerRepository repository;
    private ImageView btnToolbarCreate, btnToolbarActivity, btnToolbarMessage;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        repository = SafeHerRepository.getInstance();

        recyclerViewFeed = view.findViewById(R.id.recyclerViewFeed);
        recyclerViewStories = view.findViewById(R.id.recyclerViewStories);
        swipeRefreshLayout = view.findViewById(R.id.swipeRefreshLayout);
        btnToolbarCreate = view.findViewById(R.id.btnToolbarCreate);
        btnToolbarActivity = view.findViewById(R.id.btnToolbarActivity);
        btnToolbarMessage = view.findViewById(R.id.btnToolbarMessage);

        if (recyclerViewStories != null) {
            recyclerViewStories.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
            storyAdapter = new StoryAdapter(getContext(), repository.getUsers());
            recyclerViewStories.setAdapter(storyAdapter);
        }

        if (recyclerViewFeed != null) {
            recyclerViewFeed.setLayoutManager(new LinearLayoutManager(getContext()));
            postAdapter = new PostAdapter(getContext(), repository.getPosts());
            recyclerViewFeed.setAdapter(postAdapter);
        }

        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setOnRefreshListener(() -> {
                if (postAdapter != null) postAdapter.notifyDataSetChanged();
                if (storyAdapter != null) storyAdapter.notifyDataSetChanged();
                swipeRefreshLayout.setRefreshing(false);
            });
        }

        if (btnToolbarCreate != null) {
            btnToolbarCreate.setOnClickListener(v -> {
                if (getActivity() != null) {
                    getActivity().getSupportFragmentManager().beginTransaction()
                            .replace(R.id.navHostFragment, new CreatePostFragment())
                            .commit();
                    BottomNavigationView bnv = getActivity().findViewById(R.id.bottomNavigationView);
                    if (bnv != null) bnv.setSelectedItemId(R.id.nav_create);
                }
            });
        }

        if (btnToolbarActivity != null) {
            btnToolbarActivity.setOnClickListener(v -> {
                if (getActivity() != null) {
                    getActivity().getSupportFragmentManager().beginTransaction()
                            .replace(R.id.navHostFragment, new NotificationFragment())
                            .commit();
                }
            });
        }

        if (btnToolbarMessage != null) {
            btnToolbarMessage.setOnClickListener(v -> {
                if (getActivity() != null) {
                    getActivity().getSupportFragmentManager().beginTransaction()
                            .replace(R.id.navHostFragment, new MessagesFragment())
                            .commit();
                }
            });
        }

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        if (postAdapter != null) postAdapter.notifyDataSetChanged();
    }
}
