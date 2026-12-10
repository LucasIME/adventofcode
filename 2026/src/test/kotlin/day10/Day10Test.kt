package day10

import utils.readResource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day10Test {

    private val example = readResource("/day10/ex1.txt")
    private val input = readResource("/day10/input.txt")

    @Test
    fun `part 1 example`() {
        assertEquals(48384L, part1(example))
    }

    @Test
    fun `part 1`() {
        assertEquals(49312972800L, part1(input))
    }

    @Test
    fun `part 2 example`() {
        assertEquals(11424, part2(example))
    }

    @Test
    fun `part 2`() {
        assertEquals(1345225728L, part2(input))
    }
}
