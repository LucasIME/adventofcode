package day08

internal data class Recipe(val seed: String, val start: Int, val length: Int)

fun part1(input: String): String {
    val recipe = parseRecipe(input)
    var cur = recipe.seed
    val finalSize = (recipe.start - 1) + recipe.length
    var i = 1
    while (cur.length < finalSize) {
        cur = evolve(cur, i)
        i++
    }
    return cur.substring(recipe.start - 1, recipe.start -1 + recipe.length)
}

private fun evolve(s: String, n: Int) : String {
    val chunk = s.substring(n-1, 2*n - 1)
    return s + chunk.reversed()
}

private fun parseRecipe(input: String) : Recipe {
    val lines = input.lines()
    val seed = lines[0].split(": ")[1]
    val start = lines[1].split(": ")[1].toInt()
    val length = lines[2].split(": ")[1].toInt()
    return Recipe(seed, start, length)
}
