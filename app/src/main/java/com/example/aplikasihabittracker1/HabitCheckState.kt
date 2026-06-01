package com.example.aplikasihabittracker1

import androidx.compose.runtime.mutableStateMapOf

object HabitCheckState {
    // Key: "category_habitTitle_dayIndex" → Boolean
    val checkedDays = mutableStateMapOf<String, Boolean>()

    fun isChecked(category: String, title: String, day: Int): Boolean {
        return checkedDays["${category}_${title}_${day}"] ?: false
    }

    fun toggle(category: String, title: String, day: Int) {
        val key = "${category}_${title}_${day}"
        checkedDays[key] = !(checkedDays[key] ?: false)
    }
}