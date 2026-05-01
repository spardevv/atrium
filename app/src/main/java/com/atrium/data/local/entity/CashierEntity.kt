package com.atrium.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.atrium.domain.model.Cashier

@Entity(tableName = "cashier")
data class CashierEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val open: Boolean,
    val userId: Int,
    val localId: Int,
    val attendant: String,
    val openedAt: String?,
    val closedAt: String?
)

fun CashierEntity.toDomain() = Cashier(
    id = id,
    name = name,
    open = open,
    userId = userId,
    localId = localId,
    attendant = attendant,
    openedAt = openedAt,
    closedAt = closedAt
)

fun Cashier.toEntity() = CashierEntity(
    id = id,
    name = name,
    open = open,
    userId = userId,
    localId = localId,
    attendant = attendant,
    openedAt = openedAt,
    closedAt = closedAt
)
