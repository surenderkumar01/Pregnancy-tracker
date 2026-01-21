package com.example.pregnancytracker.presentaion.viewModel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.pregnancytracker.data.roomdatabase.VitalsModel
import com.example.pregnancytracker.data.repositoryImp.VitalsRepository

import kotlinx.coroutines.launch
class VitalsViewModel(
    private val repository: VitalsRepository
) : ViewModel() {

    val state = repository.allVitals

    fun saveVitals(model: VitalsModel) {
        viewModelScope.launch {
            repository.insertVitals(model)
        }
    }
}
class VitalsViewModelFactory(
    private val repository: VitalsRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(VitalsViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return VitalsViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
