package day10

import java.util.PriorityQueue

internal data class Pos(val row: Int, val col: Int)

fun part1(input: String): Long {
    val regions = parseInput(input)
    val regionSums = regions.map { regionSteps(it) }
    return regionSums.reduce { a, b -> a * b }
}

fun part2(input: String): Long {
    val regions = parseInput(input)
    val regionSums = regions.map { regionSteps2(it) }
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

private fun shelterDistances(region: List<CharArray>): Array<IntArray> {
    val dist = Array(region.size) { r -> IntArray(region[r].size) { Int.MAX_VALUE } }
    val q = ArrayDeque<Pos>()
    for (r in region.indices) for (c in region[r].indices)
        if (region[r][c] == 'S') { dist[r][c] = 0; q.add(Pos(r, c)) }
    while (q.isNotEmpty()) {
        val p = q.removeFirst()
        for (n in getValidNeighs(region, p)) {
            if (dist[n.row][n.col] == Int.MAX_VALUE) {
                dist[n.row][n.col] = dist[p.row][p.col] + 1
                q.addLast(n)
            }
        }
    }
    return dist
}

private fun regionSteps2(region: List<CharArray>): Long {
    val start = region.withIndex().flatMap { (row, rowV) -> rowV.indices.map { col -> Pos(row, col) } }
        .filter { region[it.row][it.col] == '@' }

    val shelterDistances = shelterDistances(region)
    fun h(state: List<Pos>) = state.maxOf { shelterDistances[it.row][it.col] }

    // A* -> f(s) = g(s) + h(s) where g is number of moves so far and h is estimate
    data class Node(val state: List<Pos>, val g: Int, val f: Int)

    val pq = PriorityQueue<Node>(compareBy<Node> { it.f }.thenByDescending { it.g })
    val bestSoFar = HashMap<List<Pos>, Int>()
    pq.add(Node(start, 0, h(start)))
    bestSoFar[start] = 0

    val dirs = listOf(1 to 0, -1 to 0, 0 to -1, 0 to 1)
    while (pq.isNotEmpty()) {
        val (state, g, f) = pq.poll()
        if (g > bestSoFar.getValue(state)) continue
        if (f == g) return g.toLong()

        for (dir in dirs) {
            val next = evolve(region, state, dir)
            if (next == state) continue
            val ng = g + 1
            if (ng < (bestSoFar[next] ?: Int.MAX_VALUE)) {
                bestSoFar[next] = ng
                pq.add(Node(next, ng, ng + h(next)))
            }
        }
    }
    throw IllegalStateException("No solution for grid $region")
}

private fun evolve(
    region: List<CharArray>,
    curState: List<Pos>,
    dir: Pair<Int, Int>
): List<Pos> {
    val newState = curState.map { pos ->
        tryMove(region, pos, dir)
    }
    return newState
}

private fun tryMove(region: List<CharArray>, pos: Pos, dir: Pair<Int, Int>) : Pos {
    val nextCandidate = pos.copy(row = pos.row + dir.first, col = pos.col + dir.second)
    return if (isValid(region, nextCandidate)) nextCandidate else pos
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
