package day08

import utils.readResource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day08Test {

    private val example = readResource("/day08/ex1.txt")
    private val input = readResource("/day08/input.txt")

    @Test
    fun `part 1 example`() {
        assertEquals("dceacbed", part1(example))
    }

    @Test
    fun `part 1`() {
        assertEquals("ckscvtksgnvtkwks", part1(input))
    }

    @Test
    fun `part 2 example`() {
        assertEquals("edebcaac", part2(example))
    }

    @Test
    fun `part 2`() {
        assertEquals("kwcgnvvcsgnvtkwc", part2(input))
    }
}
