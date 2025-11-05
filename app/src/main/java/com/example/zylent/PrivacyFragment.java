package com.example.zylent;

import android.os.Bundle;
import androidx.preference.PreferenceFragmentCompat;

public class PrivacyFragment extends PreferenceFragmentCompat {

    @Override
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        setPreferencesFromResource(R.xml.privacy_preferences, rootKey);

        // TODO: Add logic for ListPreferences summaries and "Blocked contacts" click listener
    }
}
