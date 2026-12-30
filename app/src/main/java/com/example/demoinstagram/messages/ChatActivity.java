package com.example.demoinstagram.messages;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.demoinstagram.R;

public class ChatActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        String username = getIntent().getStringExtra("username");
        TextView tvTitle = findViewById(R.id.tvChatTitle);
        if (username != null) {
            tvTitle.setText("@" + username);
        }
    }
}
