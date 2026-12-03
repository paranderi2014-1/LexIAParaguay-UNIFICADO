package com.example.lexiapy.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Badge
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.lexiapy.ui.components.LexiaCorporateCard
import com.example.lexiapy.ui.components.LexiaGoldButton
import com.example.lexiapy.ui.components.LexiaPhotoSlot
import com.example.lexiapy.ui.components.LexiaSectionBanner
import com.example.lexiapy.ui.theme.DarkCreamText
import com.example.lexiapy.ui.theme.GoldInk
import com.example.lexiapy.ui.theme.GoldLight
import com.example.lexiapy.ui.theme.GoldPrimary
import com.example.lexiapy.ui.theme.LocalLexiaColors

@Composable
fun PreciosScreen() {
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
                slot = LexiaPhotoSlot.SEDE_RECEPCION,
                eyebrow = "Estudio Jurídico Corporativo",
                title = "Planes y Suscripciones",
                subtitle = "Elija el plan adecuado para su estudio jurídico o práctica profesional."
            )
        }
        item {
            LexiaCorporateCard {
                Badge(
                    containerColor = lexiaColors.iconTileBg,
                    contentColor = lexiaColors.iconTileTint
                ) {
                    Text(
                        "Gratis",
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    "Plan Explorar",
                    style = MaterialTheme.typography.headlineMedium,
                    color = lexiaColors.textPrimary
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    "Acceso básico a calculadoras de honorarios y consultas públicas de jurisprudencia.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = lexiaColors.textMuted
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    "Gs. 0 / mes",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = lexiaColors.iconTileTint
                )
                Spacer(modifier = Modifier.height(14.dp))
                OutlinedButton(
                    onClick = { },
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp),
                    shape = RoundedCornerShape(11.dp),
                    border = BorderStroke(1.dp, lexiaColors.cardBorder),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = lexiaColors.textPrimary)
                ) {
                    Text("Plan Actual", fontWeight = FontWeight.SemiBold)
                }
            }
        }
        item {
            LexiaCorporateCard(highlighted = true) {
                Badge(
                    containerColor = GoldPrimary,
                    contentColor = GoldInk
                ) {
                    Text(
                        "Recomendado",
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    "Plan Profesional Pro",
                    style = MaterialTheme.typography.headlineMedium,
                    color = DarkCreamText
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    "Acceso completo a vigilancia CSJ, asistente IA avanzado, generador de contratos y exportación PDF.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFFD4CCBA)
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    "Gs. 150.000 / mes",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = GoldLight
                )
                Spacer(modifier = Modifier.height(14.dp))
                LexiaGoldButton(
                    text = "Seleccionar Profesional",
                    onClick = { },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
