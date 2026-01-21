package com.example.pregnancytracker.data.repositoryImp

import com.example.pregnancytracker.data.roomdatabase.VitalsModel
import com.example.pregnancytracker.domain.dao.VitalsDao

class VitalsRepository(private val dao: VitalsDao) {

    val allVitals=dao.getAllVitals()

    suspend fun insertVitals(data: VitalsModel){
        dao.saveVitals(data)
    }


}