package com.example.zylent;public class Task {
    private String title;
    private String description;
    private String assignee;
    private String status;

    // Constructor to create a new Task object
    public Task(String title, String description, String assignee, String status) {
        this.title = title;
        this.description = description;
        this.assignee = assignee;
        this.status = status;
    }

    // --- Getter methods to access the data ---
    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getAssignee() {
        return assignee;
    }

    public String getStatus() {
        return status;
    }
}
