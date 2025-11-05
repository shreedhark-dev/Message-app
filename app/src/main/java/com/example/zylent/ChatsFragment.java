package com.example.zylent;

import android.os.Bundle;
import androidx.preference.PreferenceFragmentCompat;

public class ChatsFragment extends PreferenceFragmentCompat {

    @Override
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        setPreferencesFromResource(R.xml.chats_preferences, rootKey);

        // Listeners for these preferences can be added here later
    }
}
