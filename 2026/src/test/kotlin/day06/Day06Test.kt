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
}
