package com.example.lexiapy.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Badge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.lexiapy.data.LexiaData
import com.example.lexiapy.ui.components.LexiaCorporateCard
import com.example.lexiapy.ui.components.LexiaPhotoSlot
import com.example.lexiapy.ui.components.LexiaSectionBanner
import com.example.lexiapy.ui.theme.LocalLexiaColors

@Composable
fun FuentesScreen() {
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
                slot = LexiaPhotoSlot.EMPRESAS_DISTRITO,
                eyebrow = "República del Paraguay",
                title = "Fuentes Oficiales",
                subtitle = "Portales e instituciones oficiales del Estado paraguayo enlazados por LEX IA PY."
            )
        }
        items(LexiaData.SOURCES) { source ->
            LexiaCorporateCard {
                Badge(
                    containerColor = lexiaColors.iconTileBg,
                    contentColor = lexiaColors.iconTileTint
                ) {
                    Text(
                        text = source.uses,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    source.name,
                    style = MaterialTheme.typography.headlineSmall,
                    color = lexiaColors.textPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    source.desc,
                    style = MaterialTheme.typography.bodyMedium,
                    color = lexiaColors.textMuted
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    source.url,
                    style = MaterialTheme.typography.labelMedium,
                    color = lexiaColors.iconTileTint
                )
            }
        }
    }
}
