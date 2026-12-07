package day07

import utils.readResource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day07Test {

    private val ex1 = readResource("/day07/ex1.txt")
    private val input = readResource("/day07/input.txt")

    @Test
    fun `part 1 example 1`() {
        assertEquals("10185,13797", part1(ex1))
    }

    @Test
    fun `part 1`() {
        assertEquals("19350,11895", part1(input))
    }

    @Test
    fun `part 2`() {
        assertEquals("12949,12233", part2(input))
    }
}
