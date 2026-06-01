package com.example.aplikasihabittracker1.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface HabitCheckDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun setCheck(check: HabitCheckEntity)

    @Query("SELECT * FROM habit_checks WHERE `key` = :key LIMIT 1")
    suspend fun getCheck(key: String): HabitCheckEntity?
}