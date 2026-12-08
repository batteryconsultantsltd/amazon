package com.Sushefa7.Nugpiz.domain.usecase

import com.Sushefa7.Nugpiz.core.config.GameConfig
import com.Sushefa7.Nugpiz.domain.model.Board
import com.Sushefa7.Nugpiz.domain.model.Parcel
import com.Sushefa7.Nugpiz.domain.model.ParcelKind
import com.Sushefa7.Nugpiz.domain.model.StageConfig
import com.Sushefa7.Nugpiz.domain.model.Zone
import kotlin.random.Random

class GenerateBoardUseCase(
    private val findGroup: FindGroupUseCase = FindGroupUseCase()
) {

    fun seedFor(stageIndex: Int, attempt: Int): Long =
        (stageIndex.toLong() * 7919L) xor (attempt.toLong() * 104729L + 17L)

    operator fun invoke(stage: StageConfig, seed: Long): Board {
        val random = Random(seed)
        var nextId = 1
        repeat(GameConfig.GENERATION_ATTEMPTS) {
            val cells = ArrayList<Parcel?>(GameConfig.COLS * GameConfig.ROWS)
            repeat(GameConfig.COLS * GameConfig.ROWS) {
                cells.add(
                    Parcel(
                        id = nextId++,
                        zone = stage.zones[random.nextInt(stage.zones.size)],
                        kind = pickKind(stage, random)
                    )
                )
            }
            val board = Board(GameConfig.COLS, GameConfig.ROWS, cells)
            if (isPlayable(board, stage)) return board
        }
        return fallback(stage, nextId)
    }

    fun refillTopRows(board: Board, stage: StageConfig, random: Random, startId: Int): Board {
        var nextId = startId
        val cells = board.cells.toMutableList()
        for (row in 0 until 2) {
            for (col in 0 until board.cols) {
                cells[board.indexOf(row, col)] = Parcel(
                    id = nextId++,
                    zone = stage.zones[random.nextInt(stage.zones.size)],
                    kind = pickKind(stage, random)
                )
            }
        }
        return board.copy(cells = cells)
    }

    fun hasAnyGroup(board: Board): Boolean {
        for (index in board.cells.indices) {
            if (board.at(index) == null) continue
            if (findGroup(board, index).size >= 2) return true
        }
        return false
    }

    private fun pickKind(stage: StageConfig, random: Random): ParcelKind {
        val roll = random.nextInt(100)
        if (roll < 6) return ParcelKind.PRIORITY
        val pool = stage.kinds.filter { it != ParcelKind.PRIORITY }
        if (pool.isEmpty()) return ParcelKind.STANDARD
        return pool[random.nextInt(pool.size)]
    }

    private fun isPlayable(board: Board, stage: StageConfig): Boolean {
        val seen = HashSet<Int>()
        var groups = 0
        val zonesWithGroup = HashSet<Zone>()
        for (index in board.cells.indices) {
            if (index in seen) continue
            val parcel = board.at(index) ?: continue
            val group = findGroup(board, index)
            seen.addAll(group)
            if (group.size >= 2) {
                groups++
                zonesWithGroup.add(parcel.zone)
            }
        }
        return groups >= GameConfig.MIN_GROUPS && zonesWithGroup.size >= stage.zones.size
    }

    private fun fallback(stage: StageConfig, startId: Int): Board {
        var nextId = startId
        val cells = ArrayList<Parcel?>(GameConfig.COLS * GameConfig.ROWS)
        for (row in 0 until GameConfig.ROWS) {
            for (col in 0 until GameConfig.COLS) {
                val zone = stage.zones[(row / 2 + col / 2) % stage.zones.size]
                val kind = stage.kinds[(row + col) % stage.kinds.size]
                cells.add(Parcel(id = nextId++, zone = zone, kind = kind))
            }
        }
        return Board(GameConfig.COLS, GameConfig.ROWS, cells)
    }
}
