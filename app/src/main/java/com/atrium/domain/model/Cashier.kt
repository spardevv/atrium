package com.atrium.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Cashier(
    val id: Int,
    val name: String,
    val open: Boolean,
    val userId: Int,
    val localId: Int,
    val attendant: String,
    val openedAt: String?,
    val closedAt: String?
)
