package com.Sushefa7.Nugpiz.domain.model

data class StageConfig(
    val index: Int,
    val zones: List<Zone>,
    val kinds: List<ParcelKind>,
    val quota: Int,
    val par: Int,
    val laneWidth: Int
)

enum class StageOutcome {
    CLEARED,
    CUTOFF,
    SEALS,
    JAMMED
}

enum class Rating {
    S,
    A,
    B,
    C
}

data class StageResult(
    val stageIndex: Int,
    val outcome: StageOutcome,
    val score: Int,
    val parcels: Int,
    val bestStreak: Int,
    val coins: Int,
    val rating: Rating,
    val stars: Int,
    val quotaDone: Int,
    val quotaTarget: Int,
    val misroutes: Int,
    val priorityDispatched: Int,
    val usedOvertime: Boolean
) {
    val cleared: Boolean get() = outcome == StageOutcome.CLEARED
}
