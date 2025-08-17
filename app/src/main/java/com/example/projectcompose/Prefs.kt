package com.example.projectcompose

import android.content.Context
import androidx.core.content.edit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

object Prefs {
    private const val PREFS_NAME = "app_prefs"
    private const val KEY_USERNAME = "username"
    private const val KEY_DARK_MODE = "dark_mode"

    // current state of dark mode
    private val _darkModeFlow = MutableStateFlow(false)
    val darkModeFlow: Flow<Boolean> = _darkModeFlow.asStateFlow()

    private fun prefs(ctx: Context) =
        ctx.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun saveUsername(ctx: Context, username: String) {
        prefs(ctx).edit { putString(KEY_USERNAME, username) }
    }

    fun getUsername(ctx: Context): String? =
        prefs(ctx).getString(KEY_USERNAME, null)

    fun saveDarkMode(ctx: Context, enabled: Boolean) {
        prefs(ctx).edit { putBoolean(KEY_DARK_MODE, enabled) }
        _darkModeFlow.value = enabled // update the flow
    }

    fun isDarkMode(ctx: Context): Boolean =
        prefs(ctx).getBoolean(KEY_DARK_MODE, false)

    // called to apply the saved theme
    fun init(ctx: Context) {
        _darkModeFlow.value = isDarkMode(ctx)
    }
}
