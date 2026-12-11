package day11

import utils.readResource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day11Test {

    private val example = readResource("/day11/ex1.txt")
    private val input = readResource("/day11/input.txt")

    @Test
    fun `part 1 example`() {
        assertEquals(3545L, part1(example))
    }

    @Test
    fun `part 1`() {
        assertEquals(19499804L, part1(input))
    }

    @Test
    fun `part 2 example`() {
        assertEquals(40L, part2(example))
    }

    @Test
    fun `part 2`() {
        assertEquals(133737155209166L, part2(input))
    }
}
