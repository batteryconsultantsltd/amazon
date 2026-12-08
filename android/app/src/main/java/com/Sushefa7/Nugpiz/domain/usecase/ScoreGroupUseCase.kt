package com.Sushefa7.Nugpiz.domain.usecase

import com.Sushefa7.Nugpiz.domain.model.Board
import com.Sushefa7.Nugpiz.domain.model.StageConfig
import com.Sushefa7.Nugpiz.domain.model.Zone
import kotlin.math.roundToInt

class ScoreGroupUseCase {

    fun streakMultiplier(streak: Int): Float = when {
        streak >= 6 -> 2.0f
        streak >= 4 -> 1.5f
        streak >= 2 -> 1.25f
        else -> 1.0f
    }

    fun laneOf(stage: StageConfig, zone: Zone, cols: Int): IntRange {
        val slot = stage.zones.indexOf(zone).coerceAtLeast(0)
        val span = (cols.toFloat() / stage.zones.size).coerceAtLeast(1f)
        val center = ((slot + 0.5f) * span).toInt().coerceIn(0, cols - 1)
        val width = stage.laneWidth.coerceIn(1, cols)
        val before = (width - 1) / 2
        val from = (center - before).coerceIn(0, cols - 1)
        val to = (from + width - 1).coerceIn(from, cols - 1)
        return from..to
    }

    fun inLane(board: Board, stage: StageConfig, zone: Zone, group: Set<Int>): Boolean {
        val lowest = group.maxByOrNull { board.rowOf(it) } ?: return false
        return board.columnOf(lowest) in laneOf(stage, zone, board.cols)
    }

    operator fun invoke(
        size: Int,
        zone: Zone,
        streak: Int,
        laneBonus: Boolean,
        priorityCount: Int
    ): Int {
        if (size < 2) return 0
        val base = size * size * 10f
        val lane = if (laneBonus) 1.3f else 1.0f
        val total = base * zone.payoutMultiplier * streakMultiplier(streak) * lane
        return total.roundToInt() + priorityCount * 50
    }
}
