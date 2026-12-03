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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.lexiapy.data.LexiaData

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JurisprudenciaScreen() {
    var searchQuery by remember { mutableStateOf("") }
    var selectedSala by remember { mutableStateOf("Todas") }

    val fallosFiltrados = remember(searchQuery, selectedSala) {
        LexiaData.FALLOS.filter { fallo ->
            val matchQuery = searchQuery.isBlank() ||
                    fallo.autos.contains(searchQuery, ignoreCase = true) ||
                    fallo.resumen.contains(searchQuery, ignoreCase = true) ||
                    fallo.id.contains(searchQuery, ignoreCase = true)
            val matchSala = selectedSala == "Todas" || fallo.sala.equals(selectedSala, ignoreCase = true)
            matchQuery && matchSala
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("Jurisprudencia CSJ", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Base de fallos de la Corte Suprema de Justicia desde 1995.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Buscar por autos, N° de fallo o palabras clave...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                modifier = Modifier.fillMaxWidth().testTag("search_jurisprudencia")
            )
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Todas", "Civil", "Penal", "Constitucional").forEach { sala ->
                    FilterChip(
                        selected = selectedSala == sala,
                        onClick = { selectedSala = sala },
                        label = { Text(sala) }
                    )
                }
            }
        }
        items(fallosFiltrados) { fallo ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Badge { Text(fallo.id) }
                        Text(fallo.fecha, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Text(fallo.autos, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(fallo.tribunal, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                    Text(fallo.resumen, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}
