package day01

import utils.readResource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day01Test {

    private val example = readResource("/day01/ex1.txt")
    private val input = readResource("/day01/input.txt")

    @Test
    fun `part 1 example`() {
        assertEquals(186276L, part1(example))
    }

    @Test
    fun `part 1`() {
        assertEquals(0L, part1(input))
    }

    @Test
    fun `part 2 example`() {
        assertEquals(0L, part2(example))
    }

    @Test
    fun `part 2`() {
        assertEquals(0L, part2(input))
    }
}
