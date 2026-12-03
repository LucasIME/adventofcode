package day03

fun part1(input: String) = solve(input, ::getDirs1)

fun part2(input: String) = solve(input, ::getDirs2)

private fun solve(input: String, directions: (grid: List<CharArray>, row: Int, col: Int) -> List<Pair<Int, Int>>): Long {
    val grid = input.lines().map { it.toCharArray() }
    var resp = 0L
    for (row in grid.indices) {
        for (col in grid[row].indices) {
            if (grid[row][col] == '.') continue
            val directions = directions(grid, row, col)
            for (dir in directions) {
                if (isSquare(grid, row, col, dir)) resp++
            }
        }
    }
    return resp
}

fun getDirs1(grid: List<CharArray>, row: Int, col: Int) : List<Pair<Int, Int>> {
    val resp = mutableListOf<Pair<Int, Int>>()
    for (otherC in col+1..<grid[row].size) {
        resp.add(0 to otherC - col)

    }
    return resp
}

fun getDirs2(grid: List<CharArray>, row: Int, col: Int) : List<Pair<Int, Int>> {
    val resp = mutableListOf<Pair<Int, Int>>()
    for (otherC in col+1..<grid[row].size) {
        for (otherR in row..<grid.size) {
            val dir = (otherR - row) to (otherC - col)
            resp.add(dir)
        }
    }
    return resp
}

fun isSquare(grid: List<CharArray>, row: Int, col: Int, dir: Pair<Int, Int>): Boolean {
    val coords = mutableListOf<Pair<Int, Int>>()
    val topLeft = row to col
    var cur = topLeft
    var curDir = dir
    for (i in 0..<3) {
        val newPos = cur.first + curDir.first to cur.second + curDir.second
        val newDir = rotateClockwise(curDir)
        cur = newPos
        curDir = newDir
        coords.add(newPos)
    }

    return coords.all { isValid(grid, it) && grid[it.first][it.second] == '#' }
}

private fun rotateClockwise(vec: Pair<Int, Int>) : Pair<Int, Int> {
    return vec.second to -vec.first
}

fun isValid(grid: List<CharArray>, coord: Pair<Int, Int>) : Boolean {
    val (row, col) = coord
    return row >= 0 && row < grid.size && col >= 0 && col < grid[row].size
}
