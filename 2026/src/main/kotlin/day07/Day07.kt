package day07

import com.microsoft.z3.BoolExpr
import com.microsoft.z3.Context
import com.microsoft.z3.RatNum
import com.microsoft.z3.RealExpr
import com.microsoft.z3.Status

internal data class Z3Point(val x: RealExpr, val y: RealExpr) {
    companion object {
        fun from(ctx: Context, name: String): Z3Point {
            val x = ctx.mkRealConst("$name.x")
            val y = ctx.mkRealConst("$name.y")
            return Z3Point(x, y)
        }
    }
}

internal sealed interface Command {
    fun toZ3Constraints(ctx: Context, key: String) : List<BoolExpr>

    data class ExactPoint(val x: Int, val y: Int) : Command {
        override fun toZ3Constraints(
            ctx: Context,
            key: String
        ): List<BoolExpr> {
            val p = Z3Point.from(ctx, key)

            return listOf(
                ctx.mkEq(p.x, ctx.mkInt(x)),
                ctx.mkEq(p.y, ctx.mkInt(y)),
            )
        }
    }

    data class RelativePoint(val from: String, val xDiff: Int, val yDiff: Int) : Command {
        override fun toZ3Constraints(
            ctx: Context,
            key: String
        ): List<BoolExpr> {
            val p = Z3Point.from(ctx, key)

            val other = Z3Point.from(ctx, from)
            return listOf(
                ctx.mkEq(p.x, ctx.mkAdd(other.x, ctx.mkInt(xDiff))),
                ctx.mkEq(p.y, ctx.mkAdd(other.y, ctx.mkInt(yDiff))),
            )
        }
    }

    data class BetweenPoint(val a: String, val b: String) : Command {
        override fun toZ3Constraints(
            ctx: Context,
            key: String
        ): List<BoolExpr> {
            val p = Z3Point.from(ctx, key)
            val a = Z3Point.from(ctx, a)
            val b = Z3Point.from(ctx, b)

            return listOf(
                ctx.mkEq(ctx.mkMul(ctx.mkInt(2), p.x), ctx.mkAdd(a.x, b.x)),
                ctx.mkEq(ctx.mkMul(ctx.mkInt(2), p.y), ctx.mkAdd(a.y, b.y)),
            )
        }
    }
}

fun part1(input: String) = solve(input, "SHOVEL")
fun part2(input: String) = solve(input, "X")

private fun solve(input: String, target: String) : String {
    val instructions = parseInput(input)
    val ctx = Context()
    val solver = ctx.mkSolver()
    instructions.forEach { (k, command) ->
        val constraints = command.toZ3Constraints(ctx, k)
        solver.add(*constraints.toTypedArray())
    }
    val status = solver.check()
    check(status == Status.SATISFIABLE) { "Solver returned $status" }

    val model = solver.model
    val targetPoint = Z3Point.from(ctx, target)
    val tx = model.eval(targetPoint.x, true) as RatNum
    val ty = model.eval(targetPoint.y, true) as RatNum

    return "${tx.numerator},${ty.numerator}"
}

private fun parseInput(input: String): List<Pair<String, Command>>{
    val lines = input.lines()
    return lines.map {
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
