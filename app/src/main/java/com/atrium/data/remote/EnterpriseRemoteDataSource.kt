package com.atrium.data.remote

import com.atrium.domain.model.Cashier
import com.atrium.domain.model.Enterprise
import com.atrium.domain.model.Local

interface EnterpriseRemoteDataSource {
    suspend fun getEnterprise(id: Int): Result<Enterprise>
    suspend fun getLocals(enterpriseId: Int): Result<List<Local>>
    suspend fun getCashiers(localId: Int): Result<List<Cashier>>
}
