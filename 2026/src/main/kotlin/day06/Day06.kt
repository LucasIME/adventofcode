package day06

internal data class Point(val x: Int, val y: Int) {
    override fun toString(): String {
        return "$x,$y"
    }
}

fun part1(input: String) : Long {
    val adjList = parseAdjList(input)
    return findCenter(adjList).toLong()
}

internal fun part2(input: String, refPoints: Map<Int, Point>, target: Int) : String {
    val adjList = parseAdjList(input)
    val corners = adjList.filter { it.value.size == 2 }.toList()
    val (a, bCand, cCand, dCand) = corners.map { it.first }
    val dists = listOf(bCand, cCand, dCand).associateWith { bfs(adjList, a, it) }
    // b topRight, c botLeft, d botRight
    val (b, c, d) = dists.entries.sortedBy { it.value }
    val side = b.value

    val myCoords= refPoints.map { it.key to getPointCoord(adjList, a, b.key, c.key, side, it.key)}.toMap()
    val transformation = findTransform(myCoords, refPoints)

    val targetOrigCoord = getPointCoord(adjList, a, b.key, c.key, side, target)
    val finalPoint = transformation.invoke(targetOrigCoord)

    return finalPoint.toString()
}

private fun findTransform(
    fromPoints: Map<Int, Point>,
    refPoints: Map<Int, Point>
): (Point) -> Point {

    val reference = refPoints.keys.first()

    return transformations.first { transform ->
        val original = fromPoints[reference]
        val expected = refPoints[reference]!!

        val transformed = transform(original!!)

        val tx = expected.x - transformed.x
        val ty = expected.y - transformed.y

        refPoints.all { (id, point) ->
            val candidate = transform(fromPoints[id]!!)
            Point(candidate.x + tx, candidate.y + ty) == point
        }
    }.let { transform ->
        val original = fromPoints[reference]!!
        val expected = refPoints[reference]!!
        val transformed = transform(original)

        val tx = expected.x - transformed.x
        val ty = expected.y - transformed.y

        { p ->
            val result = transform(p)
            Point(result.x + tx, result.y + ty)
        }
    }
}

private val transformations: List<(Point) -> Point> = listOf(
    { (x, y) -> Point(x, y) },
    { (x, y) -> Point(-y, x) },
    { (x, y) -> Point(-x, -y) },
    { (x, y) -> Point(y, -x) },
    { (x, y) -> Point(x, -y) },
    { (x, y) -> Point(-x, y) },
    { (x, y) -> Point(y, x) },
    { (x, y) -> Point(-y, -x) }
)

private fun getPointCoord(graph: Map<Int, Set<Int>>, topLeft: Int, topRight: Int, botLeft:Int, sideSize:Int, key: Int) : Point {
    val da = bfs(graph, topLeft, key)
    val db = bfs(graph, topRight, key)
    val dc = bfs(graph, botLeft, key)

    val x = (da - db + sideSize ) / 2
    val y = (da - dc + sideSize ) / 2

    return Point(x, y)
}

private fun bfs(graph: Map<Int, Set<Int>>, from: Int, to: Int) : Int {
    if (from !in graph || to !in graph) throw IllegalArgumentException("Invalid graph")

    val visited = mutableSetOf<Int>()
    val q = ArrayDeque<Pair<Int, Int>>()
    q.add(from to 0)
    while(q.isNotEmpty()) {
        val (x, dist) = q.removeFirst()
        if (x in visited) continue
        visited.add(x)
        if (x == to) return dist
        graph[x]?.forEach { neigh ->
            q.addLast(neigh to dist + 1)
        }
    }

    throw IllegalStateException("Should never get here")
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


