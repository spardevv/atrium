package com.atrium.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.atrium.domain.model.User

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: Int,
    val username: String,
    val role: String,
    val enterpriseId: Int,
    val createdAt: String
)

fun UserEntity.toDomain() = User(
    id = id,
    username = username,
    role = role,
    enterpriseId = enterpriseId,
    createdAt = createdAt
)

fun User.toEntity() = UserEntity(
    id = id,
    username = username,
    role = role,
    enterpriseId = enterpriseId,
    createdAt = createdAt
)
