package com.manalejandro.oneplace.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.manalejandro.oneplace.utils.PreferencesManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SettingsViewModel(app: Application) : AndroidViewModel(app) {

    private val _language = MutableStateFlow(PreferencesManager.getLanguage(app))
    val language: StateFlow<String> = _language.asStateFlow()

    private val _soundEnabled = MutableStateFlow(PreferencesManager.isSoundEnabled(app))
    val soundEnabled: StateFlow<Boolean> = _soundEnabled.asStateFlow()

    fun setLanguage(lang: String) {
        PreferencesManager.setLanguage(getApplication(), lang)
        _language.value = lang
    }

    fun setSoundEnabled(enabled: Boolean) {
        PreferencesManager.setSoundEnabled(getApplication(), enabled)
        _soundEnabled.value = enabled
    }
}

