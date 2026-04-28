package com.atrium.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Enterprise(
    val id: Int,
    val name: String,
    val logo: String,
    val createdAt: String
)
