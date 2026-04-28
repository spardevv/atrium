package com.atrium.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

import com.atrium.domain.model.Enterprise

@Entity(tableName = "enterprise")
data class EnterpriseEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val logo: String, // Path to image in storage
    val createdAt: String
)

fun EnterpriseEntity.toDomain() = Enterprise(
    id = id,
    name = name,
    logo = logo,
    createdAt = createdAt
)

fun Enterprise.toEntity() = EnterpriseEntity(
    id = id,
    name = name,
    logo = logo,
    createdAt = createdAt
)
