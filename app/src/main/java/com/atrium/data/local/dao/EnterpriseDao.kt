package com.atrium.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.atrium.data.local.entity.EnterpriseEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface EnterpriseDao {
    @Query("SELECT * FROM enterprise WHERE id = :id")
    fun getEnterpriseById(id: Int): Flow<EnterpriseEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEnterprise(enterprise: EnterpriseEntity)
}
