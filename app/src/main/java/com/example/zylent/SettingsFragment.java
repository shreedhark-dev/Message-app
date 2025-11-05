package com.example.zylent;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;

public class SettingsFragment extends PreferenceFragmentCompat {

    @Override
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        setPreferencesFromResource(R.xml.root_preferences, rootKey);

        // --- Find all the preference items by their keys ---
        Preference profileHeader = findPreference("profile_header");
        Preference accountPref = findPreference("account");
        Preference appearancePref = findPreference("appearance");
        Preference chatsPref = findPreference("chats");
        Preference notificationsPref = findPreference("notifications");
        Preference privacyPref = findPreference("privacy");


        // ... find other preferences as you build them ...

        // --- Set click listeners ---

        if (profileHeader != null) {
            profileHeader.setOnPreferenceClickListener(preference -> {
                // Launch the ProfileActivity we already built
                startActivity(new Intent(getActivity(), ProfileActivity.class));
                return true;
            });
        }

        if (accountPref != null) {
            accountPref.setOnPreferenceClickListener(preference -> {
                // ✅ UPDATED: Launch AccountActivity instead of showing a Toast
                Intent intent = new Intent(getActivity(), AccountActivity.class);
                startActivity(intent);
                return true;
            });
        }

        if (appearancePref != null) {
            appearancePref.setOnPreferenceClickListener(preference -> {
                // ✅ LAUNCH AppearanceActivity instead of showing a Toast
                Intent intent = new Intent(getActivity(), AppearanceActivity.class);
                startActivity(intent);
                return true;
            });
        }

        if (chatsPref != null) {
            chatsPref.setOnPreferenceClickListener(preference -> {
                // ✅ LAUNCH ChatsActivity instead of showing a Toast
                Intent intent = new Intent(getActivity(), ChatsActivity.class);
                startActivity(intent);
                return true;
            });
        }

        if (notificationsPref != null) {
            notificationsPref.setOnPreferenceClickListener(preference -> {
                // ✅ LAUNCH NotificationsActivity instead of showing a Toast
                Intent intent = new Intent(getActivity(), NotificationsActivity.class);
                startActivity(intent);
                return true;
            });
        }

        Preference dataStoragePref = findPreference("storage");
        if (dataStoragePref != null) {
            dataStoragePref.setOnPreferenceClickListener(preference -> {
                startActivity(new Intent(requireActivity(), DataStorageActivity.class));
                return true;
            });
        }

        privacyPref = findPreference("privacy");
        if (privacyPref != null) {
            privacyPref.setOnPreferenceClickListener(preference -> {
                startActivity(new Intent(requireActivity(), PrivacyActivity.class));
                return true;
            });
        }

        Preference regLockPref = findPreference("registration_lock");
        if (regLockPref != null) {
            regLockPref.setOnPreferenceClickListener(preference -> {
                startActivity(new Intent(requireActivity(), RegistrationLockActivity.class));
                return true;
            });
        }
        // ✅ END: ADDED LISTENER
    }
}
