package day05

import utils.readResource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day05Test {

    private val ex1 = readResource("/day05/ex1.txt")
    private val input = readResource("/day05/input.txt")

    @Test
    fun `part 1 example 1`() {
        assertEquals(4268L, part1(ex1))
    }

    @Test
    fun `part 1`() {
        assertEquals(27059L, part1(input))
    }

    @Test
    fun `part 2 example 1`() {
        assertEquals(35332647L, part2(ex1))
    }

    @Test
    fun `part 2`() {
        assertEquals(41879145L, part2(input))
    }
}
