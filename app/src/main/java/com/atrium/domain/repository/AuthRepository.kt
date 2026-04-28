package com.atrium.domain.repository

import com.atrium.domain.model.User
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun login(username: String, password: String): Result<User>
    fun getLoggedUser(): Flow<User?>
    suspend fun logout()
}
