package com.arthur.cuentia.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.arthur.cuentia.data.local.entity.AccountEntity
import com.arthur.cuentia.data.local.entity.CategoryEntity
import com.arthur.cuentia.data.local.entity.LocalSpaceEntity
import com.arthur.cuentia.data.local.entity.SubcategoryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LocalSpaceDao {
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(space: LocalSpaceEntity)

    @Update
    suspend fun update(space: LocalSpaceEntity)

    @Query("SELECT * FROM local_spaces ORDER BY createdAt ASC")
    fun observeAll(): Flow<List<LocalSpaceEntity>>

    @Query("SELECT * FROM local_spaces WHERE isActive = 1 ORDER BY createdAt ASC")
    fun observeActive(): Flow<List<LocalSpaceEntity>>

    @Query("SELECT * FROM local_spaces WHERE id = :id LIMIT 1")
    suspend fun getById(id: String): LocalSpaceEntity?
}

@Dao
interface AccountDao {
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(account: AccountEntity)

    @Update
    suspend fun update(account: AccountEntity)

    @Query("SELECT * FROM accounts WHERE spaceId = :spaceId ORDER BY createdAt ASC")
    fun observeBySpace(spaceId: String): Flow<List<AccountEntity>>

    @Query("SELECT * FROM accounts WHERE id = :id LIMIT 1")
    suspend fun getById(id: String): AccountEntity?

    @Query("SELECT * FROM accounts WHERE spaceId = :spaceId")
    fun getBySpaceOnce(spaceId: String): List<AccountEntity>
}

@Dao
interface CategoryDao {
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(category: CategoryEntity)

    @Update
    suspend fun update(category: CategoryEntity)

    @Query("SELECT * FROM categories ORDER BY name COLLATE NOCASE ASC")
    fun observeAll(): Flow<List<CategoryEntity>>

    @Query("SELECT * FROM categories ORDER BY name COLLATE NOCASE ASC")
    suspend fun getAllOnce(): List<CategoryEntity>

    @Query("SELECT * FROM categories WHERE type = :type AND isActive = 1 ORDER BY name COLLATE NOCASE ASC")
    fun observeActiveByType(type: String): Flow<List<CategoryEntity>>

    @Query("SELECT * FROM categories WHERE id = :id LIMIT 1")
    suspend fun getById(id: String): CategoryEntity?
}

@Dao
interface SubcategoryDao {
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(subcategory: SubcategoryEntity)

    @Update
    suspend fun update(subcategory: SubcategoryEntity)

    @Query("SELECT * FROM subcategories WHERE categoryId = :categoryId ORDER BY name COLLATE NOCASE ASC")
    fun observeByCategory(categoryId: String): Flow<List<SubcategoryEntity>>

    @Query("SELECT * FROM subcategories WHERE categoryId = :categoryId AND isActive = 1 ORDER BY name COLLATE NOCASE ASC")
    fun observeActiveByCategory(categoryId: String): Flow<List<SubcategoryEntity>>

    @Query("SELECT * FROM subcategories WHERE id = :id LIMIT 1")
    suspend fun getById(id: String): SubcategoryEntity?
}