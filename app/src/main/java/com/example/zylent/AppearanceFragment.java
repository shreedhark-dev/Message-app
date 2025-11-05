package com.example.zylent;

import android.os.Bundle;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;

public class AppearanceFragment extends PreferenceFragmentCompat {

    @Override
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        setPreferencesFromResource(R.xml.appearance_preferences, rootKey);

        // Find the theme preference by its key
        ListPreference themePreference = findPreference("theme");

        if (themePreference != null) {
            // Set a listener that triggers when the preference value changes
            themePreference.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() {
                @Override
                public boolean onPreferenceChange(Preference preference, Object newValue) {
                    // The "newValue" is the value that was selected (e.g., "light", "dark")
                    String themeValue = (String) newValue;

                    // Call our ThemeManager to apply the new theme
                    ThemeManager.applyTheme(themeValue);

                    // Return true to update the state of the preference with the new value
                    return true;
                }
            });
        }
    }
}
    