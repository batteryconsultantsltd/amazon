package com.Sushefa7.Nugpiz.data.repository

import com.Sushefa7.Nugpiz.data.local.PreferencesStore
import com.Sushefa7.Nugpiz.domain.model.GameSettings
import com.Sushefa7.Nugpiz.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SettingsRepositoryImpl(
    private val store: PreferencesStore
) : SettingsRepository {

    private val state = MutableStateFlow(
        GameSettings(
            zoneCodes = store.bool(PreferencesStore.KEY_ZONE_CODES, true),
            extendedShift = store.bool(PreferencesStore.KEY_EXTENDED_SHIFT, false),
            reducedMotion = store.bool(PreferencesStore.KEY_REDUCED_MOTION, false)
        )
    )

    override val settings: StateFlow<GameSettings> = state.asStateFlow()

    override fun setZoneCodes(enabled: Boolean) {
        store.putBool(PreferencesStore.KEY_ZONE_CODES, enabled)
        state.value = state.value.copy(zoneCodes = enabled)
    }

    override fun setExtendedShift(enabled: Boolean) {
        store.putBool(PreferencesStore.KEY_EXTENDED_SHIFT, enabled)
        state.value = state.value.copy(extendedShift = enabled)
    }

    override fun setReducedMotion(enabled: Boolean) {
        store.putBool(PreferencesStore.KEY_REDUCED_MOTION, enabled)
        state.value = state.value.copy(reducedMotion = enabled)
    }
}
