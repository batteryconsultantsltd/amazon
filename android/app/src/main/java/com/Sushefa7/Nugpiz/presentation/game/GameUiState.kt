package com.Sushefa7.Nugpiz.presentation.game

import com.Sushefa7.Nugpiz.core.config.GameConfig
import com.Sushefa7.Nugpiz.domain.model.Board
import com.Sushefa7.Nugpiz.domain.model.Zone

enum class GamePhase {
    LOADING,
    IDLE,
    SELECTED,
    DISPATCHING,
    MISROUTE,
    FINISHED
}

data class BayState(
    val zone: Zone,
    val loaded: Int,
    val target: Int
)

data class GameUiState(
    val stageIndex: Int = 1,
    val seed: Long = 0L,
    val board: Board = Board.empty(GameConfig.COLS, GameConfig.ROWS),
    val selection: Set<Int> = emptySet(),
    val selectionZone: Zone? = null,
    val selectionPayout: Int = 0,
    val selectionLaneBonus: Boolean = false,
    val phase: GamePhase = GamePhase.LOADING,
    val score: Int = 0,
    val quotaDone: Int = 0,
    val quotaTarget: Int = 14,
    val streak: Int = 0,
    val bestStreak: Int = 0,
    val seals: Int = GameConfig.MAX_SEALS,
    val jams: Int = 0,
    val jamFlash: Boolean = false,
    val millisLeft: Long = GameConfig.SHIFT_MS_STANDARD,
    val overtime: Boolean = false,
    val paused: Boolean = false,
    val reshuffling: Boolean = false,
    val showCodes: Boolean = true,
    val reducedMotion: Boolean = false,
    val bays: List<BayState> = emptyList(),
    val shakeTick: Int = 0,
    val parcels: Int = 0
) {
    val busy: Boolean
        get() = phase == GamePhase.DISPATCHING ||
            phase == GamePhase.MISROUTE ||
            phase == GamePhase.LOADING ||
            phase == GamePhase.FINISHED ||
            reshuffling

    val armed: Boolean get() = phase == GamePhase.SELECTED && selection.size >= 2

    val quotaProgress: Float
        get() = if (quotaTarget <= 0) 0f else quotaDone.toFloat() / quotaTarget.toFloat()

    val secondsLeft: Int get() = ((millisLeft + 999L) / 1000L).toInt().coerceAtLeast(0)
}
