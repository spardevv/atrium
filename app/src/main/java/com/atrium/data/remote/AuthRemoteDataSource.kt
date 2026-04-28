package com.atrium.data.remote

import com.atrium.domain.model.User

interface AuthRemoteDataSource {
    suspend fun login(username: String, password: String): Result<User>
}
