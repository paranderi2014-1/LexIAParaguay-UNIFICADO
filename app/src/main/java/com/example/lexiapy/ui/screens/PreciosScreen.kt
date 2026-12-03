package com.example.lexiapy.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun PreciosScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("Planes y Suscripciones", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Elija el plan adecuado para su estudio jurídico o práctica profesional.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Badge { Text("Gratis") }
                    Text("Plan Explorar", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    Text("Acceso básico a calculadoras de honorarios y consultas públicas de jurisprudencia.", style = MaterialTheme.typography.bodyMedium)
                    Text("Gs. 0 / mes", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    Button(onClick = { }, modifier = Modifier.fillMaxWidth()) { Text("Plan Actual") }
                }
            }
        }
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Badge(containerColor = MaterialTheme.colorScheme.secondary) { Text("Recomendado") }
                    Text("Plan Profesional Pro", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)
                    Text("Acceso completo a vigilancia CSJ, asistente IA avanzado, generador de contratos y exportación PDF.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onPrimaryContainer)
                    Text("Gs. 150.000 / mes", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)
                    Button(onClick = { }, modifier = Modifier.fillMaxWidth()) { Text("Seleccionar Profesional") }
                }
            }
        }
    }
}
