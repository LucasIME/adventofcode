package day05

sealed interface Command {

    fun applyTo(target: Long): Long

    data class Press(val n: Int) : Command {
        override fun applyTo(target: Long): Long {
            return target * 10 + n
        }
    }

    data class Mult(val n: Int) : Command {
        override fun applyTo(target: Long): Long {
            return target * n
        }
    }

    data class Div(val n: Int) : Command {
        override fun applyTo(target: Long): Long {
            return target / n
        }
    }

    data class Replace(val a: Long, val b: Long) : Command {
        override fun applyTo(target: Long): Long {
            if (target == 0L) {
                return if (a == 0L) b else 0
            }
            val digits = mutableListOf<Long>()
            var cur = target
            while (cur > 0) {
                var digit = cur % 10
                digit = if (digit == a) b else digit
                digits.add(digit)
                cur /= 10
            }

            var out = 0L
            digits.reversed().forEach { out = 10 * out + it }

            return out
        }
    }

    object Oct : Command {
        override fun applyTo(target: Long): Long {
            val octString = target.toString(8)
            return octString.toLong()
        }
    }

    object Backspace : Command {
        override fun applyTo(target: Long): Long {
            return target / 10
        }
    }
}

private fun parseCommands(input: String): List<Command> {
    val entries = input.split(" ")
    return entries.map(::parseSingleCommand)
}

private fun parseSingleCommand(command: String): Command {
    val stripped = command.removeSurrounding("[", "]")
    return when {
        stripped.length == 1 -> Command.Press(stripped[0].toString().toInt())
        stripped[0] == '*' -> Command.Mult(stripped[1].toString().toInt())
        stripped[0] == '/' -> Command.Div(stripped[1].toString().toInt())
        stripped.length == 4 && stripped[2] == '>' -> Command.Replace(
            stripped[0].toString().toLong(),
            stripped[3].toString().toLong()
        )

        stripped == "oct" -> Command.Oct
        stripped == "bksp" -> Command.Backspace
        else -> throw IllegalArgumentException(stripped)
    }
}

fun part1(input: String) = solve(input, 3)

fun part2(input: String) = solve(input, null)

private fun solve(input: String, limit: Int?): Long {
    val commands = parseCommands(input)
    val explored = explore(0, commands, limit)
    return explored.sum()
}

private fun explore(n: Long, commands: List<Command>, limit: Int?): Set<Long> {
    val seen = mutableSetOf<Long>()

    val q = ArrayDeque<Pair<Long, Int>>()
    q.add(n to 0)

    while (q.isNotEmpty()) {
        val (curN, curLevel) = q.removeFirst()
        seen.add(curN)

        if (limit != null && curLevel == limit) continue

        for (c in commands) {
            val newV = c.applyTo(curN)
            if (newV < 10_000L && newV !in seen) {
                q.add(newV to curLevel + 1)
            }
        }
    }

    return seen
}

