package day04

import utils.readResource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day04Test {

    private val input = readResource("/day04/input.txt")

    @Test
    fun `part 1 example 1`() {
        assertEquals(16L, part1(readResource("/day04/ex1.txt")))
    }

    @Test
    fun `part 1`() {
        assertEquals(8119L, part1(input))
    }
}
