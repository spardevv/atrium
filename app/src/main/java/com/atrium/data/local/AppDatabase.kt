package com.atrium.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.atrium.data.local.dao.CashierDao
import com.atrium.data.local.dao.CategoryDao
import com.atrium.data.local.dao.EnterpriseDao
import com.atrium.data.local.dao.LocalDao
import com.atrium.data.local.dao.ProductDao
import com.atrium.data.local.dao.UserDao
import com.atrium.data.local.entity.CashierEntity
import com.atrium.data.local.entity.CategoryEntity
import com.atrium.data.local.entity.EnterpriseEntity
import com.atrium.data.local.entity.LocalEntity
import com.atrium.data.local.entity.ProductEntity
import com.atrium.data.local.entity.UserEntity

@Database(
    entities = [
        UserEntity::class,
        EnterpriseEntity::class,
        LocalEntity::class,
        CashierEntity::class,
        CategoryEntity::class,
        ProductEntity::class
    ],
    version = 4,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun enterpriseDao(): EnterpriseDao
    abstract fun localDao(): LocalDao
    abstract fun cashierDao(): CashierDao
    abstract fun categoryDao(): CategoryDao
    abstract fun productDao(): ProductDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "atrium_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
