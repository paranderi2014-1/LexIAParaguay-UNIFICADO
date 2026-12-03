package com.example.lexiapy.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Badge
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.lexiapy.ui.components.LexiaCorporateCard
import com.example.lexiapy.ui.components.LexiaGoldButton
import com.example.lexiapy.ui.components.LexiaPhotoSlot
import com.example.lexiapy.ui.components.LexiaSectionBanner
import com.example.lexiapy.ui.theme.GoldInk
import com.example.lexiapy.ui.theme.GoldLight
import com.example.lexiapy.ui.theme.GoldPrimary
import com.example.lexiapy.ui.theme.LocalLexiaColors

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
    val lexiaColors = LocalLexiaColors.current

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(lexiaColors.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            LexiaSectionBanner(
                slot = LexiaPhotoSlot.VIGILANCIA_CSJ,
                eyebrow = "Acordada CSJ N° 1798/25 · Cifrado AES-256",
                title = "Vigilancia de Expedientes CSJ",
                subtitle = "Monitoreo automatizado del Poder Judicial con alertas de providencias."
            )
        }
        item {
            LexiaCorporateCard {
                Text(
                    "Vincular Nuevo Expediente",
                    style = MaterialTheme.typography.headlineSmall,
                    color = lexiaColors.textPrimary
                )
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedTextField(
                    value = nroExpediente,
                    onValueChange = { nroExpediente = it },
                    label = { Text("N° de Expediente / Año") },
                    shape = RoundedCornerShape(11.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = GoldPrimary,
                        unfocusedBorderColor = lexiaColors.cardBorder,
                        focusedLabelColor = if (lexiaColors.isDark) GoldLight else lexiaColors.goldDeep,
                        unfocusedLabelColor = lexiaColors.textMuted,
                        focusedTextColor = lexiaColors.textPrimary,
                        unfocusedTextColor = lexiaColors.textPrimary
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedTextField(
                    value = carátula,
                    onValueChange = { carátula = it },
                    label = { Text("Carátula de los Autos") },
                    shape = RoundedCornerShape(11.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = GoldPrimary,
                        unfocusedBorderColor = lexiaColors.cardBorder,
                        focusedLabelColor = if (lexiaColors.isDark) GoldLight else lexiaColors.goldDeep,
                        unfocusedLabelColor = lexiaColors.textMuted,
                        focusedTextColor = lexiaColors.textPrimary,
                        unfocusedTextColor = lexiaColors.textPrimary
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(14.dp))
                LexiaGoldButton(
                    text = "Monitorear Expediente",
                    onClick = {
                        if (nroExpediente.isNotBlank() && carátula.isNotBlank()) {
                            expedientesList = expedientesList + Triple(
                                nroExpediente,
                                carátula,
                                "Vinculado recientemente - Sin providencias nuevas"
                            )
                            nroExpediente = ""
                            carátula = ""
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    icon = {
                        Icon(
                            Icons.Default.Add,
                            contentDescription = null,
                            tint = GoldInk,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                )
            }
        }
        item {
            Text(
                "Expedientes Monitoreados",
                style = MaterialTheme.typography.headlineSmall,
                color = lexiaColors.textPrimary
            )
        }
        items(expedientesList) { exp ->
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
                            text = "Exp. ${exp.first}",
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                    Icon(
                        Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = lexiaColors.iconTileTint
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    exp.second,
                    style = MaterialTheme.typography.titleMedium,
                    color = lexiaColors.textPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    exp.third,
                    style = MaterialTheme.typography.bodySmall,
                    color = lexiaColors.textMuted
                )
            }
        }
    }
}
