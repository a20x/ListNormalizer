package com.example.myapplication

import kotlin.random.Random

class Normalize {
    fun generateList(size: Int, min: Int = 0, max: Int = 100): List<Int> =
        if (size > 0) {
            List(size) {
                Random.nextInt(min, max + 1)
            }
        } else {
            emptyList()
        }

    fun normalizeByMaxElement(input: List<Int>): Pair<Int, List<Double>> {
        val maxElement = input.maxOrNull() ?: 0
        return if (maxElement == 0) {
            maxElement to emptyList()
        }
        else {
            maxElement to input.map { it.toDouble() / maxElement }
        }
    }
}