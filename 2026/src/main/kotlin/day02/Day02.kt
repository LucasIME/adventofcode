package day02

private const val PATTERN = "roygbv"
private val letterToPos = PATTERN.withIndex().associateBy( { it.value}, { it.index } )

fun part1(input: String): Long  {
    var pos = 'r'
    var steps = 0L

    for(c in input) {
        steps += dist(pos, c)
        pos = c
    }

    return steps
}

fun part2(input: String): Long {
    val sortD = letterToPos.toMutableMap()
    sortD['r'] = 6
    val sorted = input.asSequence().sortedByDescending { sortD[it]!! }.joinToString("")

    return part1(sorted)
}

private fun dist(from: Char, to: Char): Int {
    if (from == to) return PATTERN.length

    return ((letterToPos[to]!! + PATTERN.length) - letterToPos[from]!!) % PATTERN.length
}
