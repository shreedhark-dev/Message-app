package com.example.zylent;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.ChatViewHolder> {

    private final List<Chat> chatList;

    public ChatAdapter(List<Chat> chatList) {
        this.chatList = chatList;
    }

    @NonNull
    @Override
    public ChatViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate our chat_list_item layout
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.chat_list_item, parent, false);
        return new ChatViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ChatViewHolder holder, int position) {
        // Get the chat data for the current position
        Chat chat = chatList.get(position);

        // Bind the data to the views in the ViewHolder
        holder.contactName.setText(chat.getContactName());
        holder.lastMessage.setText(chat.getLastMessage());
        holder.timestamp.setText(chat.getTimestamp());

        // Here you would load the profile image using a library like Glide or Picasso
        // For now, we use the placeholder.
        // holder.profileImage.setImageResource(...);
    }

    @Override
    public int getItemCount() {
        return chatList.size();
    }

    /**
     * The ViewHolder class holds the views for a single item.
     */
    public static class ChatViewHolder extends RecyclerView.ViewHolder {
        public TextView contactName, lastMessage, timestamp;
        public ImageView profileImage;

        public ChatViewHolder(View view) {
            super(view);
            contactName = view.findViewById(R.id.contact_name_text);
            lastMessage = view.findViewById(R.id.last_message_text);
            timestamp = view.findViewById(R.id.timestamp_text);
            profileImage = view.findViewById(R.id.profile_image);

            // You can set an OnClickListener for the whole item here
            view.setOnClickListener(v -> {
                // Get the context from the view
                Context context = v.getContext();

                // Get the name of the contact that was clicked
                String name = contactName.getText().toString();

                // Create an intent to launch ConversationActivity
                Intent intent = new Intent(context, ConversationActivity.class);

                // Pass the contact's name to the new activity
                intent.putExtra(ConversationActivity.EXTRA_CONTACT_NAME, name);

                // Start the activity
                context.startActivity(intent);
            });
        }
    }
}
