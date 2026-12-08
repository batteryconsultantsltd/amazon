package com.Sushefa7.Nugpiz.presentation.gameover

import androidx.lifecycle.ViewModel
import com.Sushefa7.Nugpiz.domain.model.MissionId
import com.Sushefa7.Nugpiz.domain.model.StageResult
import com.Sushefa7.Nugpiz.domain.repository.CatalogRepository
import com.Sushefa7.Nugpiz.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class GameOverViewModel(
    catalog: CatalogRepository,
    settings: SettingsRepository,
    result: StageResult?,
    newStickers: Int
) : ViewModel() {

    private val _state = MutableStateFlow(
        map(catalog, result, newStickers, settings.settings.value.reducedMotion)
    )
    val state: StateFlow<GameOverUiState> = _state.asStateFlow()

    private fun map(
        catalog: CatalogRepository,
        result: StageResult?,
        newStickers: Int,
        reducedMotion: Boolean
    ): GameOverUiState {
        if (result == null) return GameOverUiState(reducedMotion = reducedMotion)
        val advanced: MissionId?
        val delta: Int
        when {
            result.cleared && result.misroutes == 0 -> {
                advanced = MissionId.CLEAN_SHIFTS
                delta = 1
            }

            result.parcels > 0 -> {
                advanced = MissionId.DISPATCH_PARCELS
                delta = result.parcels
            }

            result.bestStreak >= 4 -> {
                advanced = MissionId.REACH_STREAK
                delta = 1
            }

            else -> {
                advanced = null
                delta = 0
            }
        }
        val known = catalog.missions.any { it.id == advanced }
        return GameOverUiState(
            stageIndex = result.stageIndex,
            outcome = result.outcome,
            score = result.score,
            parcels = result.parcels,
            bestStreak = result.bestStreak,
            coins = result.coins,
            rating = result.rating,
            stars = result.stars,
            quotaDone = result.quotaDone,
            quotaTarget = result.quotaTarget,
            cleared = result.cleared,
            usedOvertime = result.usedOvertime,
            newStickers = newStickers,
            missionAdvanced = if (known) advanced else null,
            missionDelta = delta,
            reducedMotion = reducedMotion
        )
    }
}
