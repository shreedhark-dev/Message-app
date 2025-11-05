package com.example.zylent;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TasksAdapter extends RecyclerView.Adapter<TasksAdapter.TaskViewHolder> {

    private final List<Task> taskList;

    public TasksAdapter(List<Task> taskList) {
        this.taskList = taskList;
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate our item_task.xml layout
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        // Get the data for the current position
        Task task = taskList.get(position);

        // Bind the data to the views in the ViewHolder
        holder.taskTitle.setText(task.getTitle());
        holder.taskDescription.setText(task.getDescription());
        holder.taskAssignee.setText("Assigned to: " + task.getAssignee());
        holder.taskStatus.setText(task.getStatus());
    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }

    /**
     * The ViewHolder holds references to the views for a single item in the list.
     */
    public static class TaskViewHolder extends RecyclerView.ViewHolder {
        final TextView taskTitle;
        final TextView taskDescription;
        final TextView taskAssignee;
        final TextView taskStatus;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            taskTitle = itemView.findViewById(R.id.task_title);
            taskDescription = itemView.findViewById(R.id.task_description);
            taskAssignee = itemView.findViewById(R.id.task_assignee);
            taskStatus = itemView.findViewById(R.id.task_status);
        }
    }
}
