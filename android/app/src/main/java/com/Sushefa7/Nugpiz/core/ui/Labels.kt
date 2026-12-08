package com.Sushefa7.Nugpiz.core.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import com.Sushefa7.Nugpiz.R
import com.Sushefa7.Nugpiz.core.theme.AccentLilac
import com.Sushefa7.Nugpiz.core.theme.SignalAmber
import com.Sushefa7.Nugpiz.core.theme.TextSecondary
import com.Sushefa7.Nugpiz.domain.model.MissionId
import com.Sushefa7.Nugpiz.domain.model.Rating
import com.Sushefa7.Nugpiz.domain.model.StageOutcome
import com.Sushefa7.Nugpiz.domain.model.StickerId

@Composable
fun missionText(id: MissionId): String = stringResource(
    when (id) {
        MissionId.DISPATCH_PARCELS -> R.string.mission_dispatch
        MissionId.REACH_STREAK -> R.string.mission_streak
        MissionId.CLEAN_SHIFTS -> R.string.mission_clean
        MissionId.BANK_SCORE -> R.string.mission_score
        MissionId.PRIORITY_PARCELS -> R.string.mission_priority
        MissionId.CLEAR_STAGES -> R.string.mission_stages
    }
)

@Composable
fun stickerName(id: StickerId): String = stringResource(
    when (id) {
        StickerId.FIRST_RUN -> R.string.sticker_first_run
        StickerId.CLEAN_SHEET -> R.string.sticker_clean_sheet
        StickerId.NIGHT_OWL -> R.string.sticker_night_owl
        StickerId.STREAK_FIVE -> R.string.sticker_streak_five
        StickerId.PRIORITY_SEAL -> R.string.sticker_priority
        StickerId.OVERTIME_HERO -> R.string.sticker_overtime
        StickerId.RATING_S -> R.string.sticker_rating_s
        StickerId.HEAVY_HAULER -> R.string.sticker_heavy
        StickerId.LANE_MASTER -> R.string.sticker_lane
        StickerId.QUOTA_KING -> R.string.sticker_quota
        StickerId.MARATHON -> R.string.sticker_marathon
        StickerId.COIN_VAULT -> R.string.sticker_vault
    }
)

@Composable
fun stickerHint(id: StickerId): String = stringResource(
    when (id) {
        StickerId.FIRST_RUN -> R.string.sticker_first_run_hint
        StickerId.CLEAN_SHEET -> R.string.sticker_clean_sheet_hint
        StickerId.NIGHT_OWL -> R.string.sticker_night_owl_hint
        StickerId.STREAK_FIVE -> R.string.sticker_streak_five_hint
        StickerId.PRIORITY_SEAL -> R.string.sticker_priority_hint
        StickerId.OVERTIME_HERO -> R.string.sticker_overtime_hint
        StickerId.RATING_S -> R.string.sticker_rating_s_hint
        StickerId.HEAVY_HAULER -> R.string.sticker_heavy_hint
        StickerId.LANE_MASTER -> R.string.sticker_lane_hint
        StickerId.QUOTA_KING -> R.string.sticker_quota_hint
        StickerId.MARATHON -> R.string.sticker_marathon_hint
        StickerId.COIN_VAULT -> R.string.sticker_vault_hint
    }
)

@Composable
fun outcomeTitle(outcome: StageOutcome): String = stringResource(
    when (outcome) {
        StageOutcome.CLEARED -> R.string.result_cleared
        StageOutcome.CUTOFF -> R.string.result_cutoff
        StageOutcome.SEALS -> R.string.result_seals
        StageOutcome.JAMMED -> R.string.result_jammed
    }
)

fun ratingColor(rating: Rating): Color = when (rating) {
    Rating.S -> SignalAmber
    Rating.A -> AccentLilac
    else -> TextSecondary
}
