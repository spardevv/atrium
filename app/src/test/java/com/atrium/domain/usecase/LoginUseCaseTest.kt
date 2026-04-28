package com.atrium.domain.usecase

import com.atrium.domain.model.User
import com.atrium.domain.repository.AuthRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class LoginUseCaseTest {

    private val repository = mockk<AuthRepository>()
    private val loginUseCase = LoginUseCase(repository)

    @Test
    fun `when username is empty, should return failure`() = runBlocking {
        val result = loginUseCase("", "123456")
        assertTrue(result.isFailure)
        assertEquals("Usuário e senha não podem ser vazios", result.exceptionOrNull()?.message)
    }

    @Test
    fun `when password is empty, should return failure`() = runBlocking {
        val result = loginUseCase("admin", "")
        assertTrue(result.isFailure)
        assertEquals("Usuário e senha não podem ser vazios", result.exceptionOrNull()?.message)
    }

    @Test
    fun `when credentials are valid, should return success user`() = runBlocking {
        val mockUser = User(1, "admin", "ADMIN", 1, "2024-01-01")
        coEvery { repository.login("admin", "123456") } returns Result.success(mockUser)

        val result = loginUseCase("admin", "123456")

        assertTrue(result.isSuccess)
        assertEquals(mockUser, result.getOrNull())
    }
}
