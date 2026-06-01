package com.example.aplikasihabittracker1.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "habit_checks")
data class HabitCheckEntity(
    @PrimaryKey
    val key: String,
    val isChecked: Boolean
)