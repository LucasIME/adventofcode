package day07

internal data class Point(val x: Int, val y: Int) {
    override fun toString(): String {
        return "$x,$y"
    }
}

internal sealed interface Command {
    fun getPoint(instructions: Map<String, Command>) : Point

    data class ExactPoint(val x: Int, val y: Int) : Command {
        override fun getPoint(instructions: Map<String, Command>): Point {
            return Point(x, y)
        }
    }

    data class RelativePoint(val from: String, val xDiff: Int, val yDiff: Int) : Command {
        override fun getPoint(instructions: Map<String, Command>): Point {
            val sourcePoint = instructions[from]!!.getPoint(instructions)
            return Point(sourcePoint.x + xDiff, sourcePoint.y + yDiff)
        }
    }

    data class BetweenPoint(val a: String, val b: String) : Command {
        override fun getPoint(instructions: Map<String, Command>): Point {
            val aPoint = instructions[a]!!.getPoint(instructions)
            val bPoint = instructions[b]!!.getPoint(instructions)

            return Point((aPoint.x + bPoint.x)/2, (aPoint.y + bPoint.y) / 2)
        }
    }
}

fun part1(input: String) : String {
    val instructions = parseInput(input)
    return instructions["SHOVEL"]!!.getPoint(instructions).toString()
}

private fun parseInput(input: String): Map<String, Command>{
    val lines = input.lines()
    return lines.associate {
        parseLine(it)
    }
}

private fun parseLine(line: String): Pair<String, Command> {
    val parts = line.split(" ")
    val key = parts[0]
    val c = when {
        parts[2] == "at" -> {
            val rawCoords = parts[3].split(",").map{ it.toLong() }
            Command.ExactPoint(rawCoords[0].toInt(), rawCoords[1].toInt())
        }
        parts[3] == "from" -> {
            val rawCoords = parts[2].split(",").map{ it.toLong() }
            Command.RelativePoint(parts.last(), rawCoords[0].toInt(), rawCoords[1].toInt())
        }
        parts[2] == "between" -> Command.BetweenPoint(parts[3], parts[5])
        else -> throw IllegalArgumentException("Unexpected command $parts")
    }

    return key to c
}
