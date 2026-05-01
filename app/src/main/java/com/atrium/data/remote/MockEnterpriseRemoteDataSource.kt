package com.atrium.data.remote

import android.content.Context
import android.widget.Toast
import com.atrium.domain.model.Cashier
import com.atrium.domain.model.Enterprise
import com.atrium.domain.model.Local
import com.atrium.domain.model.Category
import com.atrium.domain.model.Product
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import java.io.InputStream

import java.util.Locale

class MockEnterpriseRemoteDataSource(private val context: Context) : EnterpriseRemoteDataSource {

    private val json = Json { ignoreUnknownKeys = true }

    override suspend fun getImagesZip(localId: Int): Result<InputStream> {
        return try {
            // Even though it is named .tar.gz, we will treat it as a zip if the user 
            // specifically asked for zip extraction. 
            // In a real scenario, this would be a URL to a .zip file.
            Result.success(context.assets.open("images.tar.gz"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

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
            
            // Requisitos: Filtrar pelo local
            val processedCashiers = cashiers.filter { it.localId == localId }
            Result.success(processedCashiers)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getCategories(localId: Int): Result<List<Category>> {
        delay(500)
        return try {
            val jsonString = context.assets.open("mock_categories.json").bufferedReader().use { it.readText() }
            val categories = json.decodeFromString<List<Category>>(jsonString)
            Result.success(categories.filter { it.localId == localId })
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getProducts(localId: Int): Result<List<Product>> {
        delay(500)
        return try {
            val jsonString = context.assets.open("mock_products.json").bufferedReader().use { it.readText() }
            val products = json.decodeFromString<List<Product>>(jsonString)
            Result.success(products.filter { it.localId == localId })
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
