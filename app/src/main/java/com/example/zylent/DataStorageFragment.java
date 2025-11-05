package com.example.zylent;

import android.os.Bundle;
import androidx.preference.PreferenceFragmentCompat;

public class DataStorageFragment extends PreferenceFragmentCompat {

    @Override
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        setPreferencesFromResource(R.xml.data_storage_preferences, rootKey);

        // We can add click listeners for "Manage storage" and "Clear cache" here later
    }
}
