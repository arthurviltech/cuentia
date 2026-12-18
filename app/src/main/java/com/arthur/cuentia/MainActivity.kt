package com.arthur.cuentia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.arthur.cuentia.data.local.database.DatabaseProvider
import com.arthur.cuentia.data.repository.CatalogRepository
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
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SpacesAccountsScreen(
                        repository = repository,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}