package day03

import utils.readResource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day03Test {

    private val input = readResource("/day03/input.txt")

    @Test
    fun `part 1 example 1`() {
        assertEquals(1L, part1(readResource("/day03/ex1.txt")))
    }

    @Test
    fun `part 1 example 2`() {
        assertEquals(1L, part1(readResource("/day03/ex2.txt")))
    }

    @Test
    fun `part 1 example 3`() {
        assertEquals(2L, part1(readResource("/day03/ex3.txt")))
    }

    @Test
    fun `part 1 example 4`() {
        assertEquals(5L, part1(readResource("/day03/ex4.txt")))
    }

    @Test
    fun `part 1 example 5`() {
        assertEquals(30L, part1(readResource("/day03/ex5.txt")))
    }

    @Test
    fun `part 1`() {
        assertEquals(340L, part1(input))
    }
}
