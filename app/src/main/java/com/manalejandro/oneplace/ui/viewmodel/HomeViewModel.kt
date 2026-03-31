package com.manalejandro.oneplace.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.manalejandro.oneplace.data.repository.LocationRepository
import com.manalejandro.oneplace.utils.PreferencesManager
import com.manalejandro.oneplace.utils.SoundManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface HomeUiState {
    data object Idle : HomeUiState
    data object Loading : HomeUiState
    data class Success(val message: String) : HomeUiState
    data class Error(val message: String) : HomeUiState
}

class HomeViewModel(app: Application) : AndroidViewModel(app) {

    private val repository = LocationRepository(app)

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Idle)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    fun saveCurrentLocation(label: String) {
        viewModelScope.launch {
            _uiState.value = HomeUiState.Loading
            val result = repository.saveCurrentLocation(getApplication(), label)
            if (result.isSuccess) {
                if (PreferencesManager.isSoundEnabled(getApplication())) {
                    SoundManager.playSaveSound()
                }
                _uiState.value = HomeUiState.Success("Location saved!")
            } else {
                _uiState.value = HomeUiState.Error(
                    result.exceptionOrNull()?.message ?: "Unknown error"
                )
            }
        }
    }

    fun resetState() {
        _uiState.value = HomeUiState.Idle
    }
}

