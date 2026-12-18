package com.arthur.cuentia.data.repository

import androidx.room.withTransaction
import com.arthur.cuentia.data.local.dao.AccountDao
import com.arthur.cuentia.data.local.dao.CategoryDao
import com.arthur.cuentia.data.local.dao.LocalSpaceDao
import com.arthur.cuentia.data.local.dao.SubcategoryDao
import com.arthur.cuentia.data.local.database.CuentiaDatabase
import com.arthur.cuentia.data.local.entity.AccountEntity
import com.arthur.cuentia.data.local.entity.CategoryEntity
import com.arthur.cuentia.data.local.entity.LocalSpaceEntity
import com.arthur.cuentia.data.local.entity.SubcategoryEntity
import com.arthur.cuentia.domain.model.AccountType
import com.arthur.cuentia.domain.model.CatalogRules
import com.arthur.cuentia.domain.model.CategoryType
import kotlinx.coroutines.flow.Flow
import java.util.UUID

class CatalogRepository(
    private val db: CuentiaDatabase,
    private val spaceDao: LocalSpaceDao,
    private val accountDao: AccountDao,
    private val categoryDao: CategoryDao,
    private val subcategoryDao: SubcategoryDao
) {
    fun observeSpaces(): Flow<List<LocalSpaceEntity>> = spaceDao.observeAll()

    fun observeAccounts(spaceId: String): Flow<List<AccountEntity>> = accountDao.observeBySpace(spaceId)

    suspend fun createSpace(rawName: String, nowMillis: Long): Result<String> {
        val validName = CatalogRules.normalizeAndValidateName(rawName).getOrElse { return Result.failure(it) }
        val id = UUID.randomUUID().toString()
        spaceDao.insert(
            LocalSpaceEntity(
                id = id,
                name = validName,
                isActive = true,
                createdAt = nowMillis
            )
        )
        return Result.success(id)
    }

    suspend fun createAccount(
        spaceId: String,
        rawName: String,
        type: AccountType,
        openingBalanceMinor: Long,
        openingDate: String,
        allowNegativeBalance: Boolean,
        setAsDefault: Boolean,
        nowMillis: Long
    ): Result<String> {
        val validName = CatalogRules.normalizeAndValidateName(rawName).getOrElse { return Result.failure(it) }
        CatalogRules.validateInitialAccount(type, openingBalanceMinor, allowNegativeBalance)
            .getOrElse { return Result.failure(it) }

        val space = spaceDao.getById(spaceId)
            ?: return Result.failure(IllegalArgumentException("El espacio indicado no existe."))
        if (!space.isActive) {
            return Result.failure(IllegalStateException("No se pueden crear cuentas en un espacio inactivo."))
        }

        val id = UUID.randomUUID().toString()
        val effectiveAllowNegative = type != AccountType.CREDIT_CARD && allowNegativeBalance

        db.withTransaction {
            if (setAsDefault) {
                val currentAccounts = accountDao.getBySpaceOnce(spaceId)
                currentAccounts.filter { it.isDefault }.forEach { existing ->
                    accountDao.update(existing.copy(isDefault = false))
                }
            }
            accountDao.insert(
                AccountEntity(
                    id = id,
                    spaceId = spaceId,
                    name = validName,
                    type = type.name,
                    openingBalanceMinor = openingBalanceMinor,
                    openingDate = openingDate,
                    allowNegativeBalance = effectiveAllowNegative,
                    isActive = true,
                    isDefault = setAsDefault,
                    createdAt = nowMillis
                )
            )
        }
        return Result.success(id)
    }

    // Observa todas las categorías activas (puedes filtrar por tipo si lo necesitas)
    fun observeCategories(): Flow<List<CategoryEntity>> =
        categoryDao.observeAll()

    // Observa las subcategorías activas de una categoría específica
    fun observeSubcategories(categoryId: String): Flow<List<SubcategoryEntity>> =
        subcategoryDao.observeActiveByCategory(categoryId)

    suspend fun createCategory(
        rawName: String,
        type: CategoryType,
        nowMillis: Long
    ): Result<String> {
        val cleanName = CatalogRules.normalizeAndValidateName(rawName)
            .getOrElse { return Result.failure(it) }
        val id = UUID.randomUUID().toString()
        return runCatching {
            categoryDao.insert(
                CategoryEntity(
                    id = id,
                    name = cleanName,
                    type = type.name,
                    isActive = true
                )
            )
            id
        }
    }

    suspend fun createSubcategory(
        categoryId: String,
        rawName: String,
        nowMillis: Long
    ): Result<String> {
        val cleanName = CatalogRules.normalizeAndValidateName(rawName)
            .getOrElse { return Result.failure(it) }
        val id = UUID.randomUUID().toString()
        return runCatching {
            subcategoryDao.insert(
                SubcategoryEntity(
                    id = id,
                    categoryId = categoryId,
                    name = cleanName,
                    isActive = true
                )
            )
            id
        }
    }
}