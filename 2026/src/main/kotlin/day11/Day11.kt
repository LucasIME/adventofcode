package day11

enum class OP {
    GREATER_THAN,
    LESS_THAN
}

sealed interface Instruction {
    fun apply(acc: Long) : Long

    data class Add(val n: Long) : Instruction {
        override fun apply(acc: Long): Long {
            return acc + n
        }
    }

    data class Sub(val n: Long) : Instruction {
        override fun apply(acc: Long): Long {
            return n - acc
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
    }
}

fun part1(input: String): Long {
    val program : List<Instruction> = parse(input)
    println(program)
    var acc = 2026L
    for (instruction in program) {
        acc = instruction.apply(acc)
    }

    return acc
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
