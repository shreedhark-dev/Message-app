package com.example.zylent;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class PhoneAuthActivity extends AppCompatActivity {

    private static final String TAG = "PhoneAuthActivity";

    // UI State enum
    private enum State {
        PHONE_ENTRY,
        OTP_VERIFICATION
    }
    private State currentState = State.PHONE_ENTRY;

    // UI Views
    private EditText countryCodeInput, phoneNumberInput, otpInput;
    private FloatingActionButton nextFab;
    private ProgressBar progressBar;
    private TextView title, subtitle;

    private String fullPhoneNumber;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_phone_auth);

        // Initialize views
        countryCodeInput = findViewById(R.id.country_code_input);
        phoneNumberInput = findViewById(R.id.phone_number_input);
        otpInput = findViewById(R.id.otp_input);
        nextFab = findViewById(R.id.next_fab);
        progressBar = findViewById(R.id.progress_bar);
        title = findViewById(R.id.phone_auth_title);
        subtitle = findViewById(R.id.phone_auth_subtitle);

        nextFab.setOnClickListener(v -> {
            if (currentState == State.PHONE_ENTRY) {
                handlePhoneNumberEntry();
            } else {
                handleOtpVerification();
            }
        });
    }

    private void handlePhoneNumberEntry() {
        String countryCode = countryCodeInput.getText().toString().trim();
        String phoneNumber = phoneNumberInput.getText().toString().trim();

        if (phoneNumber.isEmpty() || phoneNumber.length() < 10) {
            phoneNumberInput.setError("A valid phone number is required");
            phoneNumberInput.requestFocus();
            return;
        }

        fullPhoneNumber = countryCode + phoneNumber;
        showLoading(true);

        // --- SERVER SIMULATION ---
        // In a real app, you would send 'fullPhoneNumber' to your server here.
        // Your server would use an SMS gateway (like Twilio, Vonage, etc.) to send the OTP.
        Log.d(TAG, "Requesting OTP for: " + fullPhoneNumber);
        // For simulation, we'll just pretend it was successful after a delay.
        new android.os.Handler().postDelayed(() -> {
            showLoading(false);
            Toast.makeText(this, "OTP sent to " + fullPhoneNumber, Toast.LENGTH_SHORT).show();
            updateUiForOtp();
        }, 1500); // Simulate a 1.5-second network call
        // --- END SIMULATION ---
    }

    private void handleOtpVerification() {
        String otp = otpInput.getText().toString().trim();

        if (otp.isEmpty() || otp.length() < 6) {
            otpInput.setError("6-digit code is required");
            otpInput.requestFocus();
            return;
        }

        showLoading(true);

        // --- SERVER SIMULATION ---
        // In a real app, you'd send the 'fullPhoneNumber' and 'otp' to your server for verification.
        // The server would respond with success/failure and an auth token (JWT).
        Log.d(TAG, "Verifying OTP: " + otp);
        // For simulation, we'll assume '123456' is the correct OTP.
        new android.os.Handler().postDelayed(() -> {
            showLoading(false);
            if (otp.equals("123456")) {
                Log.d(TAG, "OTP verification successful!");
                // On success, navigate to the next step: Profile setup.
                // We will create this activity in the next step.
                Intent intent = new Intent(this, SetupProfileActivity.class);
                startActivity(intent);
                finish();
            } else {
                Log.w(TAG, "OTP verification failed.");
                Toast.makeText(this, "Incorrect code. Please try again.", Toast.LENGTH_LONG).show();
                otpInput.setError("Incorrect code");
            }
        }, 1500); // Simulate a 1.5-second network call
        // --- END SIMULATION ---
    }

    private void updateUiForOtp() {
        currentState = State.OTP_VERIFICATION;

        // Update titles
        title.setText("Verification Code");
        subtitle.setText("Enter the code we sent to " + fullPhoneNumber);

        // Change view visibility
        countryCodeInput.setVisibility(View.GONE);
        phoneNumberInput.setVisibility(View.GONE);
        otpInput.setVisibility(View.VISIBLE);
        otpInput.requestFocus();
    }

    private void showLoading(boolean isLoading) {
        if (isLoading) {
            progressBar.setVisibility(View.VISIBLE);
            nextFab.setEnabled(false);
        } else {
            progressBar.setVisibility(View.GONE);
            nextFab.setEnabled(true);
        }
    }

    @Override
    public void onBackPressed() {
        // If the user is on the OTP screen, allow them to go back to the phone entry screen
        if (currentState == State.OTP_VERIFICATION) {
            currentState = State.PHONE_ENTRY;

            title.setText("Enter your phone number");
            subtitle.setText("You will receive a verification code. Carrier rates may apply.");

            otpInput.setVisibility(View.GONE);
            countryCodeInput.setVisibility(View.VISIBLE);

            phoneNumberInput.setVisibility(View.VISIBLE);
        } else {
            super.onBackPressed();
        }
    }
}
