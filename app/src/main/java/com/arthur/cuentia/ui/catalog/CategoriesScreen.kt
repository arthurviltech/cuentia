package com.arthur.cuentia.ui.catalog

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.arthur.cuentia.data.repository.CatalogRepository
import com.arthur.cuentia.domain.model.CategoryType
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.launch

@Composable
fun CategoriesScreen(
    repository: CatalogRepository,
    modifier: Modifier = Modifier
) {
    val categories by repository.observeCategories().collectAsState(initial = emptyList())
    var selectedCategoryId by remember { mutableStateOf<String?>(null) }
    val activeCategoryId = selectedCategoryId ?: categories.firstOrNull()?.id

    val subcategories by remember(activeCategoryId) {
        if (activeCategoryId != null) repository.observeSubcategories(activeCategoryId)
        else flowOf(emptyList())
    }.collectAsState(initial = emptyList())

    val scope = rememberCoroutineScope()
    var newCategoryName by remember { mutableStateOf("") }
    var selectedType by remember { mutableStateOf(CategoryType.EXPENSE) }
    var newSubcategoryName by remember { mutableStateOf("") }
    var errorMsg by remember { mutableStateOf<String?>(null) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Cuentia — Categorías", style = MaterialTheme.typography.headlineSmall)
        }

        // --- Crear Categoría ---
        item {
            OutlinedTextField(
                value = newCategoryName,
                onValueChange = {
                    newCategoryName = it
                    errorMsg = null
                },
                label = { Text("Nueva categoría (ej. Comida, Salario)") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))

            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(CategoryType.entries.toList()) { type ->
                    FilterChip(
                        selected = selectedType == type,
                        onClick = { selectedType = type },
                        label = { Text(if (type == CategoryType.INCOME) "Ingreso" else "Gasto") }
                    )
                }
            }
            Spacer(Modifier.height(8.dp))

            Button(
                onClick = {
                    scope.launch {
                        repository.createCategory(
                            rawName = newCategoryName,
                            type = selectedType,
                            nowMillis = System.currentTimeMillis()
                        ).onSuccess { id ->
                            newCategoryName = ""
                            selectedCategoryId = id
                        }.onFailure { errorMsg = it.message }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Crear categoría")
            }
        }

        if (errorMsg != null) {
            item {
                Text(text = errorMsg!!, color = MaterialTheme.colorScheme.error)
            }
        }

        // --- Selector de Categorías ---
        item {
            Text("Categorías:", style = MaterialTheme.typography.titleMedium)
            if (categories.isEmpty()) {
                Text("Aún no hay categorías creadas.", style = MaterialTheme.typography.bodyMedium)
            } else {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(categories, key = { it.id }) { category ->
                        FilterChip(
                            selected = category.id == activeCategoryId,
                            onClick = { selectedCategoryId = category.id },
                            label = { Text("${category.name} (${if (category.type == "INCOME") "+" else "-"})") }
                        )
                    }
                }
            }
        }

        // --- Crear Subcategoría ---
        if (activeCategoryId != null) {
            item {
                HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                Text("Nueva subcategoría", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(8.dp))

                OutlinedTextField(
                    value = newSubcategoryName,
                    onValueChange = {
                        newSubcategoryName = it
                        errorMsg = null
                    },
                    label = { Text("Nombre (ej. Súper, Restaurantes)") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))

                Button(
                    onClick = {
                        scope.launch {
                            repository.createSubcategory(
                                categoryId = activeCategoryId,
                                rawName = newSubcategoryName,
                                nowMillis = System.currentTimeMillis()
                            ).onSuccess {
                                newSubcategoryName = ""
                                errorMsg = null
                            }.onFailure { errorMsg = it.message }
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Crear subcategoría")
                }
            }

            // --- Lista de Subcategorías ---
            item {
                Text("Subcategorías:", style = MaterialTheme.typography.titleMedium)
            }
            if (subcategories.isEmpty()) {
                item {
                    Text("No hay subcategorías en esta categoría.", style = MaterialTheme.typography.bodyMedium)
                }
            } else {
                items(subcategories, key = { it.id }) { sub ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = sub.name,
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }
        }
    }
}