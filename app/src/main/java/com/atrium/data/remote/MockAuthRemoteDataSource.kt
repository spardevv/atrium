package com.atrium.data.remote

import android.content.Context
import android.widget.Toast
import com.atrium.domain.model.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json

class MockAuthRemoteDataSource(private val context: Context) : AuthRemoteDataSource {

    override suspend fun login(username: String, password: String): Result<User> {
        withContext(Dispatchers.Main) {
            Toast.makeText(context, "Usando modo dev", Toast.LENGTH_SHORT).show()
        }
        delay(1500) // Simulate network delay
        return if (username == "admin" && password == "123456") {
            try {
                val jsonString = context.assets.open("mock_user.json").bufferedReader().use { it.readText() }
                val user = Json.decodeFromString<User>(jsonString)
                Result.success(user)
            } catch (e: Exception) {
                Result.failure(e)
            }
        } else {
            Result.failure(Exception("Credenciais inválidas (MOCK)"))
        }
    }
}
