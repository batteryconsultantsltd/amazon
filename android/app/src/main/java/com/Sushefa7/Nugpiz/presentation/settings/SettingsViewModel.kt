package com.Sushefa7.Nugpiz.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.Sushefa7.Nugpiz.domain.repository.ProgressRepository
import com.Sushefa7.Nugpiz.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class SettingsUiState(
    val zoneCodes: Boolean = true,
    val extendedShift: Boolean = false,
    val reducedMotion: Boolean = false,
    val confirmingReset: Boolean = false
)

class SettingsViewModel(
    private val settings: SettingsRepository,
    private val progress: ProgressRepository
) : ViewModel() {

    private val _state = MutableStateFlow(SettingsUiState())
    val state: StateFlow<SettingsUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            settings.settings.collect { options ->
                _state.value = _state.value.copy(
                    zoneCodes = options.zoneCodes,
                    extendedShift = options.extendedShift,
                    reducedMotion = options.reducedMotion
                )
            }
        }
    }

    fun toggleZoneCodes() {
        settings.setZoneCodes(!_state.value.zoneCodes)
    }

    fun setExtendedShift(extended: Boolean) {
        settings.setExtendedShift(extended)
    }

    fun toggleReducedMotion() {
        settings.setReducedMotion(!_state.value.reducedMotion)
    }

    fun askReset() {
        _state.value = _state.value.copy(confirmingReset = true)
    }

    fun dismissReset() {
        _state.value = _state.value.copy(confirmingReset = false)
    }

    fun confirmReset() {
        progress.reset()
        _state.value = _state.value.copy(confirmingReset = false)
    }
}
