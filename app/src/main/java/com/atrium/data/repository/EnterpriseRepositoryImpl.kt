package com.atrium.data.repository

import com.atrium.data.local.dao.CashierDao
import com.atrium.data.local.dao.CategoryDao
import com.atrium.data.local.dao.ProductDao
import com.atrium.data.local.entity.toDomain
import com.atrium.data.local.entity.toEntity
import com.atrium.data.remote.EnterpriseRemoteDataSource
import com.atrium.data.util.ImageStorageManager
import com.atrium.domain.model.Cashier
import com.atrium.domain.model.Category
import com.atrium.domain.model.Product
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class EnterpriseRepositoryImpl(
    private val remoteDataSource: EnterpriseRemoteDataSource,
    private val categoryDao: CategoryDao,
    private val productDao: ProductDao,
    private val cashierDao: CashierDao,
    private val imageStorageManager: ImageStorageManager
) {
    suspend fun syncData(localId: Int) {
        // Sync images first or alongside data
        val imagesResult = remoteDataSource.getImagesZip(localId)
        if (imagesResult.isSuccess) {
            imagesResult.getOrThrow().use { inputStream ->
                imageStorageManager.saveImagesFromZip(inputStream)
            }
        }

        val categoriesResult = remoteDataSource.getCategories(localId)
        if (categoriesResult.isSuccess) {
            categoryDao.insertCategories(categoriesResult.getOrThrow().map { it.toEntity() })
        }
        
        val productsResult = remoteDataSource.getProducts(localId)
        if (productsResult.isSuccess) {
            productDao.insertProducts(productsResult.getOrThrow().map { it.toEntity() })
        }

        val cashiersResult = remoteDataSource.getCashiers(localId)
        if (cashiersResult.isSuccess) {
            cashierDao.insertCashiers(cashiersResult.getOrThrow().map { it.toEntity() })
        }
    }

    fun getCategories(localId: Int): Flow<List<Category>> {
        return categoryDao.getCategoriesByLocal(localId).map { list -> list.map { it.toDomain() } }
    }

    fun getProducts(localId: Int): Flow<List<Product>> {
        return productDao.getProductsByLocal(localId).map { list -> list.map { it.toDomain() } }
    }

    fun getOpenCashier(): Flow<Cashier?> {
        return cashierDao.getOpenCashier().map { it?.toDomain() }
    }
}
