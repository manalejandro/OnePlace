package com.manalejandro.oneplace.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.manalejandro.oneplace.data.local.entity.SavedLocation
import com.manalejandro.oneplace.data.repository.LocationRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HistoryViewModel(app: Application) : AndroidViewModel(app) {

    private val repository = LocationRepository(app)

    val locations: StateFlow<List<SavedLocation>> = repository.getAllLocations()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun deleteLocation(id: Long) {
        viewModelScope.launch { repository.deleteLocation(id) }
    }

    suspend fun getById(id: Long): SavedLocation? = repository.getById(id)
}

