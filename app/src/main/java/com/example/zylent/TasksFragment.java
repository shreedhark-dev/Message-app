package com.example.zylent;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

/**
 * A fragment that displays a list of tasks for a project group.
 * This is the "Killer Utility" screen.
 */
public class TasksFragment extends Fragment {

    private RecyclerView tasksRecyclerView;
    private TasksAdapter tasksAdapter;
    private List<Task> taskList;

    public TasksFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_tasks, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 1. Find the RecyclerView and the FloatingActionButton from the layout
        tasksRecyclerView = view.findViewById(R.id.tasks_recycler_view);
        FloatingActionButton fabNewTask = view.findViewById(R.id.fab_new_task);

        // 2. Initialize the list and add some sample data for testing
        taskList = new ArrayList<>();
        loadSampleTasks();

        // 3. Create an instance of our TasksAdapter
        tasksAdapter = new TasksAdapter(taskList);

        // 4. Set the adapter on the RecyclerView
        tasksRecyclerView.setAdapter(tasksAdapter);

        // 5. Set a click listener for the "Add Task" button
        fabNewTask.setOnClickListener(v -> {
            // TODO: In the future, this will open a dialog or a new screen to create a real task.
            Toast.makeText(requireContext(), "New Task button clicked!", Toast.LENGTH_SHORT).show();
        });
    }

    /**
     * Creates a dummy list of tasks for demonstration purposes.
     * In a real app, this data would come from a database (like Supabase).
     */
    private void loadSampleTasks() {
        taskList.add(new Task("Write Introduction", "Draft the first 500 words for the project intro.", "Alice", "In Progress"));
        taskList.add(new Task("Research Topic X", "Gather at least 5 academic sources on Topic X.", "Bob", "To Do"));
        taskList.add(new Task("Create Presentation", "Design the initial 10 slides for the final presentation.", "Charlie", "To Do"));
        taskList.add(new Task("Review Final Draft", "Proofread the entire document for errors.", "Alice", "Done"));
        taskList.add(new Task("Submit Project", "Upload the final PDF to the university portal.", "Bob", "To Do"));
    }
}
