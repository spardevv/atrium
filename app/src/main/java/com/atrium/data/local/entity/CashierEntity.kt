package com.atrium.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

import com.atrium.domain.model.Cashier

@Entity(tableName = "cashier")
data class CashierEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val open: Boolean,
    val attendant: String,
    val localId: Int
)

fun CashierEntity.toDomain() = Cashier(
    id = id,
    name = name,
    open = open,
    attendant = attendant,
    localId = localId
)

fun Cashier.toEntity() = CashierEntity(
    id = id,
    name = name,
    open = open,
    attendant = attendant,
    localId = localId
)
