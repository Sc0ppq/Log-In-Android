package com.example.projectxml


import android.content.Context
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.content.edit

object Prefs {
    // key names for SharedPreferences
    private const val PREFS_NAME = "app_prefs"
    private const val KEY_USERNAME = "username"
    private const val KEY_DARK_MODE = "dark_mode" // true = dark, false = light

    // obtain SharedPreferences instance
    private fun prefs(ctx: Context) =
        ctx.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun saveUsername(ctx: Context, username: String) {
        prefs(ctx).edit { putString(KEY_USERNAME, username) }
    }

    fun getUsername(ctx: Context): String? =
        prefs(ctx).getString(KEY_USERNAME, null)

    fun saveDarkMode(ctx: Context, enabled: Boolean) {
        prefs(ctx).edit { putBoolean(KEY_DARK_MODE, enabled) }
    }

    fun isDarkMode(ctx: Context): Boolean =
        prefs(ctx).getBoolean(KEY_DARK_MODE, false)

    // global method to apply the saved theme
    fun applySavedTheme(ctx: Context) {
        AppCompatDelegate.setDefaultNightMode(
            if (isDarkMode(ctx))
                AppCompatDelegate.MODE_NIGHT_YES
            else
                AppCompatDelegate.MODE_NIGHT_NO
        )
    }
}
