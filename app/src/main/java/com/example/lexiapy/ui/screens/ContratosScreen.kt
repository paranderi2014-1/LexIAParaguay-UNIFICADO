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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Badge
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.lexiapy.data.ContratoTemplate
import com.example.lexiapy.data.LexiaData
import com.example.lexiapy.ui.components.LexiaCorporateCard
import com.example.lexiapy.ui.components.LexiaGoldButton
import com.example.lexiapy.ui.components.LexiaPhotoSlot
import com.example.lexiapy.ui.components.LexiaSectionBanner
import com.example.lexiapy.ui.theme.DarkCreamText
import com.example.lexiapy.ui.theme.GoldInk
import com.example.lexiapy.ui.theme.GoldLight
import com.example.lexiapy.ui.theme.LocalLexiaColors

@Composable
fun ContratosScreen() {
    var selectedContrato by remember { mutableStateOf<ContratoTemplate?>(null) }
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
                slot = LexiaPhotoSlot.SALA_JUNTAS,
                eyebrow = "Código Civil Paraguayo · Ley N° 1183/1985",
                title = "Generador de Contratos",
                subtitle = "Modelos normalizados según el derecho positivo y leyes vigentes de Paraguay."
            )
        }
        if (selectedContrato != null) {
            item {
                LexiaCorporateCard(highlighted = true) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = selectedContrato!!.titulo,
                            style = MaterialTheme.typography.headlineSmall,
                            color = DarkCreamText,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(onClick = { selectedContrato = null }) {
                            Icon(Icons.Default.Close, contentDescription = "Cerrar", tint = GoldLight)
                        }
                    }
                    HorizontalDivider(
                        color = Color.White.copy(alpha = 0.16f),
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                    Text(
                        text = selectedContrato!!.contenido,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFFE9DFC8)
                    )
                }
            }
        }
        items(LexiaData.CONTRATOS) { contrato ->
            LexiaCorporateCard {
                Badge(
                    containerColor = lexiaColors.iconTileBg,
                    contentColor = lexiaColors.iconTileTint
                ) {
                    Text(
                        text = contrato.categoria,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    contrato.titulo,
                    style = MaterialTheme.typography.headlineSmall,
                    color = lexiaColors.textPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    contrato.descripcion,
                    style = MaterialTheme.typography.bodyMedium,
                    color = lexiaColors.textMuted
                )
                Spacer(modifier = Modifier.height(12.dp))
                LexiaGoldButton(
                    text = "Personalizar y Ver Minuta",
                    onClick = { selectedContrato = contrato },
                    icon = {
                        Icon(
                            Icons.Default.Edit,
                            contentDescription = null,
                            tint = GoldInk,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                )
            }
        }
    }
}
