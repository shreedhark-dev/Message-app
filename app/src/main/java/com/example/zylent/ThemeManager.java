package com.example.zylent;

import androidx.appcompat.app.AppCompatDelegate;

public class ThemeManager {

    // A public static method that can be called from anywhere in the app
    public static void applyTheme(String themeValue) {
        switch (themeValue) {
            case "light":
                // Set the app to always use Light theme
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
                break;
            case "dark":
                // Set the app to always use Dark theme
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
                break;
            default:
                // "system" or any other value
                // Set the app to follow the phone's system setting
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
                break;
        }
    }
}
    