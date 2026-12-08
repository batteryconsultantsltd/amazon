package com.Sushefa7.Nugpiz.domain.repository

import com.Sushefa7.Nugpiz.domain.model.Mission
import com.Sushefa7.Nugpiz.domain.model.StageConfig
import com.Sushefa7.Nugpiz.domain.model.Sticker

interface CatalogRepository {
    val stages: List<StageConfig>

    val stickers: List<Sticker>

    val missions: List<Mission>

    fun stage(index: Int): StageConfig
}
