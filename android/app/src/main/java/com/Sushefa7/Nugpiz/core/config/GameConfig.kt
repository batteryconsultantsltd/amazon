package com.Sushefa7.Nugpiz.core.config

object GameConfig {
    const val LOADER_DURATION_MS = 8000L
    const val SHIFT_MS_STANDARD = 75_000L
    const val SHIFT_MS_EXTENDED = 95_000L
    const val OVERTIME_MS = 10_000L
    const val OVERTIME_QUOTA_RATIO = 0.8f
    const val DISPATCH_ANIM_MS = 520L
    const val MISROUTE_ANIM_MS = 250L
    const val RESHUFFLE_ANIM_MS = 600L
    const val DEAL_ANIM_MS = 300L
    const val TICK_MS = 100L
    const val COLS = 5
    const val ROWS = 6
    const val MAX_SEALS = 3
    const val MAX_JAMS = 3
    const val MAX_FEED_PER_COLUMN = 2
    const val PRIORITY_EVERY_N_FEEDS = 9
    const val BOARD_MAX_W_DP = 380
    const val BOARD_PAD_DP = 6
    const val BOARD_BORDER_DP = 2
    const val CELL_GAP_DP = 4
    const val GENERATION_ATTEMPTS = 20
    const val MIN_GROUPS = 6
    const val COINS_PER_POINTS = 100
    const val TOTAL_STAGES = 12
}
