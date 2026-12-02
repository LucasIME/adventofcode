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
        assertEquals(3743L, part1(input))
    }

    @Test
    fun `part 2 example 0`() {
        assertEquals(32L, part2("rybryb"))
    }

    @Test
    fun `part 2 example 1`() {
        assertEquals(33L, part2("vrvbvg"))
    }

    @Test
    fun `part 2 example 2`() {
        assertEquals(55L, part2("groovyyoyo"))
    }

    @Test
    fun `part 2 example 3`() {
        assertEquals(103L, part2("roygbvroygbvroygbv"))
    }

    @Test
    fun `part 2`() {
        assertEquals(6241L, part2(input))
    }
}
