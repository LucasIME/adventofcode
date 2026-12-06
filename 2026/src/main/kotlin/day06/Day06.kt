package day06

fun part1(input: String) : Long {
    val adjList = parseAdjList(input)
    return findCenter(adjList).toLong()
}

private fun parseAdjList(input: String) : Map<Int, Set<Int>> {
    val lines = input.lines()
    val entries = lines.associate{ line ->
        val dashSplit = line.split("-")
        val key = dashSplit[0].toInt()
        val values = dashSplit[1].split(",").map{ it.toInt() }
        key to values
    }

    val resp = mutableMapOf<Int, MutableSet<Int>>()
    for ((k, values) in entries) {
        for (v in values) {
            resp.computeIfAbsent(k) { mutableSetOf() }.add(v)
            resp.computeIfAbsent(v) { mutableSetOf() }.add(k)
        }
    }

    return resp
}

private fun findCenter(adjList: Map<Int, Set<Int>>) : Int {
    val mutableAdjList = adjList.map { (k, v) -> k to v.toMutableSet() }.toMap().toMutableMap()

    val q = ArrayDeque<Int>()
    val minN = adjList.values.minOf { it.size }
    mutableAdjList.filter { it.value.size == minN }.forEach { q.addLast(it.key) }
    while (q.isNotEmpty()) {
        val x = q.removeFirst()
        if (q.isEmpty()) return x
        for (v in mutableAdjList[x]!!) {
            val otherSet = mutableAdjList[v]!!
            otherSet.remove(x)
            if (otherSet.size <= minN) {
                q.addLast(v)
            }
        }
    }

    throw IllegalStateException("Could not find center")
}


