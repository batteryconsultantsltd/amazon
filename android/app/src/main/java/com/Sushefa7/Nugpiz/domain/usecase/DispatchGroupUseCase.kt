package com.Sushefa7.Nugpiz.domain.usecase

import com.Sushefa7.Nugpiz.core.config.GameConfig
import com.Sushefa7.Nugpiz.domain.model.Board
import com.Sushefa7.Nugpiz.domain.model.Parcel
import com.Sushefa7.Nugpiz.domain.model.ParcelKind
import com.Sushefa7.Nugpiz.domain.model.StageConfig
import kotlin.random.Random

data class DispatchOutcome(
    val board: Board,
    val nextId: Int,
    val feedCount: Int,
    val jammedColumn: Int
)

class DispatchGroupUseCase {

    operator fun invoke(
        board: Board,
        group: Set<Int>,
        stage: StageConfig,
        random: Random,
        startId: Int,
        feedCount: Int
    ): DispatchOutcome {
        var nextId = startId
        var feeds = feedCount
        var jammed = -1
        val columns = ArrayList<MutableList<Parcel?>>(board.cols)
        for (col in 0 until board.cols) {
            val survivors = ArrayList<Parcel>()
            var removed = 0
            for (row in board.rows - 1 downTo 0) {
                val index = board.indexOf(row, col)
                if (index in group) {
                    removed++
                } else {
                    board.at(index)?.let { survivors.add(it) }
                }
            }
            if (removed > GameConfig.MAX_FEED_PER_COLUMN && jammed < 0) jammed = col
            val column = ArrayList<Parcel?>(board.rows)
            repeat(board.rows) { column.add(null) }
            for (offset in survivors.indices) {
                column[board.rows - 1 - offset] = survivors[offset]
            }
            for (row in board.rows - 1 downTo 0) {
                if (column[row] == null) {
                    feeds++
                    column[row] = Parcel(
                        id = nextId++,
                        zone = stage.zones[random.nextInt(stage.zones.size)],
                        kind = feedKind(stage, random, feeds)
                    )
                }
            }
            columns.add(column)
        }
        val cells = ArrayList<Parcel?>(board.cols * board.rows)
        for (row in 0 until board.rows) {
            for (col in 0 until board.cols) {
                cells.add(columns[col][row])
            }
        }
        return DispatchOutcome(
            board = board.copy(cells = cells),
            nextId = nextId,
            feedCount = feeds,
            jammedColumn = jammed
        )
    }

    private fun feedKind(stage: StageConfig, random: Random, feeds: Int): ParcelKind {
        if (feeds % GameConfig.PRIORITY_EVERY_N_FEEDS == 0) return ParcelKind.PRIORITY
        val pool = stage.kinds.filter { it != ParcelKind.PRIORITY }
        if (pool.isEmpty()) return ParcelKind.STANDARD
        return pool[random.nextInt(pool.size)]
    }
}
