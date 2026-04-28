package com.atrium.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.atrium.data.local.dao.CashierDao
import com.atrium.data.local.dao.EnterpriseDao
import com.atrium.data.local.dao.LocalDao
import com.atrium.data.local.dao.UserDao
import com.atrium.data.local.entity.CashierEntity
import com.atrium.data.local.entity.EnterpriseEntity
import com.atrium.data.local.entity.LocalEntity
import com.atrium.data.local.entity.UserEntity

@Database(
    entities = [
        UserEntity::class,
        EnterpriseEntity::class,
        LocalEntity::class,
        CashierEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun enterpriseDao(): EnterpriseDao
    abstract fun localDao(): LocalDao
    abstract fun cashierDao(): CashierDao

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
