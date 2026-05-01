package com.atrium.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

import com.atrium.domain.model.Local

@Entity(tableName = "local")
data class LocalEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val active: Boolean,
    val initialTime: String,
    val endTime: String,
    val enterpriseId: Int,
    val createdAt: String
)

fun LocalEntity.toDomain() = Local(
    id = id,
    name = name,
    active = active,
    initialTime = initialTime,
    endTime = endTime,
    enterpriseId = enterpriseId,
    createdAt = createdAt
)

fun Local.toEntity() = LocalEntity(
    id = id,
    name = name,
    active = active,
    initialTime = initialTime,
    endTime = endTime,
    enterpriseId = enterpriseId,
    createdAt = createdAt
)
