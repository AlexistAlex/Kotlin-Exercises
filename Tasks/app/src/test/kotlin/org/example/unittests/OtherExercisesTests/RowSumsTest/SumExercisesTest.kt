package org.example.unittests.OtherExercisesTests.RowSumsTest

import org.junit.jupiter.api.Assertions.assertArrayEquals
import org.junit.jupiter.api.Test
import rowSums
import sumOfAnArray

class RowSumTest {
    @Test
    fun rowSumsTests() {
        assertArrayEquals(arrayOf(
            intArrayOf(1, 2, 3, 4, 10),
            intArrayOf(4, 1, 9, 2, 17),
            intArrayOf(1, 0, 0, 2, 3),
            ),
        arrayOf(
            intArrayOf(1, 2, 3, 4),
            intArrayOf(4, 1, 9, 2),
            intArrayOf(1, 0, 0, 2)
            )
        )    
    }
    
    @Test
    fun arraySumTest(){
        assertArrayEquals(intArrayOf(1, 2, 3, 4, 10), sumOfAnArray(intArrayOf(1, 2, 3, 4)))
    }
}