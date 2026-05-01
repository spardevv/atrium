package com.atrium.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.atrium.domain.model.Category

@Entity(tableName = "category")
data class CategoryEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val image: String?,
    val localId: Int
)

fun CategoryEntity.toDomain() = Category(
    id = id,
    name = name,
    image = image,
    localId = localId
)

fun Category.toEntity() = CategoryEntity(
    id = id,
    name = name,
    image = image,
    localId = localId
)
