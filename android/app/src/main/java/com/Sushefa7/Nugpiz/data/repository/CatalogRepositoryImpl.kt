package com.Sushefa7.Nugpiz.data.repository

import com.Sushefa7.Nugpiz.data.sample.SampleData
import com.Sushefa7.Nugpiz.domain.model.Mission
import com.Sushefa7.Nugpiz.domain.model.StageConfig
import com.Sushefa7.Nugpiz.domain.model.Sticker
import com.Sushefa7.Nugpiz.domain.repository.CatalogRepository

class CatalogRepositoryImpl : CatalogRepository {

    override val stages: List<StageConfig> = SampleData.STAGES

    override val stickers: List<Sticker> = SampleData.STICKERS

    override val missions: List<Mission> = SampleData.MISSION_POOL

    override fun stage(index: Int): StageConfig =
        stages.firstOrNull { it.index == index } ?: stages.first()
}
