package com.Sushefa7.Nugpiz.presentation.gameover

import com.Sushefa7.Nugpiz.domain.model.MissionId
import com.Sushefa7.Nugpiz.domain.model.Rating
import com.Sushefa7.Nugpiz.domain.model.StageOutcome

data class GameOverUiState(
    val stageIndex: Int = 1,
    val outcome: StageOutcome = StageOutcome.CUTOFF,
    val score: Int = 0,
    val parcels: Int = 0,
    val bestStreak: Int = 0,
    val coins: Int = 0,
    val rating: Rating = Rating.C,
    val stars: Int = 0,
    val quotaDone: Int = 0,
    val quotaTarget: Int = 0,
    val cleared: Boolean = false,
    val usedOvertime: Boolean = false,
    val newStickers: Int = 0,
    val missionAdvanced: MissionId? = null,
    val missionDelta: Int = 0,
    val reducedMotion: Boolean = false
)
