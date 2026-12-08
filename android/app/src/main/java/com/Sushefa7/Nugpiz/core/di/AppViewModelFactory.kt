package com.Sushefa7.Nugpiz.core.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.Sushefa7.Nugpiz.domain.model.StageResult
import com.Sushefa7.Nugpiz.domain.repository.CatalogRepository
import com.Sushefa7.Nugpiz.domain.repository.ProgressRepository
import com.Sushefa7.Nugpiz.domain.repository.SettingsRepository
import com.Sushefa7.Nugpiz.presentation.app.AppViewModel
import com.Sushefa7.Nugpiz.presentation.collection.CollectionViewModel
import com.Sushefa7.Nugpiz.presentation.game.GameViewModel
import com.Sushefa7.Nugpiz.presentation.gameover.GameOverViewModel
import com.Sushefa7.Nugpiz.presentation.levelmap.LevelMapViewModel
import com.Sushefa7.Nugpiz.presentation.menu.MenuViewModel
import com.Sushefa7.Nugpiz.presentation.missions.MissionsViewModel
import com.Sushefa7.Nugpiz.presentation.settings.SettingsViewModel
import com.Sushefa7.Nugpiz.presentation.splash.SplashViewModel

class AppViewModelFactory(
    private val progress: ProgressRepository,
    private val settings: SettingsRepository,
    private val catalog: CatalogRepository,
    private val stageIndex: Int = 1,
    private val attempt: Int = 0,
    private val result: StageResult? = null,
    private val newStickers: Int = 0
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val created: ViewModel = when {
            modelClass.isAssignableFrom(AppViewModel::class.java) -> AppViewModel()
            modelClass.isAssignableFrom(SplashViewModel::class.java) -> SplashViewModel()
            modelClass.isAssignableFrom(MenuViewModel::class.java) ->
                MenuViewModel(progress, catalog)

            modelClass.isAssignableFrom(GameViewModel::class.java) ->
                GameViewModel(progress, settings, catalog, stageIndex, attempt)

            modelClass.isAssignableFrom(GameOverViewModel::class.java) ->
                GameOverViewModel(catalog, settings, result, newStickers)

            modelClass.isAssignableFrom(LevelMapViewModel::class.java) ->
                LevelMapViewModel(progress, catalog)

            modelClass.isAssignableFrom(CollectionViewModel::class.java) ->
                CollectionViewModel(progress, catalog)

            modelClass.isAssignableFrom(MissionsViewModel::class.java) ->
                MissionsViewModel(progress, catalog)

            modelClass.isAssignableFrom(SettingsViewModel::class.java) ->
                SettingsViewModel(settings, progress)

            else -> throw IllegalArgumentException(modelClass.name)
        }
        return created as T
    }
}
