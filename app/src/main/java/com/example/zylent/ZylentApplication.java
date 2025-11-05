package com.example.zylent;

import android.app.Application;
import android.content.SharedPreferences;
import androidx.preference.PreferenceManager;

public class ZylentApplication extends Application {@Override
public void onCreate() {
    super.onCreate();

    // Get the default SharedPreferences for the app
    SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(this);

    // Read the saved theme value. If it's not found, default to "system".
    String themeValue = sharedPreferences.getString("theme", "system");

    // Apply the saved theme at the very start of the app
    ThemeManager.applyTheme(themeValue);
}
}
