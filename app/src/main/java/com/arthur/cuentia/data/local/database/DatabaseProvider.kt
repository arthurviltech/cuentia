package com.arthur.cuentia.data.local.database

import android.content.Context
import androidx.room.Room

object DatabaseProvider {
    @Volatile
    private var INSTANCE: CuentiaDatabase? = null

    fun getDatabase(context: Context): CuentiaDatabase {
        return INSTANCE ?: synchronized(this) {
            INSTANCE ?: Room.databaseBuilder(
                context.applicationContext,
                CuentiaDatabase::class.java,
                "cuentia.db"
            ).build().also { INSTANCE = it }
        }
    }
}