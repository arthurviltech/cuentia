package com.arthur.cuentia.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.arthur.cuentia.data.local.dao.AccountDao
import com.arthur.cuentia.data.local.dao.CategoryDao
import com.arthur.cuentia.data.local.dao.LocalSpaceDao
import com.arthur.cuentia.data.local.dao.SubcategoryDao
import com.arthur.cuentia.data.local.entity.AccountEntity
import com.arthur.cuentia.data.local.entity.CategoryEntity
import com.arthur.cuentia.data.local.entity.LocalSpaceEntity
import com.arthur.cuentia.data.local.entity.SubcategoryEntity

@Database(
    entities = [
        LocalSpaceEntity::class,
        AccountEntity::class,
        CategoryEntity::class,
        SubcategoryEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class CuentiaDatabase : RoomDatabase() {
    abstract fun localSpaceDao(): LocalSpaceDao
    abstract fun accountDao(): AccountDao
    abstract fun categoryDao(): CategoryDao
    abstract fun subcategoryDao(): SubcategoryDao
}