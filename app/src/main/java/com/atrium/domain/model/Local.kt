package com.atrium.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Local(
    val id: Int,
    val name: String,
    val active: Boolean,
    val initialTime: String,
    val endTime: String,
    val enterpriseId: Int,
    val createdAt: String
)
