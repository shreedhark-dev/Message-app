package com.example.zylent;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.InputType;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment; // Import Fragment

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.concurrent.TimeUnit;

public class MainActivity extends AppCompatActivity {

    // --- Views ---
    private FloatingActionButton fabNewChat;
    private FloatingActionButton fabNewStatus;
    private FloatingActionButton fabNewTask; // The new FAB for our Killer Utility
    private BottomNavigationView bottomNav;
    private Toolbar toolbar;

    // --- PIN Reminder Logic Variables ---
    private SharedPreferences sharedPreferences;
    private static final String PREFS_NAME = "ZylentAppPrefs";
    private static final String KEY_PIN_REMINDERS_ENABLED = "pin_reminders";
    private static final String KEY_REG_LOCK_PIN = "registrationLockPin";
    private static final String KEY_LAUNCH_COUNTER = "launchCounter";
    private static final String KEY_LAST_REMINDER_TIMESTAMP = "lastReminderTimestamp";
    private static final int LAUNCHES_UNTIL_REMINDER = 5;
    private static final long DAYS_UNTIL_REMINDER = 1;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // --- 1. Initialize all views ---
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        fabNewChat = findViewById(R.id.fab_new_chat);
        fabNewStatus = findViewById(R.id.fab_new_status);
        fabNewTask = findViewById(R.id.fab_new_task);
        bottomNav = findViewById(R.id.bottom_navigation);

        // Initialize SharedPreferences for PIN Reminders
        sharedPreferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        // We can temporarily disable this while focusing on the new UI
        // checkAndShowPinReminder();

        // --- 2. Set up click listeners for the FABs ---
        fabNewChat.setOnClickListener(v -> Toast.makeText(this, "New Chat Clicked!", Toast.LENGTH_SHORT).show());
        fabNewStatus.setOnClickListener(v -> Toast.makeText(this, "New Camera Status Clicked!", Toast.LENGTH_SHORT).show());
        fabNewTask.setOnClickListener(v -> Toast.makeText(this, "New Task Clicked!", Toast.LENGTH_SHORT).show());


        // --- 3. Set up the core logic for the Bottom Navigation ---
        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            int itemId = item.getItemId();

            // First, hide all FABs. We'll show the correct one(s) in the if/else block.
            fabNewChat.setVisibility(View.GONE);
            fabNewStatus.setVisibility(View.GONE);
            fabNewTask.setVisibility(View.GONE);

            if (itemId == R.id.nav_chats) {
                // TODO: Replace with a real ChatsFragment in the future
                // selectedFragment = new ChatsFragment();
                toolbar.setTitle("Chats");
                // Show the chat and status FABs
                fabNewChat.setVisibility(View.VISIBLE);
                fabNewStatus.setVisibility(View.VISIBLE);

            } else if (itemId == R.id.nav_status) {
                // TODO: Replace with a real StatusFragment in the future
                // selectedFragment = new StatusFragment();
                toolbar.setTitle("Status");
                // Show only the status FAB
                fabNewStatus.setVisibility(View.VISIBLE);

            } else if (itemId == R.id.nav_calls) {
                // WE ARE USING THE "CALLS" TAB FOR OUR "TASKS" KILLER UTILITY
                selectedFragment = new TasksFragment();
                toolbar.setTitle("Project Tasks");
                // Show only the task FAB
                fabNewTask.setVisibility(View.VISIBLE);
            }

            // Perform the fragment transaction if a fragment was selected
            if (selectedFragment != null) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.main_fragment_container, selectedFragment)
                        .commit();
            }
            return true;
        });

        // --- 4. Set the default selected item on launch ---
        // This will trigger the listener above, load TasksFragment, and show the correct FAB.
        if (savedInstanceState == null) {
            bottomNav.setSelectedItemId(R.id.nav_calls);
        }
    }


    // --- All other methods remain the same ---

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();

        if (itemId == R.id.action_settings) {
            Intent intent = new Intent(this, SettingsActivity.class);
            startActivity(intent);
            return true;
        } else if (itemId == R.id.action_search) {
            Toast.makeText(this, "Search clicked", Toast.LENGTH_SHORT).show();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void checkAndShowPinReminder() {
        boolean remindersEnabled = sharedPreferences.getBoolean(KEY_PIN_REMINDERS_ENABLED, false);
        if (!remindersEnabled) {
            return;
        }
        int currentLaunches = sharedPreferences.getInt(KEY_LAUNCH_COUNTER, 0) + 1;
        sharedPreferences.edit().putInt(KEY_LAUNCH_COUNTER, currentLaunches).apply();
        long lastReminderTime = sharedPreferences.getLong(KEY_LAST_REMINDER_TIMESTAMP, 0);
        long currentTime = System.currentTimeMillis();
        long daysSinceLastReminder = TimeUnit.MILLISECONDS.toDays(currentTime - lastReminderTime);

        if (currentLaunches >= LAUNCHES_UNTIL_REMINDER && daysSinceLastReminder >= DAYS_UNTIL_REMINDER) {
            showPinEntryDialog();
        }
    }

    private void showPinEntryDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Confirm your PIN");
        builder.setMessage("To help you remember, please enter your Zylent PIN.");

        final EditText input = new EditText(this);
        input.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_VARIATION_PASSWORD);
        input.setHint("Enter PIN");
        builder.setView(input);

        builder.setPositiveButton("OK", (dialog, which) -> {
            String enteredPin = input.getText().toString();
            String savedPin = sharedPreferences.getString(KEY_REG_LOCK_PIN, null);

            if (enteredPin.equals(savedPin)) {
                Toast.makeText(this, "PIN Confirmed!", Toast.LENGTH_SHORT).show();
                resetReminderCounters();
            } else {
                Toast.makeText(this, "Incorrect PIN", Toast.LENGTH_LONG).show();
            }
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());
        builder.setCancelable(false);
        builder.show();
    }

    private void resetReminderCounters() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putInt(KEY_LAUNCH_COUNTER, 0);
        editor.putLong(KEY_LAST_REMINDER_TIMESTAMP, System.currentTimeMillis());
        editor.apply();
    }
}
