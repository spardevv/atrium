package com.atrium.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.atrium.domain.model.Product

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val image: String?,
    val price: Double,
    val categoryId: Int,
    val localId: Int,
    val active: Boolean,
    val createdAt: String
)

fun ProductEntity.toDomain() = Product(
    id = id,
    name = name,
    image = image,
    price = price,
    categoryId = categoryId,
    localId = localId,
    active = active,
    createdAt = createdAt
)

fun Product.toEntity() = ProductEntity(
    id = id,
    name = name,
    image = image,
    price = price,
    categoryId = categoryId,
    localId = localId,
    active = active,
    createdAt = createdAt
)
