package day06

import utils.readResource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day06Test {

    private val ex1 = readResource("/day06/ex1.txt")
    private val input = readResource("/day06/input.txt")

    @Test
    fun `part 1 example 1`() {
        assertEquals(6L, part1(ex1))
    }

    @Test
    fun `part 1`() {
        assertEquals(1500L, part1(input))
    }

    @Test
    fun `part 2 example 1`() {
        assertEquals(
            "12,22", part2(
                ex1,
                refPoints = mapOf(
                    1 to Point(11, 20),
                    2 to Point(10, 22),
                    3 to Point(12, 20),
                ),
                target = 7
            )
        )
    }

    @Test
    fun `part 2`() {
        assertEquals(
            "27,44", part2(
                input,
                refPoints = mapOf(
                    1 to Point(47, 30),
                    2 to Point(29, 59),
                    3 to Point(56, 35),
                ),
                target = 2026
            )
        )
    }
}
