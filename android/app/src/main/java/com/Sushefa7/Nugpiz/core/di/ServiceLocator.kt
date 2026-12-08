package com.Sushefa7.Nugpiz.core.di

import android.content.Context
import com.Sushefa7.Nugpiz.data.local.PreferencesStore
import com.Sushefa7.Nugpiz.data.repository.CatalogRepositoryImpl
import com.Sushefa7.Nugpiz.data.repository.ProgressRepositoryImpl
import com.Sushefa7.Nugpiz.data.repository.SettingsRepositoryImpl
import com.Sushefa7.Nugpiz.domain.model.StageResult
import com.Sushefa7.Nugpiz.domain.repository.CatalogRepository
import com.Sushefa7.Nugpiz.domain.repository.ProgressRepository
import com.Sushefa7.Nugpiz.domain.repository.SettingsRepository

object ServiceLocator {

    private var progress: ProgressRepository? = null
    private var settings: SettingsRepository? = null
    private var catalog: CatalogRepository? = null

    fun init(context: Context) {
        if (progress != null) return
        val store = PreferencesStore(context)
        val catalogImpl = CatalogRepositoryImpl()
        catalog = catalogImpl
        settings = SettingsRepositoryImpl(store)
        progress = ProgressRepositoryImpl(store, catalogImpl)
    }

    fun factory(
        stageIndex: Int = 1,
        attempt: Int = 0,
        result: StageResult? = null,
        newStickers: Int = 0
    ): AppViewModelFactory = AppViewModelFactory(
        progress = requireNotNull(progress),
        settings = requireNotNull(settings),
        catalog = requireNotNull(catalog),
        stageIndex = stageIndex,
        attempt = attempt,
        result = result,
        newStickers = newStickers
    )
}
