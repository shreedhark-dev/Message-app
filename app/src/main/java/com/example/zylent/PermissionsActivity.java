package com.example.zylent;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.List;

public class PermissionsActivity extends AppCompatActivity {

    // A queue to manage our permission requests
    private final List<String> permissionsToRequest = new ArrayList<>();
    private int currentPermissionIndex = 0;

    private ActivityResultLauncher<String> requestPermissionLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_permissions);

        setupPermissionViews();
        buildPermissionList();

        // The modern way to handle permission results
        requestPermissionLauncher = registerForActivityResult(
                new ActivityResultContracts.RequestPermission(),
                isGranted -> {
                    // This callback is triggered after the user responds to a permission dialog.
                    // We move to the next permission in the queue regardless of their answer.
                    requestNextPermission();
                }
        );

        Button nextButton = findViewById(R.id.next_button);
        nextButton.setOnClickListener(v -> {
            // ✅ FIX: Start the permission request sequence from the beginning.
            currentPermissionIndex = 0;
            requestNextPermission();
        });

        Button notNowButton = findViewById(R.id.not_now_button);
        notNowButton.setOnClickListener(v -> navigateToNextScreen());
    }

    private void buildPermissionList() {
        // For POST_NOTIFICATIONS, only add it to the list on Android 13 (API 33) or higher.
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            permissionsToRequest.add(Manifest.permission.POST_NOTIFICATIONS);
        }
        permissionsToRequest.add(Manifest.permission.READ_CONTACTS);
        permissionsToRequest.add(Manifest.permission.CALL_PHONE);
    }

    private void requestNextPermission() {
        if (currentPermissionIndex < permissionsToRequest.size()) {
            String permission = permissionsToRequest.get(currentPermissionIndex);
            currentPermissionIndex++;

            if (ContextCompat.checkSelfPermission(this, permission) == PackageManager.PERMISSION_GRANTED) {
                // If we already have the permission, just skip to the next one
                requestNextPermission();
            } else {
                // Otherwise, launch the system dialog to ask the user
                requestPermissionLauncher.launch(permission);
            }
        } else {
            // We've gone through all permissions, move to the next screen.
            navigateToNextScreen();
        }
    }

    private void navigateToNextScreen() {
        // The next step in the flow is phone number registration.
        // We will create this activity in the next step.
        Intent intent = new Intent(this, PhoneAuthActivity.class);
        startActivity(intent);
        finish(); // Finish this activity so the user can't go back to it
    }

    private void setupPermissionViews() {
        // You can get free, high-quality icons from sites like materialdesignicons.com
        // and add them to your res/drawable folder.

        // Setup Notifications Item
        View notificationItem = findViewById(R.id.permission_notifications);
        ((ImageView)notificationItem.findViewById(R.id.permission_icon)).setImageResource(R.drawable.ic_notifications); // Create this drawable
        ((TextView)notificationItem.findViewById(R.id.permission_title)).setText("Notifications");
        ((TextView)notificationItem.findViewById(R.id.permission_description)).setText("Get notified when new messages arrive.");
        // Hide it on older Android versions that don't need this permission
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
            notificationItem.setVisibility(View.GONE);
        }

        // Setup Contacts Item
        View contactsItem = findViewById(R.id.permission_contacts);
        ((ImageView)contactsItem.findViewById(R.id.permission_icon)).setImageResource(R.drawable.ic_contacts); // Create this drawable
        ((TextView)contactsItem.findViewById(R.id.permission_title)).setText("Contacts");
        ((TextView)contactsItem.findViewById(R.id.permission_description)).setText("Find people you know. Your contacts are encrypted and not visible to the Zylent service.");

        // Setup Phone Calls Item
        View phoneItem = findViewById(R.id.permission_phone);
        ((ImageView)phoneItem.findViewById(R.id.permission_icon)).setImageResource(R.drawable.ic_phone); // Create this drawable
        ((TextView)phoneItem.findViewById(R.id.permission_title)).setText("Phone calls");
        ((TextView)phoneItem.findViewById(R.id.permission_description)).setText("Make registering easier and enable additional calling features.");
    }
}
