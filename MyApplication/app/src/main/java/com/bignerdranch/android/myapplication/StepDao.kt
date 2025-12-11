package com.bignerdranch.android.myapplication

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface StepDao {
    @Query("SELECT * FROM steps ORDER BY id DESC")
    fun getAll(): List<StepRecord>

    @Insert
    fun insert(record: StepRecord)

    @Query("DELETE FROM steps WHERE id = :id")
    fun deleteById(id: Int)

    @Query("SELECT * FROM steps WHERE id = (SELECT MAX(id) FROM steps)")
    fun getLast(): StepRecord?
}