package com.atrium.data.remote

import com.atrium.domain.model.Cashier
import com.atrium.domain.model.Enterprise
import com.atrium.domain.model.Local

import com.atrium.domain.model.Category
import com.atrium.domain.model.Product
import java.io.InputStream

interface EnterpriseRemoteDataSource {
    suspend fun getEnterprise(id: Int): Result<Enterprise>
    suspend fun getLocals(enterpriseId: Int): Result<List<Local>>
    suspend fun getCashiers(localId: Int): Result<List<Cashier>>
    suspend fun getCategories(localId: Int): Result<List<Category>>
    suspend fun getProducts(localId: Int): Result<List<Product>>
    suspend fun getImagesZip(localId: Int): Result<InputStream>
}
