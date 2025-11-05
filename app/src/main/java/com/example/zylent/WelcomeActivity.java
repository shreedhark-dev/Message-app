package com.example.zylent;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // We set our new welcome layout
        setContentView(R.layout.activity_welcome);

        Button continueButton = findViewById(R.id.continue_button);
        continueButton.setOnClickListener(v -> {
            // When "Continue" is clicked, we move to the next step: Permissions.
            // We will create this activity next.
            Intent intent = new Intent(WelcomeActivity.this, PermissionsActivity.class);
            startActivity(intent);
        });

        // We will add logic for the "Restore" button much later in the project.

        // 1. Find the button by its ID from activity_welcome.xml
        Button buttonRestore = findViewById(R.id.restore_button);

        // 2. Set the click listener
        buttonRestore.setOnClickListener(v -> {
            // 3. Create an Intent to launch TransferAccountActivity
            Intent intent = new Intent(WelcomeActivity.this, TransferAccountActivity.class);

            // 4. Start the activity
            startActivity(intent);

            // We do NOT call finish() here, because we want the user
            // to be able to come back to the Welcome screen if they cancel the transfer.
        });

    }
}
    