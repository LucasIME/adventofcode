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

fun isSquare(grid: List<CharArray>, row: Int, col: Int, size: Int): Boolean {
    val coords = listOf(
        row to col,
        row + size to col,
        row to col + size,
        row + size to col + size,
    )

    return coords.all { isValid(grid, it) && grid[it.first][it.second] == '#' }
}

fun isValid(grid: List<CharArray>, coord: Pair<Int, Int>) : Boolean {
    val (row, col) = coord
    return row >= 0 && row < grid.size && col >= 0 && col < grid[row].size
}
