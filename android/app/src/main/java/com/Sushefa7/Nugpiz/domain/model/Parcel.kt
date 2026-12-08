package com.Sushefa7.Nugpiz.domain.model

enum class Zone {
    NORTH,
    EAST,
    SOUTH,
    WEST;

    val payoutMultiplier: Float
        get() = when (this) {
            NORTH -> 1.0f
            EAST -> 1.1f
            SOUTH -> 1.2f
            WEST -> 1.3f
        }
}

enum class ParcelKind {
    STANDARD,
    TALL,
    ENVELOPE,
    PRIORITY,
    HEAVY
}

data class Parcel(
    val id: Int,
    val zone: Zone,
    val kind: ParcelKind
) {
    val isPriority: Boolean get() = kind == ParcelKind.PRIORITY
}

data class Board(
    val cols: Int,
    val rows: Int,
    val cells: List<Parcel?>
) {
    fun at(index: Int): Parcel? = cells.getOrNull(index)

    fun columnOf(index: Int): Int = index % cols

    fun rowOf(index: Int): Int = index / cols

    fun indexOf(row: Int, col: Int): Int = row * cols + col

    fun neighbours(index: Int): List<Int> {
        val row = rowOf(index)
        val col = columnOf(index)
        val out = ArrayList<Int>(4)
        if (row > 0) out.add(indexOf(row - 1, col))
        if (row < rows - 1) out.add(indexOf(row + 1, col))
        if (col > 0) out.add(indexOf(row, col - 1))
        if (col < cols - 1) out.add(indexOf(row, col + 1))
        return out
    }

    companion object {
        fun empty(cols: Int, rows: Int): Board = Board(cols, rows, List(cols * rows) { null })
    }
}
