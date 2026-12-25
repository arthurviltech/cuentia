package com.arthur.cuentia

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.arthur.cuentia.data.local.database.DatabaseProvider
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.util.UUID

@RunWith(AndroidJUnit4::class)
class DefaultCategoriesTest {
    @Test
    fun newDatabaseSeedsIncomeAndExpenseCategoriesOnceWithStableIdsAndIcons() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val databaseName = "categories-test-${UUID.randomUUID()}.db"
        val database = DatabaseProvider.createBuilder(context, databaseName).build()

        val firstRead = database.categoryDao().getAllOnce()
        assertEquals(
            mapOf(
                ("INCOME" to "Bonos") to "redeem",
                ("INCOME" to "Devoluciones") to "keyboard_return",
                ("INCOME" to "Préstamos") to "handshake",
                ("INCOME" to "Rentas") to "home_work",
                ("INCOME" to "Sueldo") to "payments",
                ("INCOME" to "Otros") to "help_outline",
                ("INCOME" to "Reembolso") to "assignment_return",
                ("INCOME" to "Ahorro") to "savings",
                ("INCOME" to "Intereses") to "show_chart",
                ("EXPENSE" to "Alimentos") to "restaurant",
                ("EXPENSE" to "Despensa") to "shopping_basket",
                ("EXPENSE" to "Entretenimiento") to "movie",
                ("EXPENSE" to "Finanzas") to "account_balance_wallet",
                ("EXPENSE" to "Ropa y Calzado") to "checkroom",
                ("EXPENSE" to "Salud y Belleza") to "health_and_safety",
                ("EXPENSE" to "Servicios") to "receipt_long",
                ("EXPENSE" to "Transporte") to "directions_car",
                ("EXPENSE" to "Varios") to "shopping_cart",
                ("EXPENSE" to "Vivienda") to "home",
                ("EXPENSE" to "Viajes") to "luggage",
                ("EXPENSE" to "Otros") to "help_outline",
                ("EXPENSE" to "Apuestas") to "casino"
            ),
            firstRead.associate { (it.type to it.name) to it.iconKey }
        )
        assertTrue(firstRead.all { it.isActive })
        assertEquals(firstRead.map { it.id }.toSet().size, firstRead.size)

        val customizedCategory = firstRead.first().copy(name = "Categoria propia", isActive = false)
        database.categoryDao().update(customizedCategory)
        database.close()

        val reopenedDatabase = DatabaseProvider.createBuilder(context, databaseName).build()
        val afterReopen = reopenedDatabase.categoryDao().getAllOnce()
        assertEquals(firstRead.size, afterReopen.size)
        assertEquals(customizedCategory, reopenedDatabase.categoryDao().getById(customizedCategory.id))

        reopenedDatabase.close()
        context.deleteDatabase(databaseName)
    }
}
