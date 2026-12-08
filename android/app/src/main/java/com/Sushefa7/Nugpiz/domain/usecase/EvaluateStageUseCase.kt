package com.Sushefa7.Nugpiz.domain.usecase

import com.Sushefa7.Nugpiz.core.config.GameConfig
import com.Sushefa7.Nugpiz.domain.model.Rating
import com.Sushefa7.Nugpiz.domain.model.StageConfig
import com.Sushefa7.Nugpiz.domain.model.StageOutcome
import com.Sushefa7.Nugpiz.domain.model.StageResult

class EvaluateStageUseCase {

    operator fun invoke(
        stage: StageConfig,
        outcome: StageOutcome,
        score: Int,
        parcels: Int,
        bestStreak: Int,
        quotaDone: Int,
        misroutes: Int,
        priorityDispatched: Int,
        usedOvertime: Boolean
    ): StageResult {
        val cleared = outcome == StageOutcome.CLEARED
        var rating = when {
            score >= stage.par * 2 -> Rating.S
            score >= (stage.par * 3) / 2 -> Rating.A
            score >= stage.par -> Rating.B
            else -> Rating.C
        }
        if (usedOvertime && rating == Rating.S) rating = Rating.A
        val stars = when {
            !cleared -> 0
            rating == Rating.S || rating == Rating.A -> 3
            rating == Rating.B -> 2
            else -> 1
        }
        return StageResult(
            stageIndex = stage.index,
            outcome = outcome,
            score = score,
            parcels = parcels,
            bestStreak = bestStreak,
            coins = score / GameConfig.COINS_PER_POINTS,
            rating = rating,
            stars = stars,
            quotaDone = quotaDone,
            quotaTarget = stage.quota,
            misroutes = misroutes,
            priorityDispatched = priorityDispatched,
            usedOvertime = usedOvertime
        )
    }
}
