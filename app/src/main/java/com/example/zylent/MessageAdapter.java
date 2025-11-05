package com.example.zylent;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;import java.util.List;

public class MessageAdapter extends RecyclerView.Adapter<MessageAdapter.MessageViewHolder> {

    private final List<Message> messageList;

    // Define integer constants for the two view types.
    private static final int VIEW_TYPE_SENT = 1;
    private static final int VIEW_TYPE_RECEIVED = 2;

    public MessageAdapter(List<Message> messageList) {
        this.messageList = messageList;
    }

    /**
     * This is the critical method. It checks the message type
     * and returns the appropriate constant.
     */
    @Override
    public int getItemViewType(int position) {
        Message message = messageList.get(position);
        if (message.isSentByUser()) {
            return VIEW_TYPE_SENT;
        } else {
            return VIEW_TYPE_RECEIVED;
        }
    }

    @NonNull
    @Override
    public MessageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        // Based on the viewType, inflate the correct layout.
        if (viewType == VIEW_TYPE_SENT) {
            view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.message_item_sent, parent, false);
        } else { // viewType == VIEW_TYPE_RECEIVED
            view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.message_item_received, parent, false);
        }
        return new MessageViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MessageViewHolder holder, int position) {
        Message message = messageList.get(position);
        holder.messageBody.setText(message.getText());
    }

    @Override
    public int getItemCount() {
        return messageList.size();
    }

    /**
     * A simple ViewHolder that just holds a reference to the TextView.
     */
    public static class MessageViewHolder extends RecyclerView.ViewHolder {
        TextView messageBody;

        public MessageViewHolder(View view) {
            super(view);
            messageBody = view.findViewById(R.id.message_body);
        }
    }
}
