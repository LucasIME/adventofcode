package day02

import utils.readResource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day02Test {

    private val input = readResource("/day02/input.txt")

    @Test
    fun `part 1 example 1`() {
        assertEquals(11L, part1("roygbv"))
    }

    @Test
    fun `part 1 example 2`() {
        assertEquals(30L, part1("vbgyor"))
    }

    @Test
    fun `part 1 example 3`() {
        assertEquals(35L, part1("vvvvvv"))
    }

    @Test
    fun `part 1`() {
        assertEquals(-1L, part1(input))
    }
}
