package day08

internal data class Recipe(val seed: String, val start: Long, val length: Int)

fun part1(input: String): String {
    val recipe = parseRecipe(input)
    return solve(recipe)
}

fun part2(input: String): String {
    val recipe = parseRecipe(input)
    val newStart = 100000000000000 + recipe.start
    return solve(recipe.copy(start = newStart))
}

private fun lengthAtStep(seed: String, n: Long) : Long{
    return seed.length + (n*(n+1))/2
}

private fun chartAt(seed: String, i: Long) : Char {
    if (i < seed.length) return seed[i.toInt()]
    val n : Long = findN(seed, i)
    val previousLength = lengthAtStep(seed, n-1)
    val newI = 2*n - 2 - (i - previousLength)
    return chartAt(seed, newI)
}

private fun findN(seed: String, i: Long): Long {
    var low = 1L
    var high = 1L
    while (lengthAtStep(seed, high) <= i) {
        high *= 2
    }

    while (low < high) {
        val mid = (low + high) / 2
        val lengthMid = lengthAtStep(seed, mid)
        if (lengthMid <= i) {
            low = mid + 1
        } else {
            high = mid
        }
    }

    return low
}

private fun solve(recipe: Recipe) : String {
    val resp = mutableListOf<Char>()
    for (i in (recipe.start -1)..<(recipe.start + recipe.length - 1)) {
        resp.add(chartAt(recipe.seed, i))
    }
    return resp.joinToString("")
}

private fun parseRecipe(input: String) : Recipe {
    val lines = input.lines()
    val seed = lines[0].split(": ")[1]
    val start = lines[1].split(": ")[1].toLong()
    val length = lines[2].split(": ")[1].toInt()
    return Recipe(seed, start, length)
}
