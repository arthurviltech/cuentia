package com.arthur.cuentia.ui.catalog

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.arthur.cuentia.data.local.entity.AccountEntity
import com.arthur.cuentia.data.local.entity.LocalSpaceEntity
import com.arthur.cuentia.data.repository.CatalogRepository
import com.arthur.cuentia.domain.model.AccountType
import kotlinx.coroutines.launch
import java.time.LocalDate
import kotlin.math.roundToLong

@Composable
fun SpacesAccountsScreen(
    repository: CatalogRepository,
    modifier: Modifier = Modifier
) {
    val spaces by repository.observeSpaces().collectAsState(initial = emptyList())
    var selectedSpaceId by remember { mutableStateOf<String?>(null) }
    val activeSpaceId = selectedSpaceId ?: spaces.firstOrNull()?.id

    val accounts by remember(activeSpaceId) {
        if (activeSpaceId != null) repository.observeAccounts(activeSpaceId)
        else kotlinx.coroutines.flow.flowOf(emptyList())
    }.collectAsState(initial = emptyList())

    val scope = rememberCoroutineScope()
    var newSpaceName by remember { mutableStateOf("") }
    var errorMsg by remember { mutableStateOf<String?>(null) }

    var newAccountName by remember { mutableStateOf("") }
    var newAccountBalance by remember { mutableStateOf("0.00") }
    var selectedType by remember { mutableStateOf(AccountType.CASH) }
    var allowNegative by remember { mutableStateOf(true) }
    var isDefault by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Cuentia — Espacios y Cuentas", style = MaterialTheme.typography.headlineSmall)
        }

        // --- Crear Espacio ---
        item {
            OutlinedTextField(
                value = newSpaceName,
                onValueChange = {
                    newSpaceName = it
                    errorMsg = null
                },
                label = { Text("Nuevo espacio (ej. Personal, Casa)") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            Button(
                onClick = {
                    scope.launch {
                        repository.createSpace(newSpaceName, System.currentTimeMillis())
                            .onSuccess { id ->
                                newSpaceName = ""
                                selectedSpaceId = id
                            }
                            .onFailure { errorMsg = it.message }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Crear espacio")
            }
        }

        if (errorMsg != null) {
            item {
                Text(text = errorMsg!!, color = MaterialTheme.colorScheme.error)
            }
        }

        // --- Selector de Espacios ---
        item {
            Text("Espacios:", style = MaterialTheme.typography.titleMedium)
            if (spaces.isEmpty()) {
                Text("Aún no hay espacios creados.", style = MaterialTheme.typography.bodyMedium)
            } else {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(spaces, key = { it.id }) { space ->
                        FilterChip(
                            selected = space.id == activeSpaceId,
                            onClick = { selectedSpaceId = space.id },
                            label = { Text(space.name) }
                        )
                    }
                }
            }
        }

        // --- Crear Cuenta en el espacio seleccionado ---
        if (activeSpaceId != null) {
            item {
                HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                Text("Nueva cuenta en espacio seleccionado", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(8.dp))

                OutlinedTextField(
                    value = newAccountName,
                    onValueChange = {
                        newAccountName = it
                        errorMsg = null
                    },
                    label = { Text("Nombre de la cuenta") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))

                OutlinedTextField(
                    value = newAccountBalance,
                    onValueChange = { newAccountBalance = it },
                    label = { Text("Saldo inicial (o deuda inicial si es tarjeta)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))

                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(AccountType.entries) { type ->
                        FilterChip(
                            selected = selectedType == type,
                            onClick = { selectedType = type },
                            label = { Text(type.label()) }
                        )
                    }
                }

                if (selectedType != AccountType.CREDIT_CARD) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = allowNegative, onCheckedChange = { allowNegative = it })
                        Text("Permitir saldo negativo")
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = isDefault, onCheckedChange = { isDefault = it })
                    Text("Cuenta predeterminada del espacio")
                }

                Button(
                    onClick = {
                        val minor = parseToMinorUnits(newAccountBalance)
                        if (minor == null) {
                            errorMsg = "Importe inválido."
                            return@Button
                        }
                        scope.launch {
                            repository.createAccount(
                                spaceId = activeSpaceId,
                                rawName = newAccountName,
                                type = selectedType,
                                openingBalanceMinor = minor,
                                openingDate = LocalDate.now().toString(),
                                allowNegativeBalance = allowNegative,
                                setAsDefault = isDefault,
                                nowMillis = System.currentTimeMillis()
                            ).onSuccess {
                                newAccountName = ""
                                newAccountBalance = "0.00"
                                isDefault = false
                                errorMsg = null
                            }.onFailure {
                                errorMsg = it.message
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Crear cuenta")
                }
            }

            // --- Lista de Cuentas ---
            item {
                Text("Cuentas:", style = MaterialTheme.typography.titleMedium)
            }
            if (accounts.isEmpty()) {
                item {
                    Text("No hay cuentas en este espacio todavía.", style = MaterialTheme.typography.bodyMedium)
                }
            } else {
                items(accounts, key = { it.id }) { account ->
                    AccountCard(account)
                }
            }
        }
    }
}

@Composable
private fun AccountCard(account: AccountEntity) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(account.name, style = MaterialTheme.typography.titleMedium)
                if (account.isDefault) {
                    Text("Predeterminada", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                }
            }
            Text("Tipo: ${account.type} | Apertura: ${account.openingDate}", style = MaterialTheme.typography.bodySmall)
            Text(
                "Saldo inicial: ${formatMinor(account.openingBalanceMinor)}",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

private fun AccountType.label(): String = when (this) {
    AccountType.CASH -> "Efectivo"
    AccountType.BANK -> "Banco"
    AccountType.OTHER_NON_CREDIT -> "Otra"
    AccountType.CREDIT_CARD -> "Tarjeta"
}

private fun parseToMinorUnits(input: String): Long? {
    val clean = input.trim().replace(",", ".")
    if (clean.isEmpty()) return 0L
    return clean.toBigDecimalOrNull()?.movePointRight(2)?.longValueExact()
}

private fun formatMinor(minor: Long): String {
    val abs = kotlin.math.abs(minor)
    val sign = if (minor < 0) "-" else ""
    return "$sign${abs / 100}.${(abs % 100).toString().padStart(2, '0')}"
}