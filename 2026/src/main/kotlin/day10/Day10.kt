package day10

internal data class Pos(val row: Int, val col: Int)

fun part1(input: String): Long {
    val regions = parseInput(input)
    val regionSums = regions.map { regionSteps(it) }
    return regionSums.reduce { a, b -> a * b }
}

private fun regionSteps(region: List<CharArray>) : Long {
    val starts = region.withIndex().flatMap { (row, rowV) -> rowV.withIndex().map { (col, _) -> Pos(row, col) } }
        .filter { region[it.row][it.col] == '@' }

    val robotSteps = starts.map { robotSteps(region, it) }

    return robotSteps.sum()
}

private fun robotSteps(region: List<CharArray>, start: Pos): Long {
    val q = ArrayDeque<Pair<Pos, Long>>()
    q.add(start to 0)

    val seen = mutableSetOf<Pos>()
    while (q.isNotEmpty()) {
        val (curPos, curDist) = q.removeFirst()
        if (curPos in seen) continue
        seen.add(curPos)

        if (region[curPos.row][curPos.col] == 'S') return curDist

        getValidNeighs(region, curPos).forEach { q.addLast(it to curDist+1) }
    }

    throw IllegalStateException("No solution for grid $region")
}

private fun getValidNeighs(region: List<CharArray>, pos: Pos): List<Pos> {
    val dirs = listOf(1 to 0, -1 to 0, 0 to 1, 0 to -1)
    val rawNeighs = dirs.map { pos.copy(row = pos.row + it.first, col = pos.col + it.second) }
    return rawNeighs.filter{ isValid(region, it) }
}

private fun isValid(region: List<CharArray>, pos: Pos): Boolean {
    val (row, col) = pos
    return row >= 0 && row < region.size && col >= 0 && col < region[row].size && region[row][col] != '#'
}

fun parseInput(input: String) : List<List<CharArray>> {
    val rawGrids = input.split("\r\n\r\n")
    val grids = rawGrids.map { rawGrid -> rawGrid.lines().map { rawGrid -> rawGrid.toCharArray() } }
    return grids
}
