package com.Sushefa7.Nugpiz.domain.repository

import com.Sushefa7.Nugpiz.domain.model.GameSettings
import kotlinx.coroutines.flow.StateFlow

interface SettingsRepository {
    val settings: StateFlow<GameSettings>

    fun setZoneCodes(enabled: Boolean)

    fun setExtendedShift(enabled: Boolean)

    fun setReducedMotion(enabled: Boolean)
}
