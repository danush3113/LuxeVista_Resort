package com.example.luxevistaresort.utils

import android.content.Context

class SessionManager(context: Context) {

    companion object {
        private const val PREF_NAME = "luxe_session"
        private const val KEY_USER_EMAIL = "user_email"
    }

    private val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    fun saveUser(email: String) {
        prefs.edit().putString(KEY_USER_EMAIL, email).apply()
    }

    fun getLoggedInUser(): String? {
        return prefs.getString(KEY_USER_EMAIL, null)
    }

    fun isLoggedIn(): Boolean {
        return getLoggedInUser() != null
    }

    fun logout() {
        prefs.edit().clear().apply()
    }
}
