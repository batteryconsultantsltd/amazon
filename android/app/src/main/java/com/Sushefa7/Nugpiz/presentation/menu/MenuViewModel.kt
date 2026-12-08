package com.Sushefa7.Nugpiz.presentation.menu

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.Sushefa7.Nugpiz.core.config.GameConfig
import com.Sushefa7.Nugpiz.domain.model.PlayerProfile
import com.Sushefa7.Nugpiz.domain.repository.CatalogRepository
import com.Sushefa7.Nugpiz.domain.repository.ProgressRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MenuViewModel(
    private val progress: ProgressRepository,
    private val catalog: CatalogRepository
) : ViewModel() {

    private val _state = MutableStateFlow(MenuUiState())
    val state: StateFlow<MenuUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            progress.profile.collect { profile -> _state.value = map(profile) }
        }
    }

    fun stageToPlay(): Int = _state.value.highestStage.coerceIn(1, GameConfig.TOTAL_STAGES)

    private fun map(profile: PlayerProfile): MenuUiState {
        var ready = 0
        var active = 0
        catalog.missions.forEach { mission ->
            if (mission.id in profile.missionsClaimed) return@forEach
            val done = profile.progressOf(mission.id)
            if (done >= mission.target) ready++ else active++
        }
        return MenuUiState(
            bestScore = profile.bestScore,
            highestStage = profile.highestStage,
            totalStages = GameConfig.TOTAL_STAGES,
            lastRating = profile.lastRating,
            coins = profile.coins,
            stickersOwned = profile.stickers.size,
            stickersTotal = catalog.stickers.size,
            missionsReady = ready,
            missionsActive = active,
            hasProgress = profile.hasProgress
        )
    }
}
