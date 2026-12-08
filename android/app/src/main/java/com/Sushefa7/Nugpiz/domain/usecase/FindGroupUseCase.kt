package com.Sushefa7.Nugpiz.domain.usecase

import com.Sushefa7.Nugpiz.domain.model.Board
import com.Sushefa7.Nugpiz.domain.model.Zone

class FindGroupUseCase {

    operator fun invoke(board: Board, startIndex: Int): Set<Int> {
        val start = board.at(startIndex) ?: return emptySet()
        val zone = zoneOf(board, startIndex) ?: return setOf(startIndex)
        if (start.isPriority && countNeighboursOfZone(board, startIndex, zone) == 0) {
            return setOf(startIndex)
        }
        val group = LinkedHashSet<Int>()
        val queue = ArrayDeque<Int>()
        queue.add(startIndex)
        group.add(startIndex)
        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()
            for (next in board.neighbours(current)) {
                if (next in group) continue
                val parcel = board.at(next) ?: continue
                if (parcel.zone == zone || parcel.isPriority) {
                    group.add(next)
                    queue.add(next)
                }
            }
        }
        return group
    }

    fun zoneOf(board: Board, index: Int): Zone? {
        val parcel = board.at(index) ?: return null
        if (!parcel.isPriority) return parcel.zone
        val tally = HashMap<Zone, Int>()
        for (next in board.neighbours(index)) {
            val other = board.at(next) ?: continue
            if (other.isPriority) continue
            tally[other.zone] = (tally[other.zone] ?: 0) + 1
        }
        return tally.entries.maxByOrNull { it.value }?.key
    }

    private fun countNeighboursOfZone(board: Board, index: Int, zone: Zone): Int =
        board.neighbours(index).count { board.at(it)?.zone == zone }
}
