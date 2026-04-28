package com.atrium.data.remote

import android.content.Context
import android.widget.Toast
import com.atrium.domain.model.Cashier
import com.atrium.domain.model.Enterprise
import com.atrium.domain.model.Local
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json

class MockEnterpriseRemoteDataSource(private val context: Context) : EnterpriseRemoteDataSource {

    private val json = Json { ignoreUnknownKeys = true }

    override suspend fun getEnterprise(id: Int): Result<Enterprise> {
        withContext(Dispatchers.Main) {
            Toast.makeText(context, "Usando modo dev", Toast.LENGTH_SHORT).show()
        }
        delay(500)
        return try {
            val jsonString = context.assets.open("mock_enterprise.json").bufferedReader().use { it.readText() }
            val enterprise = json.decodeFromString<Enterprise>(jsonString)
            Result.success(enterprise)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getLocals(enterpriseId: Int): Result<List<Local>> {
        delay(500)
        return try {
            val jsonString = context.assets.open("mock_locals.json").bufferedReader().use { it.readText() }
            val locals = json.decodeFromString<List<Local>>(jsonString)
            Result.success(locals.filter { it.enterpriseId == enterpriseId })
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getCashiers(localId: Int): Result<List<Cashier>> {
        delay(500)
        return try {
            val jsonString = context.assets.open("mock_cashiers.json").bufferedReader().use { it.readText() }
            val cashiers = json.decodeFromString<List<Cashier>>(jsonString)
            Result.success(cashiers.filter { it.localId == localId })
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
