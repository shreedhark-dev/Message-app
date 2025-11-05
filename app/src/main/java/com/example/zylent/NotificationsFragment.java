package com.example.zylent;

import android.app.Activity;
import android.content.Intent;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.PreferenceManager;

public class NotificationsFragment extends PreferenceFragmentCompat {

    private Preference ringtonePreference;
    private ActivityResultLauncher<Intent> ringtonePickerLauncher;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // This launcher handles the result from the ringtone picker activity
        ringtonePickerLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                        Uri uri = result.getData().getParcelableExtra(RingtoneManager.EXTRA_RINGTONE_PICKED_URI);
                        if (uri != null) {
                            // Save the chosen ringtone's URI string
                            PreferenceManager.getDefaultSharedPreferences(requireContext())
                                    .edit()
                                    .putString("notification_sound_pref", uri.toString())
                                    .apply();
                            // Update the summary to show the new ringtone name
                            updateRingtoneSummary(uri);
                        }
                    }
                });
    }

    @Override
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        setPreferencesFromResource(R.xml.notifications_preferences, rootKey);

        // Find the "Notification sound" preference
        ringtonePreference = findPreference("notification_sound_pref");

        if (ringtonePreference != null) {
            // Set the click listener to launch our picker
            ringtonePreference.setOnPreferenceClickListener(preference -> {
                Intent intent = new Intent(RingtoneManager.ACTION_RINGTONE_PICKER);
                intent.putExtra(RingtoneManager.EXTRA_RINGTONE_TYPE, RingtoneManager.TYPE_NOTIFICATION);
                intent.putExtra(RingtoneManager.EXTRA_RINGTONE_SHOW_DEFAULT, true);
                intent.putExtra(RingtoneManager.EXTRA_RINGTONE_SHOW_SILENT, true);
                intent.putExtra(RingtoneManager.EXTRA_RINGTONE_DEFAULT_URI, Settings.System.DEFAULT_NOTIFICATION_URI);

                // Get the currently saved ringtone to show it as selected in the picker
                String currentRingtone = getRingtonePreferenceValue();
                if (!TextUtils.isEmpty(currentRingtone)) {
                    intent.putExtra(RingtoneManager.EXTRA_RINGTONE_EXISTING_URI, Uri.parse(currentRingtone));
                }

                ringtonePickerLauncher.launch(intent);
                return true;
            });
        }

        // Handle the Android notification settings preference
        Preference androidSettingsPref = findPreference("android_notification_settings");
        if (androidSettingsPref != null) {
            androidSettingsPref.setOnPreferenceClickListener(preference -> {
                Intent intent = new Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS);
                intent.putExtra(Settings.EXTRA_APP_PACKAGE, requireActivity().getPackageName());
                startActivity(intent);
                return true;
            });
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        // Update the summary when the fragment is shown
        String ringtoneUriString = getRingtonePreferenceValue();
        if (!TextUtils.isEmpty(ringtoneUriString)) {
            updateRingtoneSummary(Uri.parse(ringtoneUriString));
        }
    }

    private String getRingtonePreferenceValue() {
        return PreferenceManager.getDefaultSharedPreferences(requireContext())
                .getString("notification_sound_pref", "");
    }

    private void updateRingtoneSummary(Uri uri) {
        if (ringtonePreference != null) {
            if (uri == null || uri.toString().isEmpty()) {
                ringtonePreference.setSummary("Silent");
                return;
            } else {
                Ringtone ringtone = RingtoneManager.getRingtone(getContext(), uri);
                if (ringtone != null) {
                    String name = ringtone.getTitle(getContext());
                    ringtonePreference.setSummary(name);
                } else {
                    ringtonePreference.setSummary(uri.toString());
                }
            }
        }
    }
}
