package com.arthur.cuentia.data.local.database

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase

object DatabaseProvider {
    @Volatile
    private var INSTANCE: CuentiaDatabase? = null

    fun getDatabase(context: Context): CuentiaDatabase {
        return INSTANCE ?: synchronized(this) {
            INSTANCE ?: createBuilder(context).build().also { INSTANCE = it }
        }
    }

    internal fun createBuilder(
        context: Context,
        name: String = "cuentia.db"
    ): RoomDatabase.Builder<CuentiaDatabase> =
        Room.databaseBuilder(context.applicationContext, CuentiaDatabase::class.java, name)
            .addMigrations(CuentiaDatabase.MIGRATION_1_2)
            .addCallback(CuentiaDatabase.SEED_DEFAULT_CATEGORIES)
}