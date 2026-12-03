package com.example.lexiapy.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Badge
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.lexiapy.data.LexiaData
import com.example.lexiapy.ui.components.LexiaCorporateCard
import com.example.lexiapy.ui.components.LexiaPhotoSlot
import com.example.lexiapy.ui.components.LexiaSectionBanner
import com.example.lexiapy.ui.theme.GoldInk
import com.example.lexiapy.ui.theme.GoldLight
import com.example.lexiapy.ui.theme.GoldPrimary
import com.example.lexiapy.ui.theme.LocalLexiaColors

@Composable
fun JurisprudenciaScreen() {
    var searchQuery by remember { mutableStateOf("") }
    var selectedSala by remember { mutableStateOf("Todas") }
    val lexiaColors = LocalLexiaColors.current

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
            .background(lexiaColors.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            LexiaSectionBanner(
                slot = LexiaPhotoSlot.JURISPRUDENCIA,
                eyebrow = "Salas Civil, Penal y Constitucional",
                title = "Jurisprudencia CSJ",
                subtitle = "Base de fallos de la Corte Suprema de Justicia desde 1995 con fuente trazable."
            )
        }
        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Buscar por autos, N° de fallo o palabras clave...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = lexiaColors.iconTileTint) },
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = GoldPrimary,
                    unfocusedBorderColor = lexiaColors.cardBorder,
                    focusedContainerColor = lexiaColors.paperCard,
                    unfocusedContainerColor = lexiaColors.paperCard,
                    focusedTextColor = lexiaColors.textPrimary,
                    unfocusedTextColor = lexiaColors.textPrimary,
                    focusedLabelColor = if (lexiaColors.isDark) GoldLight else lexiaColors.goldDeep,
                    unfocusedLabelColor = lexiaColors.textMuted
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("search_jurisprudencia")
            )
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Todas", "Civil", "Penal", "Constitucional").forEach { sala ->
                    FilterChip(
                        selected = selectedSala == sala,
                        onClick = { selectedSala = sala },
                        label = { Text(sala) },
                        colors = FilterChipDefaults.filterChipColors(
                            containerColor = lexiaColors.paperCard,
                            labelColor = lexiaColors.textMuted,
                            selectedContainerColor = GoldPrimary,
                            selectedLabelColor = GoldInk
                        )
                    )
                }
            }
        }
        items(fallosFiltrados) { fallo ->
            LexiaCorporateCard {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Badge(
                        containerColor = lexiaColors.iconTileBg,
                        contentColor = lexiaColors.iconTileTint
                    ) {
                        Text(
                            text = fallo.id,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                    Text(
                        fallo.fecha,
                        style = MaterialTheme.typography.labelSmall,
                        color = lexiaColors.textSubtle
                    )
                }
                Text(
                    fallo.autos,
                    style = MaterialTheme.typography.headlineSmall,
                    color = lexiaColors.textPrimary,
                    modifier = Modifier.padding(top = 8.dp)
                )
                Text(
                    fallo.tribunal,
                    style = MaterialTheme.typography.labelMedium,
                    color = lexiaColors.iconTileTint,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
                HorizontalDivider(color = lexiaColors.cardBorder, modifier = Modifier.padding(vertical = 6.dp))
                Text(
                    fallo.resumen,
                    style = MaterialTheme.typography.bodyMedium,
                    color = lexiaColors.textMuted
                )
            }
        }
    }
}
