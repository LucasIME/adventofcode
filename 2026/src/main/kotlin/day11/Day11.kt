package day11

enum class OP {
    GREATER_THAN,
    LESS_THAN
}

sealed interface Instruction {
    fun apply(acc: Long) : Long
    fun rev(target: Long) : Long
    fun revInter(target: List<LongRange>) : List<LongRange>

    data class Add(val n: Long) : Instruction {
        override fun apply(acc: Long): Long {
            return acc + n
        }

        override fun rev(target: Long): Long {
            return target - n
        }

        override fun revInter(target: List<LongRange>): List<LongRange> {
            return target.map { rev(it.first)..rev(it.last) }
        }
    }

    data class Sub(val n: Long) : Instruction {
        override fun apply(acc: Long): Long {
            return n - acc
        }

        override fun rev(target: Long): Long {
            return n - target
        }

        override fun revInter(target: List<LongRange>): List<LongRange> {
            return target.map { rev(it.last)..rev(it.first) }
        }
    }

    data class ConditionalGreaterThan(val compared: Long, val comparator: OP, val instruction: Instruction) : Instruction {
        override fun apply(acc: Long): Long {
            val guardPasses = when (comparator) {
                OP.GREATER_THAN -> acc > compared
                OP.LESS_THAN -> acc < compared
            }
            return if(guardPasses) instruction.apply(acc) else acc
        }

        override fun rev(target: Long): Long {
            throw IllegalStateException("should never try to reverse conditional")
        }

        override fun revInter(target: List<LongRange>): List<LongRange> {
            throw IllegalStateException("should never try to reverse conditional")
        }
    }
}

fun part1(input: String): Long {
    val program = parse(input)
    var acc = 2026L
    for (instruction in program) {
        acc = instruction.apply(acc)
    }

    return acc
}

fun part2(input: String): Long {
    val program = parse(input)
    val revProgram = program.reversed()

    val ranges = findMatches(revProgram, target = listOf(2026L..2026L))

    return ranges.sumOf { it.last - it.first + 1 }
}

private fun findMatches(program: List<Instruction>, target: List<LongRange>): List<LongRange> {
    if (program.isEmpty()) return target

    val instruct = program[0]
    val remaining = program.subList(1, program.size)

    return when (instruct) {
        is Instruction.Add -> findMatches(remaining, instruct.revInter(target))
        is Instruction.ConditionalGreaterThan -> {
            when (instruct.comparator) {
                OP.GREATER_THAN -> {
                    val matched = instruct.instruction.revInter(target).mapNotNull { intersection(it, instruct.compared+1..Long.MAX_VALUE)  }
                    val unMatched = target.mapNotNull { intersection(it, Long.MIN_VALUE..instruct.compared) }
                    val searchList = merge(matched + unMatched)
                    findMatches(remaining, searchList)
                }
                OP.LESS_THAN ->  {
                    val matched = instruct.instruction.revInter(target).mapNotNull { intersection(it, Long.MIN_VALUE..<instruct.compared)  }
                    val unMatched = target.mapNotNull { intersection(it, instruct.compared..Long.MAX_VALUE) }
                    val searchList = merge(matched + unMatched)
                    findMatches(remaining, searchList)
                }
            }
        }
        is Instruction.Sub -> findMatches(remaining, instruct.revInter(target))
    }
}

private fun merge(ranges: List<LongRange>): List<LongRange> {
    val out = mutableListOf<LongRange>()
    for (r in ranges.sortedBy { it.first }) {
        val last = out.lastOrNull()
        if (last != null && r.first <= last.last + 1) out[out.size - 1] = last.first..maxOf(last.last, r.last)
        else out.add(r)
    }
    return out
}

fun intersection(range1: LongRange, range2: LongRange) : LongRange? {
    val left = maxOf(range1.first, range2.first)
    val right = minOf(range1.last, range2.last)
    if (right < left) return null
    return left..right
}

fun parse(input: String): List<Instruction> {
    val lines = input.lines()
    return lines.map { parseLine(it) }
}

fun parseLine(line: String): Instruction {
    val parts = line.split(" ")
    return when {
        parts.size == 9 -> {
            val remLine = parts.subList(0, 5).joinToString(" ")
            when (parts[7]) {
                "<" -> Instruction.ConditionalGreaterThan(parts[8].toLong(), OP.LESS_THAN, parseLine(remLine))
                ">" -> Instruction.ConditionalGreaterThan(parts[8].toLong(), OP.GREATER_THAN, parseLine(remLine))
                else -> throw IllegalArgumentException("unexpected operation $parts")
            }
        }
        parts[3] == "+" -> Instruction.Add(parts[4].toLong())
        parts[3] == "-" -> Instruction.Sub(parts[2].toLong())
        else -> throw IllegalArgumentException("unexpected operation $parts")
    }
}
