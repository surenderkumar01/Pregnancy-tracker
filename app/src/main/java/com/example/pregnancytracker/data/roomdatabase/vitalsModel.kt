package com.example.pregnancytracker.data.roomdatabase

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName="vitals_table")
data class VitalsModel(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val Blood_Pressureval :String ="",
    val  Heart_Rate:String="",
    val  Weight:String="",
    val  Baby_Kicks_Count:String="",
    val timestamp: Long= System.currentTimeMillis()
)
