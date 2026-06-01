package com.example.aplikasihabittracker1

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

object ThemeState {
    var selectedTheme by mutableStateOf("Default") // ← changed from "Pita"
}