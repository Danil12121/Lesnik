package com.example.lesnik

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import com.example.lesnik.features.DEMO_PROFILE_NAME

class SessionManager(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun isLoggedIn(): Boolean = prefs.getBoolean(KEY_IS_LOGGED_IN, false)

    fun profileName(): String = prefs.getString(KEY_PROFILE_NAME, null) ?: DEMO_PROFILE_NAME

    fun setLoggedIn(loggedIn: Boolean, name: String? = null) {
        prefs.edit {
            putBoolean(KEY_IS_LOGGED_IN, loggedIn)
            putString(KEY_PROFILE_NAME, name)
        }
    }

    companion object {
        private const val PREFS_NAME = "lesnik_prefs"
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
        private const val KEY_PROFILE_NAME = "profile_name"
    }
}
