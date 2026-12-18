package com.arthur.cuentia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.arthur.cuentia.data.local.database.DatabaseProvider
import com.arthur.cuentia.data.repository.CatalogRepository
import com.arthur.cuentia.ui.catalog.CategoriesScreen
import com.arthur.cuentia.ui.catalog.SpacesAccountsScreen
import com.arthur.cuentia.ui.theme.CuentiaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val db = DatabaseProvider.getDatabase(this)
        val repository = CatalogRepository(
            db = db,
            spaceDao = db.localSpaceDao(),
            accountDao = db.accountDao(),
            categoryDao = db.categoryDao(),
            subcategoryDao = db.subcategoryDao()
        )

        enableEdgeToEdge()
        setContent {
            CuentiaTheme {
                var currentTab by remember { mutableIntStateOf(0) }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        NavigationBar {
                            NavigationBarItem(
                                selected = currentTab == 0,
                                onClick = { currentTab = 0 },
                                icon = {},
                                label = { Text("Cuentas") }
                            )
                            NavigationBarItem(
                                selected = currentTab == 1,
                                onClick = { currentTab = 1 },
                                icon = {},
                                label = { Text("Categorías") }
                            )
                        }
                    }
                ) { innerPadding ->
                    if (currentTab == 0) {
                        SpacesAccountsScreen(
                            repository = repository,
                            modifier = Modifier.padding(innerPadding)
                        )
                    } else {
                        CategoriesScreen(
                            repository = repository,
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                }
            }
        }
    }
}