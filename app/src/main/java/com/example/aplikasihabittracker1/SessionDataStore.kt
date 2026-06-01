package com.example.aplikasihabittracker1

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore(name = "session")

object SessionKeys {
    val LOGGED_IN_USER = stringPreferencesKey("logged_in_user")
    val SELECTED_THEME = stringPreferencesKey("selected_theme")
}

class SessionDataStore(private val context: Context) {

    val loggedInUser: Flow<String?> = context.dataStore.data
        .map { it[SessionKeys.LOGGED_IN_USER] }

    val selectedTheme: Flow<String> = context.dataStore.data
        .map { it[SessionKeys.SELECTED_THEME] ?: "Default" }

    suspend fun saveUser(username: String) {
        context.dataStore.edit { it[SessionKeys.LOGGED_IN_USER] = username }
    }

    suspend fun saveTheme(theme: String) {
        context.dataStore.edit { it[SessionKeys.SELECTED_THEME] = theme }
    }

    suspend fun logout(context: Context) {
        context.dataStore.edit { it.remove(SessionKeys.LOGGED_IN_USER) }
    }
}