package com.example.zylent;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

public class ChangeNumberActivity extends AppCompatActivity {

    private TextInputEditText editTextOldPhone;
    private TextInputEditText editTextNewPhone;
    private Button buttonNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_change_number);

        // Add a back arrow to the ActionBar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Change Number");
        }

        // Find the views
        editTextOldPhone = findViewById(R.id.edit_text_old_phone);
        editTextNewPhone = findViewById(R.id.edit_text_new_phone);
        buttonNext = findViewById(R.id.button_next);

        // Set the click listener for the "Next" button
        buttonNext.setOnClickListener(v -> {
            String oldPhone = editTextOldPhone.getText().toString().trim();
            String newPhone = editTextNewPhone.getText().toString().trim();

            // Simple validation
            if (TextUtils.isEmpty(oldPhone)) {
                editTextOldPhone.setError("Old phone number cannot be empty");
                return;
            }
            if (TextUtils.isEmpty(newPhone)) {
                editTextNewPhone.setError("New phone number cannot be empty");
                return;
            }

            // In a real app, you would now start the backend process
            // to verify the old number and send an OTP to the new one.
            Toast.makeText(this, "Proceeding to verify new number...", Toast.LENGTH_SHORT).show();

            // For now, we will just finish the activity.
            // TODO: Navigate to an OTP screen for the new number.
            finish();
        });

        // Handle window insets for edge-to-edge display
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, v.getPaddingBottom());
            return insets;
        });
    }

    // Handle the action bar's back button press
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
