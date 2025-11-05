package com.example.zylent;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class RegistrationLockActivity extends AppCompatActivity {

    // Define keys for SharedPreferences
    private static final String PREFS_NAME = "ZylentAppPrefs";
    private static final String KEY_REG_LOCK_ENABLED = "registrationLockEnabled";
    private static final String KEY_REG_LOCK_PIN = "registrationLockPin";

    private SharedPreferences sharedPreferences;

    // UI elements for both layouts
    private TextView textViewTitle, textViewDescription;

    // PIN Creation Views
    private LinearLayout layoutPinCreation;
    private TextInputEditText editTextCreatePin;
    private TextInputEditText editTextConfirmPin;
    private Button buttonSavePin;

    // PIN Management Views
    private LinearLayout layoutPinManagement;
    private TextInputEditText editTextEnterPin;
    private Button buttonDisableLock;
    private Button buttonChangePin;

    private boolean isPinSet = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration_lock);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Registration Lock");
        }

        sharedPreferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        // Find all views
        findViews();

        // Check if a PIN is already set
        isPinSet = sharedPreferences.getString(KEY_REG_LOCK_PIN, null) != null;

        // Setup the UI based on whether a PIN exists
        setupInitialUI();

        // Set listeners for the buttons
        setupClickListeners();
    }

    private void findViews() {
        textViewTitle = findViewById(R.id.text_view_title);
        textViewDescription = findViewById(R.id.text_view_description);

        // Creation layout
        layoutPinCreation = findViewById(R.id.layout_pin_creation);
        editTextCreatePin = findViewById(R.id.edit_text_create_pin);
        editTextConfirmPin = findViewById(R.id.edit_text_confirm_pin);
        buttonSavePin = findViewById(R.id.button_save_pin);

        // Management layout
        layoutPinManagement = findViewById(R.id.layout_pin_management);
        editTextEnterPin = findViewById(R.id.edit_text_enter_pin);
        buttonDisableLock = findViewById(R.id.button_disable_lock);
        buttonChangePin = findViewById(R.id.button_change_pin);
    }

    private void setupInitialUI() {
        if (isPinSet) {
            // A PIN exists, so show the management UI
            textViewTitle.setText("Manage PIN");
            textViewDescription.setText("Enter your PIN to change or disable it.");
            layoutPinCreation.setVisibility(View.GONE);
            layoutPinManagement.setVisibility(View.VISIBLE);
        } else {
            // No PIN exists, show the creation UI
            textViewTitle.setText("Create a PIN");
            textViewDescription.setText("Create a 6-digit PIN that you will need when registering your phone number again.");
            layoutPinCreation.setVisibility(View.VISIBLE);
            layoutPinManagement.setVisibility(View.GONE);
        }
    }

    private void setupClickListeners() {
        // Listener for the "Save" button (in creation mode)
        buttonSavePin.setOnClickListener(v -> createAndSavePin());

        // Listeners for "Disable" and "Change" buttons (in management mode)
        buttonDisableLock.setOnClickListener(v -> processDisableAction());
        buttonChangePin.setOnClickListener(v -> processChangePinAction());
    }

    private void createAndSavePin() {
        String pin = editTextCreatePin.getText().toString();
        String confirmPin = editTextConfirmPin.getText().toString();

        if (pin.length() != 6) {
            editTextCreatePin.setError("PIN must be 6 digits");
            return;
        }
        if (!pin.equals(confirmPin)) {
            editTextConfirmPin.setError("PINs do not match");
            return;
        }

        // Save the new PIN
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(KEY_REG_LOCK_ENABLED, true);
        editor.putString(KEY_REG_LOCK_PIN, pin); // In production, HASH this PIN!
        editor.apply();

        Toast.makeText(this, "Registration Lock enabled", Toast.LENGTH_SHORT).show();
        finish(); // Close activity and go back to the account screen
    }

    private boolean verifyCurrentPin() {
        String enteredPin = editTextEnterPin.getText().toString();
        String savedPin = sharedPreferences.getString(KEY_REG_LOCK_PIN, "");

        if (enteredPin.equals(savedPin)) {
            return true;
        } else {
            editTextEnterPin.setError("Incorrect PIN");
            return false;
        }
    }

    private void processDisableAction() {
        if (verifyCurrentPin()) {
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putBoolean(KEY_REG_LOCK_ENABLED, false);
            editor.remove(KEY_REG_LOCK_PIN);
            editor.apply();

            Toast.makeText(this, "Registration Lock disabled", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private void processChangePinAction() {
        if (verifyCurrentPin()) {
            // If PIN is correct, switch back to the creation UI to set a new one
            isPinSet = false; // Temporarily act as if no PIN is set
            setupInitialUI();
            textViewTitle.setText("Create your new PIN");
            textViewDescription.setText("Your old PIN was verified. Please enter a new one.");
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
