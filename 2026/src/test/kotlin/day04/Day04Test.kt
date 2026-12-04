package day04

import utils.readResource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day04Test {

    private val ex1 = readResource("/day04/ex1.txt")
    private val ex2 = readResource("/day04/ex2.txt")
    private val input = readResource("/day04/input.txt")

    @Test
    fun `part 1 example 1`() {
        assertEquals(16L, part1(ex1))
    }

    @Test
    fun `part 1`() {
        assertEquals(8119L, part1(input))
    }

    @Test
    fun `part 2 example 1`() {
        assertEquals(16L, part2(ex2))
    }

    @Test
    fun `part 2`() {
        assertEquals(1610L, part2(input))
    }
}
