package com.Sushefa7.Nugpiz.domain.model

enum class StickerId {
    FIRST_RUN,
    CLEAN_SHEET,
    NIGHT_OWL,
    STREAK_FIVE,
    PRIORITY_SEAL,
    OVERTIME_HERO,
    RATING_S,
    HEAVY_HAULER,
    LANE_MASTER,
    QUOTA_KING,
    MARATHON,
    COIN_VAULT
}

enum class MissionId {
    DISPATCH_PARCELS,
    REACH_STREAK,
    CLEAN_SHIFTS,
    BANK_SCORE,
    PRIORITY_PARCELS,
    CLEAR_STAGES
}

data class Sticker(
    val id: StickerId,
    val kind: ParcelKind
)

data class Mission(
    val id: MissionId,
    val target: Int,
    val reward: Int
)

data class PlayerProfile(
    val bestScore: Int = 0,
    val highestStage: Int = 1,
    val coins: Int = 0,
    val totalParcels: Int = 0,
    val lastRating: Rating? = null,
    val stars: Map<Int, Int> = emptyMap(),
    val stickers: Set<StickerId> = emptySet(),
    val missionProgress: Map<MissionId, Int> = emptyMap(),
    val missionsClaimed: Set<MissionId> = emptySet()
) {
    val hasProgress: Boolean get() = bestScore > 0 || totalParcels > 0

    fun progressOf(id: MissionId): Int = missionProgress[id] ?: 0

    fun starsOf(stage: Int): Int = stars[stage] ?: 0
}

data class GameSettings(
    val zoneCodes: Boolean = true,
    val extendedShift: Boolean = false,
    val reducedMotion: Boolean = false
)
