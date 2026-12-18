package com.arthur.cuentia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.arthur.cuentia.data.local.database.DatabaseProvider
import com.arthur.cuentia.data.repository.CatalogRepository
import com.arthur.cuentia.ui.theme.CuentiaTheme
import kotlinx.coroutines.launch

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
                    SpacesQuickTestScreen(
                        repository = repository,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun SpacesQuickTestScreen(
    repository: CatalogRepository,
    modifier: Modifier = Modifier
) {
    val spaces by repository.observeSpaces().collectAsState(initial = emptyList())
    val scope = rememberCoroutineScope()
    var name by remember { mutableStateOf("") }
    var errorMsg by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Cuentia — Espacios", style = MaterialTheme.typography.headlineSmall)

        OutlinedTextField(
            value = name,
            onValueChange = {
                name = it
                errorMsg = null
            },
            label = { Text("Nombre del espacio") },
            modifier = Modifier.fillMaxWidth(),
            isError = errorMsg != null
        )

        if (errorMsg != null) {
            Text(text = errorMsg!!, color = MaterialTheme.colorScheme.error)
        }

        Button(
            onClick = {
                scope.launch {
                    val result = repository.createSpace(name, System.currentTimeMillis())
                    result
                        .onSuccess { name = "" }
                        .onFailure { errorMsg = it.message ?: "Error al guardar" }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar espacio")
        }

        HorizontalDivider()

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(spaces, key = { it.id }) { space ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(space.name, style = MaterialTheme.typography.titleMedium)
                        Text("ID: ${space.id}", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}