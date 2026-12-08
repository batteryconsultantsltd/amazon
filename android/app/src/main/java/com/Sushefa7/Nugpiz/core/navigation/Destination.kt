package com.Sushefa7.Nugpiz.core.navigation

import com.Sushefa7.Nugpiz.domain.model.StageResult

sealed interface Screen {

    data object Splash : Screen

    data object Menu : Screen

    data class Game(val stageIndex: Int, val attempt: Int) : Screen

    data class GameOver(val result: StageResult, val newStickers: Int) : Screen

    data object LevelMap : Screen

    data object Tutorial : Screen

    data object Collection : Screen

    data object Missions : Screen

    data object Settings : Screen
}
