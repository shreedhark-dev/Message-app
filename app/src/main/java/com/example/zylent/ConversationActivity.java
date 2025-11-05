package com.example.zylent;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class ConversationActivity extends AppCompatActivity {

    public static final String EXTRA_CONTACT_NAME = "CONTACT_NAME";

    private RecyclerView conversationRecyclerView;
    private MessageAdapter messageAdapter;
    private List<Message> messageList;
    private EditText messageInput;
    private FloatingActionButton sendButton;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_conversation);

        // --- Toolbar Setup ---
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

        String contactName = getIntent().getStringExtra(EXTRA_CONTACT_NAME);
        if (contactName != null) {
            setTitle(contactName);
        } else {
            setTitle("Conversation");
        }

        // --- RecyclerView Setup ---
        conversationRecyclerView = findViewById(R.id.conversation_recycler_view);
        messageList = new ArrayList<>();
        messageAdapter = new MessageAdapter(messageList);

        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        // This is important - it makes the list start from the bottom
        layoutManager.setStackFromEnd(true);
        conversationRecyclerView.setLayoutManager(layoutManager);
        conversationRecyclerView.setAdapter(messageAdapter);

        // --- Message Input and Send Button Setup ---
        messageInput = findViewById(R.id.message_input);
        sendButton = findViewById(R.id.send_button);

        sendButton.setOnClickListener(v -> sendMessage());

        // --- Load Sample Data ---
        loadSampleConversation();
    }

    private void loadSampleConversation() {
        // Here you would fetch message history from your server/database.
        // We'll create dummy data for now.
        messageList.add(new Message("Hey! How's it going?", false));
        messageList.add(new Message("Hi! I'm doing great, thanks for asking. Just working on this chat app.", true));
        messageList.add(new Message("Oh wow, that sounds cool! How is it coming along?", false));
        messageList.add(new Message("It's going well. I just finished the conversation UI.", true));

        messageAdapter.notifyDataSetChanged();
        // Scroll to the bottom to show the latest message
        conversationRecyclerView.scrollToPosition(messageList.size() - 1);
    }

    private void sendMessage() {
        String messageText = messageInput.getText().toString().trim();

        if (messageText.isEmpty()) {
            return; // Don't send empty messages
        }

        // Add the new message to our list (as a "sent" message)
        messageList.add(new Message(messageText, true));

        // Notify the adapter that a new item has been added
        messageAdapter.notifyItemInserted(messageList.size() - 1);

        // Scroll the RecyclerView to the bottom to see the new message
        conversationRecyclerView.scrollToPosition(messageList.size() - 1);

        // Clear the input field for the next message
        messageInput.setText("");

        // --- Open-Source Backend Task ---
        // In a real app, this is where you would send 'messageText'
        // to your open-source server via a WebSocket or HTTP POST request.
    }


    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
