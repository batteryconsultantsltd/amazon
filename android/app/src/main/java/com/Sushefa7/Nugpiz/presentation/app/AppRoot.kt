package com.Sushefa7.Nugpiz.presentation.app

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.Sushefa7.Nugpiz.core.di.ServiceLocator
import com.Sushefa7.Nugpiz.core.navigation.Screen
import com.Sushefa7.Nugpiz.core.theme.BaseGraphite
import com.Sushefa7.Nugpiz.presentation.collection.CollectionPanel
import com.Sushefa7.Nugpiz.presentation.game.GameScreen
import com.Sushefa7.Nugpiz.presentation.gameover.GameOverScreen
import com.Sushefa7.Nugpiz.presentation.levelmap.LevelMapPanel
import com.Sushefa7.Nugpiz.presentation.menu.MenuScreen
import com.Sushefa7.Nugpiz.presentation.missions.MissionsPanel
import com.Sushefa7.Nugpiz.presentation.settings.SettingsPanel
import com.Sushefa7.Nugpiz.presentation.splash.SplashScreen
import com.Sushefa7.Nugpiz.presentation.tutorial.TutorialPanel

@Composable
fun AppRoot() {
    val appViewModel: AppViewModel = viewModel(factory = ServiceLocator.factory())
    val screen by appViewModel.screen.collectAsStateWithLifecycle()

    BackHandler(enabled = screen !is Screen.Game && screen !is Screen.Splash && screen !is Screen.Menu) {
        if (!appViewModel.back()) appViewModel.openMenu()
    }

    Box(modifier = Modifier.fillMaxSize().background(BaseGraphite)) {
        AnimatedContent(
            targetState = screen,
            transitionSpec = {
                if (targetState is Screen.Game) {
                    (fadeIn(tween(280)) + slideInVertically(tween(280)) { it / 12 })
                        .togetherWith(fadeOut(tween(220)))
                } else {
                    fadeIn(tween(320)) togetherWith fadeOut(tween(260))
                }
            },
            label = "screen-switch"
        ) { current ->
            when (current) {
                is Screen.Splash -> SplashScreen(
                    onFinished = { appViewModel.replaceWith(Screen.Menu) }
                )

                is Screen.Menu -> MenuScreen(
                    onPlay = { stage -> appViewModel.openStage(stage) },
                    onLevels = { appViewModel.navigate(Screen.LevelMap) },
                    onMissions = { appViewModel.navigate(Screen.Missions) },
                    onCollection = { appViewModel.navigate(Screen.Collection) },
                    onTutorial = { appViewModel.navigate(Screen.Tutorial) },
                    onSettings = { appViewModel.navigate(Screen.Settings) }
                )

                is Screen.Game -> GameScreen(
                    stageIndex = current.stageIndex,
                    attempt = current.attempt,
                    onFinished = { result, stickers ->
                        appViewModel.finishStage(Screen.GameOver(result, stickers))
                    },
                    onQuit = { appViewModel.openMenu() }
                )

                is Screen.GameOver -> GameOverScreen(
                    result = current.result,
                    newStickers = current.newStickers,
                    onPlayAgain = {
                        appViewModel.openStage(current.result.stageIndex)
                    },
                    onLevels = { appViewModel.navigate(Screen.LevelMap) },
                    onMenu = { appViewModel.openMenu() }
                )

                is Screen.LevelMap -> LevelMapPanel(
                    onStage = { stage -> appViewModel.openStage(stage) },
                    onMenu = { appViewModel.openMenu() }
                )

                is Screen.Tutorial -> TutorialPanel(
                    onMenu = { appViewModel.openMenu() }
                )

                is Screen.Collection -> CollectionPanel(
                    onMenu = { appViewModel.openMenu() }
                )

                is Screen.Missions -> MissionsPanel(
                    onMenu = { appViewModel.openMenu() }
                )

                is Screen.Settings -> SettingsPanel(
                    onMenu = { appViewModel.openMenu() }
                )
            }
        }
    }
}
