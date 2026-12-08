package com.Sushefa7.Nugpiz.data.sample

import com.Sushefa7.Nugpiz.domain.model.Mission
import com.Sushefa7.Nugpiz.domain.model.MissionId
import com.Sushefa7.Nugpiz.domain.model.ParcelKind
import com.Sushefa7.Nugpiz.domain.model.StageConfig
import com.Sushefa7.Nugpiz.domain.model.Sticker
import com.Sushefa7.Nugpiz.domain.model.StickerId
import com.Sushefa7.Nugpiz.domain.model.Zone

object SampleData {

    private val LIGHT = listOf(ParcelKind.STANDARD, ParcelKind.TALL, ParcelKind.ENVELOPE)
    private val HEAVY = listOf(ParcelKind.STANDARD, ParcelKind.TALL, ParcelKind.ENVELOPE, ParcelKind.HEAVY)

    private val THREE_ZONES = listOf(Zone.NORTH, Zone.EAST, Zone.SOUTH)
    private val FOUR_ZONES = listOf(Zone.NORTH, Zone.EAST, Zone.SOUTH, Zone.WEST)

    val STAGES: List<StageConfig> = listOf(
        StageConfig(1, THREE_ZONES, LIGHT, quota = 14, par = 1200, laneWidth = 2),
        StageConfig(2, THREE_ZONES, LIGHT, quota = 16, par = 1500, laneWidth = 2),
        StageConfig(3, THREE_ZONES, LIGHT, quota = 18, par = 1800, laneWidth = 2),
        StageConfig(4, THREE_ZONES, HEAVY, quota = 20, par = 2200, laneWidth = 2),
        StageConfig(5, THREE_ZONES, HEAVY, quota = 22, par = 2600, laneWidth = 2),
        StageConfig(6, FOUR_ZONES, HEAVY, quota = 24, par = 3000, laneWidth = 2),
        StageConfig(7, FOUR_ZONES, HEAVY, quota = 26, par = 3400, laneWidth = 1),
        StageConfig(8, FOUR_ZONES, HEAVY, quota = 28, par = 3800, laneWidth = 1),
        StageConfig(9, FOUR_ZONES, HEAVY, quota = 30, par = 4200, laneWidth = 1),
        StageConfig(10, FOUR_ZONES, HEAVY, quota = 32, par = 4600, laneWidth = 1),
        StageConfig(11, FOUR_ZONES, HEAVY, quota = 35, par = 5200, laneWidth = 1),
        StageConfig(12, FOUR_ZONES, HEAVY, quota = 38, par = 6000, laneWidth = 1)
    )

    val STICKERS: List<Sticker> = listOf(
        Sticker(StickerId.FIRST_RUN, ParcelKind.STANDARD),
        Sticker(StickerId.CLEAN_SHEET, ParcelKind.ENVELOPE),
        Sticker(StickerId.NIGHT_OWL, ParcelKind.TALL),
        Sticker(StickerId.STREAK_FIVE, ParcelKind.STANDARD),
        Sticker(StickerId.PRIORITY_SEAL, ParcelKind.PRIORITY),
        Sticker(StickerId.OVERTIME_HERO, ParcelKind.HEAVY),
        Sticker(StickerId.RATING_S, ParcelKind.PRIORITY),
        Sticker(StickerId.HEAVY_HAULER, ParcelKind.HEAVY),
        Sticker(StickerId.LANE_MASTER, ParcelKind.TALL),
        Sticker(StickerId.QUOTA_KING, ParcelKind.STANDARD),
        Sticker(StickerId.MARATHON, ParcelKind.ENVELOPE),
        Sticker(StickerId.COIN_VAULT, ParcelKind.HEAVY)
    )

    val MISSION_POOL: List<Mission> = listOf(
        Mission(MissionId.DISPATCH_PARCELS, target = 40, reward = 60),
        Mission(MissionId.REACH_STREAK, target = 3, reward = 80),
        Mission(MissionId.CLEAN_SHIFTS, target = 2, reward = 120),
        Mission(MissionId.BANK_SCORE, target = 6000, reward = 90),
        Mission(MissionId.PRIORITY_PARCELS, target = 5, reward = 70),
        Mission(MissionId.CLEAR_STAGES, target = 4, reward = 110)
    )
}
