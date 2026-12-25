package com.arthur.cuentia.data.local.database

import androidx.sqlite.db.SupportSQLiteDatabase
import com.arthur.cuentia.data.local.entity.CategoryEntity

internal object DefaultCategories {
    val incomes = listOf(
        CategoryEntity("f5373eb6-9811-4f36-a860-a61828743314", "Bonos", "INCOME", "redeem"),
        CategoryEntity("f5373eb6-9811-4f36-a860-a61828743315", "Devoluciones", "INCOME", "keyboard_return"),
        CategoryEntity("f5373eb6-9811-4f36-a860-a61828743316", "Préstamos", "INCOME", "handshake"),
        CategoryEntity("f5373eb6-9811-4f36-a860-a61828743317", "Rentas", "INCOME", "home_work"),
        CategoryEntity("f5373eb6-9811-4f36-a860-a61828743318", "Sueldo", "INCOME", "payments"),
        CategoryEntity("f5373eb6-9811-4f36-a860-a61828743319", "Otros", "INCOME", "help_outline"),
        CategoryEntity("f5373eb6-9811-4f36-a860-a61828743320", "Reembolso", "INCOME", "assignment_return"),
        CategoryEntity("f5373eb6-9811-4f36-a860-a61828743321", "Ahorro", "INCOME", "savings"),
        CategoryEntity("f5373eb6-9811-4f36-a860-a61828743322", "Intereses", "INCOME", "show_chart")
    )

    val expenses = listOf(
        CategoryEntity("f5373eb6-9811-4f36-a860-a61828743301", "Alimentos", "EXPENSE", "restaurant"),
        CategoryEntity("f5373eb6-9811-4f36-a860-a61828743302", "Despensa", "EXPENSE", "shopping_basket"),
        CategoryEntity("f5373eb6-9811-4f36-a860-a61828743303", "Entretenimiento", "EXPENSE", "movie"),
        CategoryEntity("f5373eb6-9811-4f36-a860-a61828743304", "Finanzas", "EXPENSE", "account_balance_wallet"),
        CategoryEntity("f5373eb6-9811-4f36-a860-a61828743305", "Ropa y Calzado", "EXPENSE", "checkroom"),
        CategoryEntity("f5373eb6-9811-4f36-a860-a61828743306", "Salud y Belleza", "EXPENSE", "health_and_safety"),
        CategoryEntity("f5373eb6-9811-4f36-a860-a61828743307", "Servicios", "EXPENSE", "receipt_long"),
        CategoryEntity("f5373eb6-9811-4f36-a860-a61828743308", "Transporte", "EXPENSE", "directions_car"),
        CategoryEntity("f5373eb6-9811-4f36-a860-a61828743309", "Varios", "EXPENSE", "shopping_cart"),
        CategoryEntity("f5373eb6-9811-4f36-a860-a61828743310", "Vivienda", "EXPENSE", "home"),
        CategoryEntity("f5373eb6-9811-4f36-a860-a61828743311", "Viajes", "EXPENSE", "luggage"),
        CategoryEntity("f5373eb6-9811-4f36-a860-a61828743312", "Otros", "EXPENSE", "help_outline"),
        CategoryEntity("f5373eb6-9811-4f36-a860-a61828743313", "Apuestas", "EXPENSE", "casino")
    )

    fun seed(database: SupportSQLiteDatabase) {
        (incomes + expenses).forEach { category ->
            database.execSQL(
                """
                INSERT OR IGNORE INTO categories (id, name, type, iconKey, isActive)
                VALUES (?, ?, ?, ?, ?)
                """.trimIndent(),
                arrayOf(
                    category.id,
                    category.name,
                    category.type,
                    category.iconKey,
                    if (category.isActive) 1 else 0
                )
            )
        }
    }
}
