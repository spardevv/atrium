package com.atrium.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Cashier(
    val id: Int,
    val name: String,
    val open: Boolean,
    val attendant: String,
    val localId: Int
)
