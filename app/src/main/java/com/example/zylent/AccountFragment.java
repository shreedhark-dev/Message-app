package com.example.zylent;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;

import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.SwitchPreferenceCompat;


public class AccountFragment extends PreferenceFragmentCompat {

    // Define keys for SharedPreferences
    private static final String PREFS_NAME = "ZylentAppPrefs";
    private static final String KEY_REG_LOCK_ENABLED = "registrationLockEnabled";
    private static final String KEY_REG_LOCK_PIN = "registrationLockPin";


    private SharedPreferences sharedPreferences;

    @Override
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        setPreferencesFromResource(R.xml.account_preferences, rootKey);

        sharedPreferences = requireActivity().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        // --- Find all the preferences by their keys ---
        SwitchPreferenceCompat registrationLockSwitch = findPreference("registration_lock");
        Preference changePinPref = findPreference("change_pin");
        SwitchPreferenceCompat pinRemindersSwitch = findPreference("pin_reminders");
        Preference advancedPinSettingsPref = findPreference("advanced_pin_settings");
        Preference transferAccountPref = findPreference("transfer_account");
        Preference deleteAccountPref = findPreference("delete_account");
        Preference changeNumberPref = findPreference("change_number");



        // --- Logic for the Registration Lock Switch ---
        if (registrationLockSwitch != null) {
            registrationLockSwitch.setOnPreferenceChangeListener((preference, newValue) -> {
                boolean isEnabled = (boolean) newValue;
                if (isEnabled) {
                    // User is turning ON the lock, launch activity to create a PIN.
                    startActivity(new Intent(requireActivity(), RegistrationLockActivity.class));
                    // Return false: The switch state will be updated in onResume after PIN creation.
                    return false;
                } else {
                    // User is turning OFF the lock.
                    // For now, just disable it. A real app would ask for the PIN first.
                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    editor.putBoolean(KEY_REG_LOCK_ENABLED, false);
                    editor.remove(KEY_REG_LOCK_PIN);
                    editor.apply();

                    Toast.makeText(getContext(), "Registration Lock Disabled", Toast.LENGTH_SHORT).show();
                    updateUIVisibility(); // Update the UI to hide PIN options
                    return true; // Allow the switch to turn off.
                }
            });
        }

        // --- Logic for PIN-related buttons ---
        if (changePinPref != null) {
            changePinPref.setOnPreferenceClickListener(preference -> {
                // This opens the same activity, which could be made "smart" in the future
                startActivity(new Intent(requireActivity(), RegistrationLockActivity.class));
                return true;
            });
        }

        // --- Placeholder Listeners for New Features ---
        if (pinRemindersSwitch != null) {
            // Just saving the state for now, no other action needed.
            pinRemindersSwitch.setOnPreferenceChangeListener((p, newValue) -> {
                // You could save this preference if you were to build the reminder logic.
                return true;
            });
        }

        if (advancedPinSettingsPref != null) {
            advancedPinSettingsPref.setOnPreferenceClickListener(p -> {
                Toast.makeText(getContext(), "Advanced settings not implemented yet.", Toast.LENGTH_SHORT).show();
                return true;
            });
        }

        if (transferAccountPref != null) {
            transferAccountPref.setOnPreferenceClickListener(p -> {
                Toast.makeText(getContext(), "Account transfer not implemented yet.", Toast.LENGTH_SHORT).show();
                return true;
            });
        }

        if (deleteAccountPref != null) {
            deleteAccountPref.setOnPreferenceClickListener(p -> {
                Toast.makeText(getContext(), "Delete account not implemented yet.", Toast.LENGTH_SHORT).show();
                return true;
            });
        }

        if (changeNumberPref != null) {
            changeNumberPref.setOnPreferenceClickListener(p -> {
                startActivity(new Intent(requireActivity(), ChangeNumberActivity.class));
                return true;
            });
        }

        if (deleteAccountPref != null) {
            // This used to show a Toast. Now it launches the real activity.
            deleteAccountPref.setOnPreferenceClickListener(p -> {
                startActivity(new Intent(requireActivity(), DeleteAccountActivity.class));
                return true;
            });
        }


        if (transferAccountPref != null) {
            // This used to show a Toast. Now it launches the real activity.
            transferAccountPref.setOnPreferenceClickListener(p -> {
                startActivity(new Intent(requireActivity(), TransferAccountActivity.class));
                return true;
            });
        }

        if (pinRemindersSwitch != null) {
            pinRemindersSwitch.setOnPreferenceChangeListener((preference, newValue) -> {
                boolean isEnabled = (boolean) newValue;

                // A Toast to confirm the action
                Toast.makeText(requireContext(), "PIN Reminders " + (isEnabled ? "Enabled" : "Disabled"), Toast.LENGTH_SHORT).show();

                // ✅ USE THE CORRECT LOG CLASS: android.util.Log
                android.util.Log.d("AccountFragment", "PIN Reminders setting changed to: " + isEnabled);

                // In a real app, you might reset reminder counters here.
                // We will add this logic later.

                return true; // Return true to allow the preference to save its new state
            });
        }

    }

    @Override
    public void onResume() {
        super.onResume();
        // onResume is the perfect place to update the UI every time the user returns to the screen.
        updateUIVisibility();
    }

    private void updateUIVisibility() {
        // Check the current state of the registration lock
        boolean isLockEnabled = sharedPreferences.getBoolean(KEY_REG_LOCK_ENABLED, false);

        // Find all the preferences again
        SwitchPreferenceCompat registrationLockSwitch = findPreference("registration_lock");
        Preference changePinPref = findPreference("change_pin");
        SwitchPreferenceCompat pinRemindersSwitch = findPreference("pin_reminders");
        Preference advancedPinSettingsPref = findPreference("advanced_pin_settings");

        // Set the switch to the correct state (on/off)
        if (registrationLockSwitch != null) {
            registrationLockSwitch.setChecked(isLockEnabled);
        }

        // All other PIN-related options should only be visible if the lock is enabled.
        if (changePinPref != null) {
            changePinPref.setVisible(isLockEnabled);
        }
        if (pinRemindersSwitch != null) {
            pinRemindersSwitch.setVisible(isLockEnabled);
        }
        if (advancedPinSettingsPref != null) {
            advancedPinSettingsPref.setVisible(isLockEnabled);
        }
    }
}
