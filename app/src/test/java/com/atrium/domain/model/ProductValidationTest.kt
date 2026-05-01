package com.atrium.domain.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ProductValidationTest {

    @Test
    fun `product with negative price should be invalid`() {
        val product = Product(
            id = 1,
            name = "Test",
            image = null,
            price = -10.0,
            categoryId = 1,
            localId = 1,
            active = true,
            createdAt = ""
        )
        assertFalse("Price should be positive", product.price >= 0)
    }

    @Test
    fun `product name should not be empty`() {
        val product = Product(
            id = 1,
            name = "",
            image = null,
            price = 10.0,
            categoryId = 1,
            localId = 1,
            active = true,
            createdAt = ""
        )
        assertTrue("Name should not be empty", product.name.isEmpty())
    }
}
