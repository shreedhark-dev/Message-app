package com.example.zylent;

public class Chat {

    private final String contactName;
    private final String lastMessage;
    private final String timestamp;
    // In a real app, you would also have a field for the profile image URL or URI
    // private String profileImageUrl;

    public Chat(String contactName, String lastMessage, String timestamp) {
        this.contactName = contactName;
        this.lastMessage = lastMessage;
        this.timestamp = timestamp;
    }

    public String getContactName() {
        return contactName;
    }

    public String getLastMessage() {
        return lastMessage;
    }

    public String getTimestamp() {
        return timestamp;
    }
}
