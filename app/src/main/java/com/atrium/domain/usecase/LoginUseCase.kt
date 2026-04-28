package com.atrium.domain.usecase

import com.atrium.domain.model.User
import com.atrium.domain.repository.AuthRepository

class LoginUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(username: String, password: String): Result<User> {
        if (username.isBlank() || password.isBlank()) {
            return Result.failure(Exception("Usuário e senha não podem ser vazios"))
        }
        return repository.login(username, password)
    }
}
