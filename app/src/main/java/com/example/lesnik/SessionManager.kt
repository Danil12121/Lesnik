package com.example.lesnik

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

class SessionManager(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun isLoggedIn(): Boolean = prefs.getBoolean(KEY_IS_LOGGED_IN, false)

    fun setLoggedIn(loggedIn: Boolean) {
        prefs.edit { putBoolean(KEY_IS_LOGGED_IN, loggedIn) }
    }

    companion object {
        private const val PREFS_NAME = "lesnik_prefs"
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
    }
}