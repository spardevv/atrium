package com.atrium.data.repository

import com.atrium.data.local.dao.UserDao
import com.atrium.data.local.entity.toDomain
import com.atrium.data.local.entity.toEntity
import com.atrium.data.remote.AuthRemoteDataSource
import com.atrium.domain.model.User
import com.atrium.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class AuthRepositoryImpl(
    private val remoteDataSource: AuthRemoteDataSource,
    private val userDao: UserDao
) : AuthRepository {

    override suspend fun login(username: String, password: String): Result<User> {
        val result = remoteDataSource.login(username, password)
        if (result.isSuccess) {
            result.getOrNull()?.let { user ->
                userDao.clearUser()
                userDao.insertUser(user.toEntity())
            }
        }
        return result
    }

    override fun getLoggedUser(): Flow<User?> {
        return userDao.getLoggedUser().map { it?.toDomain() }
    }

    override suspend fun logout() {
        userDao.clearUser()
    }
}
