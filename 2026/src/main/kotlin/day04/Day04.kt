package day04

fun part1(input: String) : Long {
    val barcodes = input.lines()
    return barcodes.sumOf { solve(it) }
}

private fun solve(barcode: String) : Long {
    val eligibleChars = barcode.asSequence().filter { it != '?' }.toHashSet().toCharArray()
    if(eligibleChars.isEmpty()) return 1

    for (size in 1..barcode.length) {
        for (candidate in allCombs(eligibleChars, size)) {
            if (candidateSolves(candidate, barcode)) {
                return size.toLong()
            }
        }
    }

    throw IllegalStateException("No combinations found for $barcode")
}

private fun candidateSolves(candidate: String, barcode: String): Boolean {
    for (i in - (candidate.length  - 1)..0) {
        if (fullMatchesFrom(candidate, barcode, i)) return true
    }
    return false
}

private fun fullMatchesFrom(candidate: String, barcode: String, i: Int): Boolean {
    var curI = i
    while (curI < barcode.length) {
        if (!matchesFrom(candidate, barcode, curI)) return false
        curI += candidate.length
    }
    return true
}

private fun matchesFrom(candidate: String, barcode: String, i: Int): Boolean {
    for (j in candidate.indices) {
        val barC = get(barcode, i + j) ?: continue
        if (barC == '?') continue
        if (barC != candidate[j]) return false
    }

    return true
}

private fun get(s: String, i: Int) : Char? {
    if (i < 0 || i >= s.length) return null
    return s[i]
}

private fun allCombs(
    eligibleChars: CharArray,
    size: Int,
    acc: MutableList<Char> = mutableListOf(),
    resp: MutableList<String> = mutableListOf()) : List<String> {
    if (acc.size == size) {
        resp.add(acc.joinToString(""))
        return resp
    }

    for (c in eligibleChars) {
        acc.add(c)
        allCombs(eligibleChars, size, acc, resp)
        acc.removeLast()
    }

    return resp
}
