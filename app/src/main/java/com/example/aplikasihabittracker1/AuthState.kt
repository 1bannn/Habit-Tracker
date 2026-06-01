package com.example.aplikasihabittracker1

import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

object AuthState {
    // Stores username -> password
    val users = mutableStateMapOf<String, String>()

    var loggedInUser by mutableStateOf<String?>(null)

    fun signUp(username: String, password: String): Boolean {
        if (username.isBlank() || password.isBlank()) return false
        if (users.containsKey(username)) return false // already exists
        users[username] = password
        loggedInUser = username
        return true
    }

    fun login(username: String, password: String): Boolean {
        return if (users[username] == password) {
            loggedInUser = username
            true
        } else false
    }

    fun logout() {
        loggedInUser = null
    }
}