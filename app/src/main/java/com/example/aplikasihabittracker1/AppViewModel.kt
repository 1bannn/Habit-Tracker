package com.example.aplikasihabittracker1

import android.app.Application
import androidx.compose.runtime.*
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.aplikasihabittracker1.database.NoteEntity
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class AppViewModel(application: Application) : AndroidViewModel(application) {
    private val repo = AppRepository(application)
    private val session = SessionDataStore(application)

    // ── Session ───────────────────────────────────────
    var loggedInUser by mutableStateOf<String?>(null)
        private set

    var selectedTheme by mutableStateOf("Default")

    init {
        // Load saved session on startup
        viewModelScope.launch {
            session.loggedInUser.collectLatest { user ->
                loggedInUser = user
            }
        }
        viewModelScope.launch {
            session.selectedTheme.collectLatest { theme ->
                selectedTheme = theme
                ThemeState.selectedTheme = theme
            }
        }
    }

    // ── Auth ──────────────────────────────────────────
    suspend fun signUp(username: String, email: String, password: String): Boolean {
        val success = repo.signUp(username, email, password)
        if (success) {
            session.saveUser(username)
            loggedInUser = username
        }
        return success
    }

    suspend fun login(username: String, password: String): Boolean {
        val success = repo.login(username, password)
        if (success) {
            session.saveUser(username)
            loggedInUser = username
        }
        return success
    }

    fun logout() {
        viewModelScope.launch {
            session.logout(getApplication())
            loggedInUser = null
        }
    }

    // ── Theme ─────────────────────────────────────────
    fun saveTheme(theme: String) {
        viewModelScope.launch {
            session.saveTheme(theme)
            selectedTheme = theme
            ThemeState.selectedTheme = theme
        }
    }

    // ── Notes ─────────────────────────────────────────
    var notes by mutableStateOf<List<NoteEntity>>(emptyList())
        private set

    fun loadNotes() {
        viewModelScope.launch {
            repo.getNotes(loggedInUser ?: return@launch).collectLatest {
                notes = it
            }
        }
    }

    fun addNote(title: String, description: String) {
        viewModelScope.launch {
            repo.addNote(loggedInUser ?: return@launch, title, description)
        }
    }

    fun deleteNote(note: NoteEntity) {
        viewModelScope.launch { repo.deleteNote(note) }
    }

    // ── Habit Checks ──────────────────────────────────
    val habitChecks = mutableStateMapOf<String, Boolean>()

    fun loadChecks(category: String, habits: List<HabitItem>) {
        viewModelScope.launch {
            habits.forEach { habit ->
                (0..6).forEach { day ->
                    val key = "${category}_${habit.title}_${day}"
                    habitChecks[key] = repo.isChecked(
                        loggedInUser ?: "", category, habit.title, day
                    )
                }
            }
        }
    }

    fun toggleCheck(category: String, title: String, day: Int) {
        viewModelScope.launch {
            repo.toggleCheck(
                loggedInUser ?: return@launch, category, title, day
            )
            val key = "${category}_${title}_${day}"
            habitChecks[key] = !(habitChecks[key] ?: false)
        }
    }
}