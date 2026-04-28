package com.atrium.data.remote

import com.atrium.domain.model.User

class RealAuthRemoteDataSource : AuthRemoteDataSource {
    override suspend fun login(username: String, password: String): Result<User> {
        // Aqui seria a implementação real com Retrofit/Ktor
        return Result.failure(Exception("API Real não implementada ainda"))
    }
}
