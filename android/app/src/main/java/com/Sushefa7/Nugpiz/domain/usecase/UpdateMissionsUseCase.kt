package com.Sushefa7.Nugpiz.domain.usecase

import com.Sushefa7.Nugpiz.domain.model.MissionId
import com.Sushefa7.Nugpiz.domain.model.PlayerProfile
import com.Sushefa7.Nugpiz.domain.model.StageResult

class UpdateMissionsUseCase {

    operator fun invoke(profile: PlayerProfile, result: StageResult): Map<MissionId, Int> {
        val progress = profile.missionProgress.toMutableMap()
        bump(progress, MissionId.DISPATCH_PARCELS, result.parcels)
        if (result.bestStreak >= 4) bump(progress, MissionId.REACH_STREAK, 1)
        if (result.cleared && result.misroutes == 0) bump(progress, MissionId.CLEAN_SHIFTS, 1)
        bump(progress, MissionId.BANK_SCORE, result.score)
        bump(progress, MissionId.PRIORITY_PARCELS, result.priorityDispatched)
        if (result.cleared) bump(progress, MissionId.CLEAR_STAGES, 1)
        return progress
    }

    fun advanced(before: Map<MissionId, Int>, after: Map<MissionId, Int>): MissionId? =
        after.entries
            .filter { (after[it.key] ?: 0) > (before[it.key] ?: 0) }
            .maxByOrNull { (after[it.key] ?: 0) - (before[it.key] ?: 0) }
            ?.key

    private fun bump(target: MutableMap<MissionId, Int>, id: MissionId, amount: Int) {
        if (amount <= 0) return
        target[id] = (target[id] ?: 0) + amount
    }
}
