package com.Sushefa7.Nugpiz.domain.repository

import com.Sushefa7.Nugpiz.domain.model.MissionId
import com.Sushefa7.Nugpiz.domain.model.PlayerProfile
import com.Sushefa7.Nugpiz.domain.model.StageResult
import com.Sushefa7.Nugpiz.domain.model.StickerId
import kotlinx.coroutines.flow.StateFlow

interface ProgressRepository {
    val profile: StateFlow<PlayerProfile>

    fun applyResult(result: StageResult): Set<StickerId>

    fun claimMission(id: MissionId)

    fun reset()
}
