package com.atrium.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Product(
    val id: Int,
    val name: String,
    val image: String?,
    val price: Double,
    val categoryId: Int,
    val localId: Int,
    val active: Boolean,
    val createdAt: String
)
