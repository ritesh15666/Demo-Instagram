package com.example.demoinstagram.comments;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.demoinstagram.R;
import com.example.demoinstagram.model.Comment;
import com.example.demoinstagram.repository.SafeHerRepository;
import com.example.demoinstagram.utils.SessionManager;

import java.util.ArrayList;
import java.util.List;

public class CommentsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private EditText etCommentInput;
    private Button btnSendComment;
    private SafeHerRepository repository;
    private SessionManager sessionManager;
    private String postId;
    private CommentAdapter adapter;
    private List<Comment> postComments = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_comments);

        repository = SafeHerRepository.getInstance();
        sessionManager = new SessionManager(this);
        postId = getIntent().getStringExtra("post_id");

        recyclerView = findViewById(R.id.recyclerViewComments);
        etCommentInput = findViewById(R.id.etCommentInput);
        btnSendComment = findViewById(R.id.btnSendComment);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        for (Comment c : repository.getComments()) {
            if (c.getPostId().equals(postId)) {
                postComments.add(c);
            }
        }

        adapter = new CommentAdapter(this, postComments);
        recyclerView.setAdapter(adapter);

        btnSendComment.setOnClickListener(v -> {
            String text = etCommentInput.getText().toString().trim();
            if (text.isEmpty()) return;

            Comment newComment = new Comment(
                    "c_" + System.currentTimeMillis(),
                    postId,
                    sessionManager.getUserId(),
                    sessionManager.getUsername(),
                    "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=500",
                    text,
                    "Just now"
            );

            repository.addComment(newComment);
            postComments.add(newComment);
            adapter.notifyItemInserted(postComments.size() - 1);
            etCommentInput.setText("");
            Toast.makeText(this, "Comment added", Toast.LENGTH_SHORT).show();
        });
    }
}
