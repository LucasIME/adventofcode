package day09

internal data class Pos(val row: Int, val col: Int)

enum class Dir {
    UP, DOWN, LEFT, RIGHT
}

fun part1(input: String): Long {
    val originalGrid = input.lines().map { it.toCharArray() }
    val finalGrid = originalGrid.map { it.copyOf() }

    val q = ArrayDeque<Pos>()
    for ((row, rowV) in originalGrid.withIndex()) {
        for ((col, c) in rowV.withIndex()) {
            val pos = Pos(row, col)
            if (c == '.') q.add(pos)
        }
    }

    while (q.isNotEmpty()) {
        val pos = q.removeFirst()
        val canSet = getPossibleDirs(finalGrid, pos)
        val hasToSet = getHasToDirs(finalGrid, pos)
        val newV = if (canSet.size == 2) {
            pickChar(canSet)
        } else if (hasToSet.size == 2) {
            pickChar(hasToSet)
        } else null

        newV?.let {
            finalGrid[pos.row][pos.col] = it
            for (neigh in getNeighs(finalGrid, pos)) {
                if (finalGrid[neigh.row][neigh.col] == '.') q.add(neigh)
            }
        }
    }

    return printTime(finalGrid)
}

fun pickChar(set: Set<Dir>): Char {
    check(set.size == 2) { "Set bigger than 2 $set" }
    return when {
        Dir.UP in set  && Dir.DOWN in set -> '|'
        Dir.LEFT in set  && Dir.RIGHT in set -> '-'
        Dir.RIGHT in set  && Dir.DOWN in set -> 'F'
        Dir.LEFT in set  && Dir.DOWN in set -> '7'
        Dir.RIGHT in set  && Dir.UP in set -> 'L'
        Dir.LEFT in set  && Dir.UP in set -> 'J'
        else -> throw IllegalArgumentException("Impossible set $set")
    }
}

fun printTime(finalGrid: List<CharArray>): Long {
    var resp = 0L
    for ((row, rowV) in finalGrid.withIndex()) {
        for ((col, c) in rowV.withIndex()) {
            val base = when (c) {
                '|' -> 2
                '-' -> 3
                'F' -> 5
                '7' -> 7
                'L' -> 11
                'J' -> 13
                '.', '#' -> 0
                else -> throw IllegalArgumentException("Unexpected character $c")
            }
            val mul = 1 + row + 1000*col
            resp += base * mul

        }
    }
    return resp
}

private fun getPossibleDirs(finalGrid: List<CharArray>, pos: Pos) : Set<Dir> {
    val resp = mutableSetOf<Dir>()
    if (canConnectTop(finalGrid, pos)) resp.add(Dir.UP)
    if (canConnectBottom(finalGrid, pos)) resp.add(Dir.DOWN)
    if (canConnectRight(finalGrid, pos)) resp.add(Dir.RIGHT)
    if (canConnectLeft(finalGrid, pos)) resp.add(Dir.LEFT)
    return resp
}

private fun getHasToDirs(finalGrid: List<CharArray>, pos: Pos) : Set<Dir> {
    val resp = mutableSetOf<Dir>()
    if (hasToConnectTop(finalGrid, pos)) resp.add(Dir.UP)
    if (hasToConnectBottom(finalGrid, pos)) resp.add(Dir.DOWN)
    if (hasToConnectRight(finalGrid, pos)) resp.add(Dir.RIGHT)
    if (hasToConnectLeft(finalGrid, pos)) resp.add(Dir.LEFT)
    return resp
}

private fun canConnectBottom(finalGrid: List<CharArray>, pos: Pos): Boolean {
    val botC = get(finalGrid, pos.copy(row = pos.row + 1)) ?: return false
    return botC == '.' || botC == 'L' || botC == 'J' || botC == '|'
}

private fun hasToConnectBottom(finalGrid: List<CharArray>, pos: Pos): Boolean {
    val botC = get(finalGrid, pos.copy(row = pos.row + 1)) ?: return false
    return botC == 'L' || botC == 'J' || botC == '|'
}

private fun canConnectTop(finalGrid: List<CharArray>, pos: Pos): Boolean {
    val botC = get(finalGrid, pos.copy(row = pos.row - 1)) ?: return false
    return botC == '.' || botC == 'F' || botC == '7' || botC == '|'
}

private fun hasToConnectTop(finalGrid: List<CharArray>, pos: Pos): Boolean {
    val botC = get(finalGrid, pos.copy(row = pos.row - 1)) ?: return false
    return botC == 'F' || botC == '7' || botC == '|'
}

private fun canConnectRight(finalGrid: List<CharArray>, pos: Pos): Boolean {
    val botC = get(finalGrid, pos.copy(col = pos.col + 1)) ?: return false
    return botC == '.' || botC == '7' || botC == 'J' || botC == '-'
}

private fun hasToConnectRight(finalGrid: List<CharArray>, pos: Pos): Boolean {
    val botC = get(finalGrid, pos.copy(col = pos.col + 1)) ?: return false
    return botC == '7' || botC == 'J' || botC == '-'
}

private fun canConnectLeft(finalGrid: List<CharArray>, pos: Pos): Boolean {
    val botC = get(finalGrid, pos.copy(col = pos.col - 1)) ?: return false
    return botC == '.' || botC == 'F' || botC == 'L' || botC == '-'
}

private fun hasToConnectLeft(finalGrid: List<CharArray>, pos: Pos): Boolean {
    val botC = get(finalGrid, pos.copy(col = pos.col - 1)) ?: return false
    return botC == 'F' || botC == 'L' || botC == '-'
}

private fun get(grid: List<CharArray>, pos: Pos): Char? {
    if (!isValid(grid, pos)) return null
    return grid[pos.row][pos.col]
}

private fun getNeighs(grid: List<CharArray>, pos: Pos) : List<Pos> {
    val vecs = listOf(1 to 0, -1 to 0, 0 to 1, 0 to -1)
    val newPos = vecs.map { Pos(pos.row + it.first,  pos.col + it.second) }
    val validPos = newPos.filter { isValid(grid, it) }
    return validPos
}

private fun isValid(grid: List<CharArray>, pos: Pos): Boolean {
    val (row, col) = pos
    return row >= 0 && row < grid.size && col >= 0 && col < grid[row].size
}
