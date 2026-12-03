package day03

fun part1(input: String): Long  {
    val grid = input.lines().map { it.toCharArray() }
    var resp = 0L
    for (row in grid.indices) {
        for (col in grid[row].indices) {
            if (grid[row][col] == '.') continue
            val maxSize = grid[row].size - col
            for (size in 1..maxSize) {
                if (isSquare(grid, row, col, size)) resp++
            }
        }
    }
    return resp
}

fun part2(input: String): Long  {
    val grid = input.lines().map { it.toCharArray() }
    var resp = 0L
    for (row in grid.indices) {
        for (col in grid[row].indices) {
            if (grid[row][col] == '.') continue
            val directions = getDirs(grid, row, col)
            for (dir in directions) {
                if (isSquare(grid, row, col, dir)) resp++
            }
        }
    }
    return resp
}

fun getDirs(grid: List<CharArray>, row: Int, col: Int) : List<Pair<Int, Int>> {
    val resp = mutableListOf<Pair<Int, Int>>()
    for (otherC in col+1..<grid[row].size) {
        for (otherR in row..<grid.size) {
            val dir = (otherR - row) to (otherC - col)
            resp.add(dir)
        }
    }
    return resp
}

fun isSquare(grid: List<CharArray>, row: Int, col: Int, size: Int): Boolean {
    val coords = listOf(
        row to col,
        row + size to col,
        row to col + size,
        row + size to col + size,
    )

    return coords.all { isValid(grid, it) && grid[it.first][it.second] == '#' }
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
