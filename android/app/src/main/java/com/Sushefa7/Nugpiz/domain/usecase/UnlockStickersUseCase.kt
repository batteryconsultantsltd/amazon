package com.Sushefa7.Nugpiz.domain.usecase

import com.Sushefa7.Nugpiz.domain.model.PlayerProfile
import com.Sushefa7.Nugpiz.domain.model.Rating
import com.Sushefa7.Nugpiz.domain.model.StageResult
import com.Sushefa7.Nugpiz.domain.model.StickerId

class UnlockStickersUseCase {

    operator fun invoke(
        profile: PlayerProfile,
        result: StageResult,
        totalParcels: Int,
        coins: Int,
        highestStage: Int
    ): Set<StickerId> {
        val earned = LinkedHashSet<StickerId>()
        earned.add(StickerId.FIRST_RUN)
        if (result.cleared && result.misroutes == 0) earned.add(StickerId.CLEAN_SHEET)
        if (result.cleared && result.stageIndex >= 3) earned.add(StickerId.NIGHT_OWL)
        if (result.bestStreak >= 5) earned.add(StickerId.STREAK_FIVE)
        if (result.priorityDispatched > 0) earned.add(StickerId.PRIORITY_SEAL)
        if (result.cleared && result.usedOvertime) earned.add(StickerId.OVERTIME_HERO)
        if (result.rating == Rating.S) earned.add(StickerId.RATING_S)
        if (highestStage >= 4) earned.add(StickerId.HEAVY_HAULER)
        if (result.score >= 2000) earned.add(StickerId.LANE_MASTER)
        if (totalParcels >= 40) earned.add(StickerId.QUOTA_KING)
        if (highestStage >= 7) earned.add(StickerId.MARATHON)
        if (coins >= 300) earned.add(StickerId.COIN_VAULT)
        return earned - profile.stickers
    }
}
