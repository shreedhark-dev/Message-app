package com.example.zylent;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

public class DeleteAccountActivity extends AppCompatActivity {

    private TextInputEditText editTextPhoneConfirm;
    private Button buttonDeleteAccount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete_account);

        // Add a back arrow to the ActionBar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Delete Account");
        }

        // Find the views
        editTextPhoneConfirm = findViewById(R.id.edit_text_phone_confirm);
        buttonDeleteAccount = findViewById(R.id.button_delete_account);

        // Set the click listener for the delete button
        buttonDeleteAccount.setOnClickListener(v -> {
            String phoneNumber = editTextPhoneConfirm.getText().toString().trim();

            if (TextUtils.isEmpty(phoneNumber)) {
                editTextPhoneConfirm.setError("Please confirm your phone number");
                return;
            }

            // In a real app, you would:
            // 1. Verify this phone number matches the user's actual number.
            // 2. Make a call to your backend server to delete all user data.
            // 3. Wipe all local data and navigate back to the welcome screen.

            Toast.makeText(this, "Account deletion initiated...", Toast.LENGTH_LONG).show();

            // For now, we'll just close the activity.
            finish();
        });

        // Handle window insets for edge-to-edge display
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            // Get the insets for the status bar and navigation bar
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());

            // Apply the insets as padding to the view
            v.setPadding(
                    v.getPaddingLeft() + systemBars.left,
                    v.getPaddingTop() + systemBars.top,
                    v.getPaddingRight() + systemBars.right,
                    v.getPaddingBottom() + systemBars.bottom // Adjust for bottom navigation bar as well
            );

            // Return the insets so other views can consume them
            return WindowInsetsCompat.CONSUMED;
        });

    }

    // Handle the action bar's back button press
    @Override
    public boolean onSupportNavigateUp() {
        finish(); // Go back to the previous screen
        return true;
    }
}
