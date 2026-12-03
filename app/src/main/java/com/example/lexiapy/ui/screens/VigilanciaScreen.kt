package com.example.lexiapy.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun VigilanciaScreen() {
    var nroExpediente by remember { mutableStateOf("") }
    var carátula by remember { mutableStateOf("") }
    var expedientesList by remember {
        mutableStateOf(
            listOf(
                Triple("142/2025", "Banco Continental c/ Pérez s/ Cobro de Gs.", "Último proveído: 14/11/2025 - Autos para resolver"),
                Triple("089/2025", "Ministerio Público c/ González s/ Estafa", "Último proveído: 22/08/2025 - Audiencia preliminar fijada")
            )
        )
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("Vigilancia de Expedientes CSJ", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Monitoreo automatizado con Acordada CSJ N° 1798/25 y cifrado AES-256.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Vincular Nuevo Expediente", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    OutlinedTextField(
                        value = nroExpediente,
                        onValueChange = { nroExpediente = it },
                        label = { Text("N° de Expediente / Año") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = carátula,
                        onValueChange = { carátula = it },
                        label = { Text("Carátula de los Autos") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(
                        onClick = {
                            if (nroExpediente.isNotBlank() && carátula.isNotBlank()) {
                                expedientesList = expedientesList + Triple(nroExpediente, carátula, "Vinculado recientemente - Sin providencias nuevas")
                                nroExpediente = ""
                                carátula = ""
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Monitorear Expediente")
                    }
                }
            }
        }
        item {
            Text("Expedientes Monitoreados", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }
        items(expedientesList) { exp ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Badge { Text("Exp. ${exp.first}") }
                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    }
                    Text(exp.second, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(exp.third, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}
