package com.torquelab.autoservice.inventory.domain.model

import org.junit.Assert.*
import org.junit.Test

class StockAvailabilityTest {

    @Test
    fun stockGreaterThanRequiredIsSufficient() {
        val availability = StockAvailability(10, 5)

        assertTrue(availability.isSufficient)
        assertEquals(0, availability.missingQuantity)
    }

    @Test
    fun exactStockIsSufficient() {
        val availability = StockAvailability(5, 5)

        assertTrue(availability.isSufficient)
        assertEquals(0, availability.missingQuantity)
    }

    @Test
    fun insufficientStockReturnsMissingQuantity() {
        val availability = StockAvailability(3, 10)

        assertFalse(availability.isSufficient)
        assertEquals(7, availability.missingQuantity)
    }

    @Test
    fun zeroStockReturnsFullMissingQuantity() {
        val availability = StockAvailability(0, 5)

        assertFalse(availability.isSufficient)
        assertEquals(5, availability.missingQuantity)
    }

    @Test
    fun negativeAvailableQuantityIsRejected() {
        assertThrows(IllegalArgumentException::class.java) {
            StockAvailability(-1, 5)
        }
    }

    @Test
    fun zeroRequiredQuantityIsRejected() {
        assertThrows(IllegalArgumentException::class.java) {
            StockAvailability(5, 0)
        }
    }

    @Test
    fun negativeRequiredQuantityIsRejected() {
        assertThrows(IllegalArgumentException::class.java) {
            StockAvailability(5, -1)
        }
    }
}
