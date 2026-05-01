package com.atrium.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.atrium.data.local.entity.CashierEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CashierDao {
    @Query("SELECT * FROM cashier WHERE localId = :localId")
    fun getCashiersByLocal(localId: Int): Flow<List<CashierEntity>>

    @Query("SELECT * FROM cashier WHERE open = 1 LIMIT 1")
    fun getOpenCashier(): Flow<CashierEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCashiers(cashiers: List<CashierEntity>)
}
