package com.Sushefa7.Nugpiz.presentation.menu

import com.Sushefa7.Nugpiz.domain.model.Rating

data class MenuUiState(
    val bestScore: Int = 0,
    val highestStage: Int = 1,
    val totalStages: Int = 12,
    val lastRating: Rating? = null,
    val coins: Int = 0,
    val stickersOwned: Int = 0,
    val stickersTotal: Int = 12,
    val missionsReady: Int = 0,
    val missionsActive: Int = 0,
    val hasProgress: Boolean = false
)
