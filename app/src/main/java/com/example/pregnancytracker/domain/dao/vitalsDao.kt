package com.example.pregnancytracker.domain.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

import com.example.pregnancytracker.data.roomdatabase.VitalsModel
import kotlinx.coroutines.flow.Flow
@Dao
interface VitalsDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveVitals(model: VitalsModel)

    @Query("SELECT * FROM vitals_table ORDER BY timestamp DESC")
    fun getAllVitals(): Flow<List<VitalsModel>>
}
