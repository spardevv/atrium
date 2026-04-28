package com.atrium.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.atrium.data.local.entity.LocalEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LocalDao {
    @Query("SELECT * FROM local WHERE enterpriseId = :enterpriseId")
    fun getLocalsByEnterprise(enterpriseId: Int): Flow<List<LocalEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLocals(locals: List<LocalEntity>)
}
