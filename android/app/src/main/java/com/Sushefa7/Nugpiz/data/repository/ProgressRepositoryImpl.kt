package com.Sushefa7.Nugpiz.data.repository

import com.Sushefa7.Nugpiz.core.config.GameConfig
import com.Sushefa7.Nugpiz.data.local.PreferencesStore
import com.Sushefa7.Nugpiz.domain.model.MissionId
import com.Sushefa7.Nugpiz.domain.model.PlayerProfile
import com.Sushefa7.Nugpiz.domain.model.Rating
import com.Sushefa7.Nugpiz.domain.model.StageResult
import com.Sushefa7.Nugpiz.domain.model.StickerId
import com.Sushefa7.Nugpiz.domain.repository.CatalogRepository
import com.Sushefa7.Nugpiz.domain.repository.ProgressRepository
import com.Sushefa7.Nugpiz.domain.usecase.UnlockStickersUseCase
import com.Sushefa7.Nugpiz.domain.usecase.UpdateMissionsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ProgressRepositoryImpl(
    private val store: PreferencesStore,
    private val catalog: CatalogRepository,
    private val updateMissions: UpdateMissionsUseCase = UpdateMissionsUseCase(),
    private val unlockStickers: UnlockStickersUseCase = UnlockStickersUseCase()
) : ProgressRepository {

    private val state = MutableStateFlow(load())

    override val profile: StateFlow<PlayerProfile> = state.asStateFlow()

    override fun applyResult(result: StageResult): Set<StickerId> {
        val current = state.value
        val totalParcels = current.totalParcels + result.parcels
        val coins = current.coins + result.coins
        val highestStage = if (result.cleared) {
            maxOf(current.highestStage, minOf(result.stageIndex + 1, GameConfig.TOTAL_STAGES))
        } else {
            current.highestStage
        }
        val stars = current.stars.toMutableMap()
        if (result.stars > current.starsOf(result.stageIndex)) {
            stars[result.stageIndex] = result.stars
        }
        val missionProgress = updateMissions(current, result)
        val base = current.copy(
            bestScore = maxOf(current.bestScore, result.score),
            highestStage = highestStage,
            coins = coins,
            totalParcels = totalParcels,
            lastRating = result.rating,
            stars = stars,
            missionProgress = missionProgress
        )
        val fresh = unlockStickers(current, result, totalParcels, coins, highestStage)
        val updated = base.copy(stickers = base.stickers + fresh)
        state.value = updated
        persist(updated)
        return fresh
    }

    override fun claimMission(id: MissionId) {
        val current = state.value
        if (id in current.missionsClaimed) return
        val mission = catalog.missions.firstOrNull { it.id == id } ?: return
        if (current.progressOf(id) < mission.target) return
        val updated = current.copy(
            coins = current.coins + mission.reward,
            missionsClaimed = current.missionsClaimed + id
        )
        state.value = updated
        persist(updated)
    }

    override fun reset() {
        store.clearProgress(PreferencesStore.PROGRESS_KEYS)
        state.value = PlayerProfile()
    }

    private fun load(): PlayerProfile = PlayerProfile(
        bestScore = store.int(PreferencesStore.KEY_BEST_SCORE, 0),
        highestStage = store.int(PreferencesStore.KEY_HIGHEST_STAGE, 1),
        coins = store.int(PreferencesStore.KEY_COINS, 0),
        totalParcels = store.int(PreferencesStore.KEY_TOTAL_PARCELS, 0),
        lastRating = decodeRating(store.text(PreferencesStore.KEY_LAST_RATING, "")),
        stars = decodeIntMap(store.text(PreferencesStore.KEY_STARS, "")),
        stickers = decodeStickers(store.text(PreferencesStore.KEY_STICKERS, "")),
        missionProgress = decodeMissionMap(store.text(PreferencesStore.KEY_MISSION_PROGRESS, "")),
        missionsClaimed = decodeMissions(store.text(PreferencesStore.KEY_MISSIONS_CLAIMED, ""))
    )

    private fun persist(profile: PlayerProfile) {
        store.putInt(PreferencesStore.KEY_BEST_SCORE, profile.bestScore)
        store.putInt(PreferencesStore.KEY_HIGHEST_STAGE, profile.highestStage)
        store.putInt(PreferencesStore.KEY_COINS, profile.coins)
        store.putInt(PreferencesStore.KEY_TOTAL_PARCELS, profile.totalParcels)
        store.putText(PreferencesStore.KEY_LAST_RATING, profile.lastRating?.name.orEmpty())
        store.putText(
            PreferencesStore.KEY_STARS,
            profile.stars.entries.joinToString(",") { it.key.toString() + ":" + it.value }
        )
        store.putText(PreferencesStore.KEY_STICKERS, profile.stickers.joinToString(",") { it.name })
        store.putText(
            PreferencesStore.KEY_MISSION_PROGRESS,
            profile.missionProgress.entries.joinToString(",") { it.key.name + ":" + it.value }
        )
        store.putText(
            PreferencesStore.KEY_MISSIONS_CLAIMED,
            profile.missionsClaimed.joinToString(",") { it.name }
        )
    }

    private fun decodeRating(raw: String): Rating? =
        Rating.entries.firstOrNull { it.name == raw }

    private fun decodeIntMap(raw: String): Map<Int, Int> =
        raw.split(",").mapNotNull { entry ->
            val parts = entry.split(":")
            if (parts.size != 2) return@mapNotNull null
            val key = parts[0].toIntOrNull() ?: return@mapNotNull null
            val value = parts[1].toIntOrNull() ?: return@mapNotNull null
            key to value
        }.toMap()

    private fun decodeMissionMap(raw: String): Map<MissionId, Int> =
        raw.split(",").mapNotNull { entry ->
            val parts = entry.split(":")
            if (parts.size != 2) return@mapNotNull null
            val key = MissionId.entries.firstOrNull { it.name == parts[0] } ?: return@mapNotNull null
            val value = parts[1].toIntOrNull() ?: return@mapNotNull null
            key to value
        }.toMap()

    private fun decodeStickers(raw: String): Set<StickerId> =
        raw.split(",").mapNotNull { name -> StickerId.entries.firstOrNull { it.name == name } }.toSet()

    private fun decodeMissions(raw: String): Set<MissionId> =
        raw.split(",").mapNotNull { name -> MissionId.entries.firstOrNull { it.name == name } }.toSet()
}
