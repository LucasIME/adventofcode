package day04

fun part1(input: String) : Long {
    val barcodes = input.lines()
    return barcodes.sumOf { solve(it) }
}

fun part2(input: String) : Long {
    val joinedBarcode = input.lines().joinToString("")
    return solve(joinedBarcode)
}

private fun solve(barcode: String) : Long {
    for (sizeCandidate in 1..barcode.length) {
        val charsByPos = barcode.withIndex().groupBy({ it.index % sizeCandidate},  { it.value })
        if (charsByPos.any { it.value.filter { it != '?' }.toSet().size > 1 }) continue
        return sizeCandidate.toLong()
    }

    throw IllegalStateException("No combinations found for $barcode")
}
