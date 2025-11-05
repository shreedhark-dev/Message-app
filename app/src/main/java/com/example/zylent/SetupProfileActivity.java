package com.example.zylent;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

public class SetupProfileActivity extends AppCompatActivity {

    private TextInputEditText firstNameInput;
    private Button nextButton;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ✅ Set the content view to our new layout
        setContentView(R.layout.activity_setup_profile);

        firstNameInput = findViewById(R.id.first_name_input);
        nextButton = findViewById(R.id.next_button);

        nextButton.setOnClickListener(v -> {
            String firstName = firstNameInput.getText().toString().trim();

            if (firstName.isEmpty()) {
                firstNameInput.setError("First name is required");
                return;
            }

            // --- SERVER SIMULATION ---
            // In a real app, you would save the profile name and image to your server here.
            // --- END SIMULATION ---

            Toast.makeText(this, "Profile created! Welcome, " + firstName, Toast.LENGTH_SHORT).show();

            // Navigate to the main screen of the app (which we will create next)
            Intent intent = new Intent(this, MainActivity.class);

            // These flags clear the entire task stack and start fresh.
            // This prevents the user from navigating back to the setup screens.
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

            startActivity(intent);
        });
    }
}
