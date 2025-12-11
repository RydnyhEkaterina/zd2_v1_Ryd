package com.bignerdranch.android.myapplication

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "steps")
data class StepRecord(
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,
    var date: String = "",
    var steps: Int = 0,
    var distance: Int = 0
)