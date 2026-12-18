package com.arthur.cuentia.domain.model

enum class AccountType {
    CASH,
    BANK,
    OTHER_NON_CREDIT,
    CREDIT_CARD
}

enum class CategoryType {
    INCOME,
    EXPENSE
}

object CatalogRules {
    fun normalizeAndValidateName(rawName: String): Result<String> {
        val trimmed = rawName.trim()
        if (trimmed.isEmpty()) {
            return Result.failure(IllegalArgumentException("El nombre no puede estar vacío."))
        }
        if (trimmed.length > 100) {
            return Result.failure(IllegalArgumentException("El nombre no puede superar 100 caracteres."))
        }
        return Result.success(trimmed)
    }

    fun validateInitialAccount(
        type: AccountType,
        openingBalanceMinor: Long,
        allowNegativeBalance: Boolean
    ): Result<Unit> {
        if (type != AccountType.CREDIT_CARD && !allowNegativeBalance && openingBalanceMinor < 0L) {
            return Result.failure(
                IllegalArgumentException("El saldo inicial no puede ser negativo si no se permite saldo negativo.")
            )
        }
        return Result.success(Unit)
    }
}