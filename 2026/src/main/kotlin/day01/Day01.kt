package day01

import java.util.PriorityQueue

data class Entry(val x: Long, val freq: Int)

fun part1(input: String): Long  {
    val ids = input.lines().map { it.toLong() }
    val idsByFrequency = ids.groupingBy { it }.eachCount()

    val k = 3
    val heap = PriorityQueue<Entry>( compareBy { it.freq } )
    for ((id, f) in idsByFrequency) {
        heap.add(Entry(id, f))
        while (heap.size > k) {
            heap.poll()
        }
    }

    val e1 = heap.poll()
    val e2 = heap.poll()
    val e3 = heap.poll()

    return e1.x * e2.x * e3.x
}

fun part2(input: String): Long = 0L
