package day09

import utils.readResource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day09Test {

    private val example = readResource("/day09/ex1.txt")
    private val input = readResource("/day09/input.txt")

    @Test
    fun `part 1 example`() {
        assertEquals(290521L, part1(example))
    }

    @Test
    fun `part 1 example 2`() {
        assertEquals(50104L, part1(readResource("/day09/ex2.txt")))
    }

    @Test
    fun `part 1 example 3`() {
        assertEquals(1853455L, part1(readResource("/day09/ex3.txt")))
    }

    @Test
    fun `part 1`() {
        assertEquals(8072985006L, part1(input))
    }
}
