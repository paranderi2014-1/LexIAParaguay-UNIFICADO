package com.example.lexiapy.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.lexiapy.data.LexiaCalc
import com.example.lexiapy.ui.components.LexiaCorporateCard
import com.example.lexiapy.ui.components.LexiaEyebrow
import com.example.lexiapy.ui.components.LexiaPhotoSlot
import com.example.lexiapy.ui.components.LexiaSectionBanner
import com.example.lexiapy.ui.theme.DarkCreamText
import com.example.lexiapy.ui.theme.GoldInk
import com.example.lexiapy.ui.theme.GoldLight
import com.example.lexiapy.ui.theme.GoldPrimary
import com.example.lexiapy.ui.theme.LocalLexiaColors
import com.example.lexiapy.ui.theme.Navy900

@Composable
fun CalculadorasScreen() {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Honorarios", "Laboral", "Intereses", "Multas", "Predicción", "Anonimizador")
    val lexiaColors = LocalLexiaColors.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(lexiaColors.background)
    ) {
        Surface(
            color = lexiaColors.paperCard,
            border = BorderStroke(1.dp, lexiaColors.cardBorder)
        ) {
            ScrollableTabRow(
                selectedTabIndex = selectedTab,
                edgePadding = 16.dp,
                containerColor = Color.Transparent,
                contentColor = lexiaColors.textPrimary,
                indicator = { tabPositions ->
                    if (selectedTab < tabPositions.size) {
                        TabRowDefaults.SecondaryIndicator(
                            modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                            color = GoldPrimary
                        )
                    }
                }
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = {
                            Text(
                                text = title,
                                fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Medium,
                                color = if (selectedTab == index) {
                                    if (lexiaColors.isDark) GoldLight else Navy900
                                } else lexiaColors.textMuted
                            )
                        },
                        modifier = Modifier.testTag("tab_$index")
                    )
                }
            }
        }

        when (selectedTab) {
            0 -> HonorariosCalculatorTab()
            1 -> LaboralCalculatorTab()
            2 -> InteresesCalculatorTab()
            3 -> MultasCalculatorTab()
            4 -> PrediccionCalculatorTab()
            5 -> AnonimizadorTab()
        }
    }
}

@Composable
private fun lexiaFieldColors() = LocalLexiaColors.current.let { c ->
    OutlinedTextFieldDefaults.colors(
        focusedBorderColor = GoldPrimary,
        unfocusedBorderColor = c.cardBorder,
        focusedLabelColor = if (c.isDark) GoldLight else c.goldDeep,
        unfocusedLabelColor = c.textMuted,
        focusedTextColor = c.textPrimary,
        unfocusedTextColor = c.textPrimary,
        focusedContainerColor = c.paperCard,
        unfocusedContainerColor = c.paperCard
    )
}

@Composable
private fun lexiaChipColors() = LocalLexiaColors.current.let { c ->
    FilterChipDefaults.filterChipColors(
        containerColor = c.paperCard,
        labelColor = c.textMuted,
        selectedContainerColor = GoldPrimary,
        selectedLabelColor = GoldInk
    )
}

@Composable
fun HonorariosCalculatorTab() {
    var montoStr by remember { mutableStateOf("100000000") }
    var instancia by remember { mutableStateOf("1a") }
    var modalidad by remember { mutableStateOf("porcentaje") }

    val monto = montoStr.toDoubleOrNull() ?: 0.0
    val resultado = remember(monto, instancia, modalidad) {
        LexiaCalc.calcularHonorarios(monto, instancia, modalidad)
    }
    val lexiaColors = LocalLexiaColors.current

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            LexiaSectionBanner(
                slot = LexiaPhotoSlot.DESPACHO,
                eyebrow = "Ley N° 1376/88 · Mod. Ley N° 4590/12",
                title = "Calculadora de Honorarios",
                subtitle = "Arancel de Abogados y Procuradores de la República del Paraguay."
            )
        }
        item {
            LexiaCorporateCard {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    OutlinedTextField(
                        value = montoStr,
                        onValueChange = { montoStr = it },
                        label = { Text("Monto del Juicio (Guaraníes)") },
                        shape = RoundedCornerShape(11.dp),
                        colors = lexiaFieldColors(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_monto_juicio")
                    )

                    Text(
                        "Instancia procesal",
                        style = MaterialTheme.typography.labelLarge,
                        color = lexiaColors.textPrimary
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(
                            selected = instancia == "1a",
                            onClick = { instancia = "1a" },
                            label = { Text("1ª Instancia") },
                            colors = lexiaChipColors()
                        )
                        FilterChip(
                            selected = instancia == "2a",
                            onClick = { instancia = "2a" },
                            label = { Text("2ª / 3ª Instancia") },
                            colors = lexiaChipColors()
                        )
                    }

                    Text(
                        "Modalidad de cálculo",
                        style = MaterialTheme.typography.labelLarge,
                        color = lexiaColors.textPrimary
                    )
                    Column {
                        RadioButtonRow("Porcentaje (Art. 32)", modalidad == "porcentaje") { modalidad = "porcentaje" }
                        RadioButtonRow("Jornales (Arts. 44+)", modalidad == "jornales") { modalidad = "jornales" }
                        RadioButtonRow("Mixta", modalidad == "mixta") { modalidad = "mixta" }
                    }
                }
            }
        }
        item {
            LexiaCorporateCard(highlighted = true) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        "RESUMEN ARANCELARIO",
                        style = MaterialTheme.typography.labelSmall,
                        color = GoldLight
                    )
                    Text(
                        "Resultado Estimado",
                        style = MaterialTheme.typography.headlineSmall,
                        color = DarkCreamText
                    )
                    Text(
                        "Honorario Mínimo: ${LexiaCalc.formatGs(resultado.min)}",
                        style = MaterialTheme.typography.titleMedium,
                        color = GoldLight
                    )
                    Text(
                        "Honorario Máximo: ${LexiaCalc.formatGs(resultado.max)}",
                        style = MaterialTheme.typography.titleMedium,
                        color = DarkCreamText
                    )
                    HorizontalDivider(color = Color.White.copy(alpha = 0.16f))
                    Text(
                        "Fundamento Legal: ${resultado.fundamento}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFD4CCBA)
                    )
                    Text(
                        "Jornal mínimo CSJ/MTESS: ${LexiaCalc.formatGs(LexiaCalc.JORNAL_MINIMO)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFD4CCBA)
                    )
                }
            }
        }
    }
}

@Composable
fun RadioButtonRow(text: String, selected: Boolean, onClick: () -> Unit) {
    val lexiaColors = LocalLexiaColors.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .clip(RoundedCornerShape(10.dp))
            .clickable { onClick() }
            .padding(horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = selected,
            onClick = onClick,
            colors = RadioButtonDefaults.colors(
                selectedColor = GoldPrimary,
                unselectedColor = lexiaColors.textMuted
            )
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(text, color = lexiaColors.textPrimary, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
fun LaboralCalculatorTab() {
    var salarioStr by remember { mutableStateOf("3000000") }
    var aniosStr by remember { mutableStateOf("5") }

    val salario = salarioStr.toDoubleOrNull() ?: 0.0
    val anios = aniosStr.toDoubleOrNull() ?: 0.0
    val total = remember(salario, anios) { LexiaCalc.calcularLiquidacion(salario, anios) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            LexiaSectionBanner(
                slot = LexiaPhotoSlot.BIBLIOTECA,
                eyebrow = "Código del Trabajo · Ley N° 213/93",
                title = "Liquidación Laboral Estimada",
                subtitle = "Artículos 84, 218 y 219 — Indemnización, aguinaldo proporcional y vacaciones."
            )
        }
        item {
            LexiaCorporateCard {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(
                        value = salarioStr,
                        onValueChange = { salarioStr = it },
                        label = { Text("Salario Mensual (Gs.)") },
                        shape = RoundedCornerShape(11.dp),
                        colors = lexiaFieldColors(),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = aniosStr,
                        onValueChange = { aniosStr = it },
                        label = { Text("Antigüedad (Años)") },
                        shape = RoundedCornerShape(11.dp),
                        colors = lexiaFieldColors(),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
        item {
            LexiaCorporateCard(highlighted = true) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("ESTIMACIÓN DE LIQUIDACIÓN", style = MaterialTheme.typography.labelSmall, color = GoldLight)
                    Text(
                        "Monto Total Estimado: ${LexiaCalc.formatGs(total)}",
                        style = MaterialTheme.typography.headlineMedium,
                        color = DarkCreamText
                    )
                    Text(
                        "Incluye indemnización por despido injustificado, aguinaldo proporcional y vacaciones.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFD4CCBA)
                    )
                }
            }
        }
    }
}

@Composable
fun InteresesCalculatorTab() {
    var capitalStr by remember { mutableStateOf("50000000") }
    var tasaStr by remember { mutableStateOf("2.5") }
    var diasStr by remember { mutableStateOf("180") }

    val capital = capitalStr.toDoubleOrNull() ?: 0.0
    val tasa = tasaStr.toDoubleOrNull() ?: 0.0
    val dias = diasStr.toIntOrNull() ?: 0

    val res = remember(capital, tasa, dias) { LexiaCalc.calcularIntereses(capital, tasa, dias) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            LexiaSectionBanner(
                slot = LexiaPhotoSlot.EMPRESAS_DISTRITO,
                eyebrow = "Obligaciones Dinerarias",
                title = "Intereses Juicio Ejecutivo",
                subtitle = "Cálculo simple de intereses moratorios sobre capital exigible."
            )
        }
        item {
            LexiaCorporateCard {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(
                        value = capitalStr,
                        onValueChange = { capitalStr = it },
                        label = { Text("Capital (Gs.)") },
                        shape = RoundedCornerShape(11.dp),
                        colors = lexiaFieldColors(),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = tasaStr,
                        onValueChange = { tasaStr = it },
                        label = { Text("Tasa Mensual (%)") },
                        shape = RoundedCornerShape(11.dp),
                        colors = lexiaFieldColors(),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = diasStr,
                        onValueChange = { diasStr = it },
                        label = { Text("Días de mora") },
                        shape = RoundedCornerShape(11.dp),
                        colors = lexiaFieldColors(),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
        item {
            LexiaCorporateCard(highlighted = true) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("DESGLOSE DE DEUDA", style = MaterialTheme.typography.labelSmall, color = GoldLight)
                    Text(
                        "Intereses Calculados: ${LexiaCalc.formatGs(res.intereses)}",
                        style = MaterialTheme.typography.titleMedium,
                        color = DarkCreamText
                    )
                    HorizontalDivider(color = Color.White.copy(alpha = 0.16f))
                    Text(
                        "Total General (Capital + Intereses): ${LexiaCalc.formatGs(res.total)}",
                        style = MaterialTheme.typography.headlineSmall,
                        color = GoldLight
                    )
                }
            }
        }
    }
}

@Composable
fun MultasCalculatorTab() {
    var gravedad by remember { mutableStateOf("Media") }
    var tamano by remember { mutableStateOf("Mediana") }

    val multa = remember(gravedad, tamano) { LexiaCalc.calcularMulta(gravedad, tamano) }
    val lexiaColors = LocalLexiaColors.current

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            LexiaSectionBanner(
                slot = LexiaPhotoSlot.SALA_JUNTAS,
                eyebrow = "Decreto N° 1989/24",
                title = "Multas MTESS",
                subtitle = "Infracciones laborales y cálculo en jornales mínimos vigentes."
            )
        }
        item {
            LexiaCorporateCard {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Gravedad de la Infracción", style = MaterialTheme.typography.labelLarge, color = lexiaColors.textPrimary)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Leve", "Media", "Grave").forEach { g ->
                            FilterChip(
                                selected = gravedad == g,
                                onClick = { gravedad = g },
                                label = { Text(g) },
                                colors = lexiaChipColors()
                            )
                        }
                    }
                    Text("Tamaño de la Empresa", style = MaterialTheme.typography.labelLarge, color = lexiaColors.textPrimary)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Pequeña", "Mediana", "Grande").forEach { t ->
                            FilterChip(
                                selected = tamano == t,
                                onClick = { tamano = t },
                                label = { Text(t) },
                                colors = lexiaChipColors()
                            )
                        }
                    }
                }
            }
        }
        item {
            LexiaCorporateCard(highlighted = true) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("SANCIÓN ESTIMADA", style = MaterialTheme.typography.labelSmall, color = GoldLight)
                    Text(
                        "Jornales Mínimos: ${multa.jornales} jornales",
                        style = MaterialTheme.typography.titleMedium,
                        color = DarkCreamText
                    )
                    Text(
                        "Monto Estimado: ${LexiaCalc.formatGs(multa.monto)}",
                        style = MaterialTheme.typography.headlineSmall,
                        color = GoldLight
                    )
                }
            }
        }
    }
}

@Composable
fun PrediccionCalculatorTab() {
    var fuerza by remember { mutableStateOf(70.0) }
    var prueba by remember { mutableStateOf(80.0) }
    var precedente by remember { mutableStateOf(65.0) }

    val pred = remember(fuerza, prueba, precedente) { LexiaCalc.calcularPrediccion(fuerza, prueba, precedente) }
    val lexiaColors = LocalLexiaColors.current

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            LexiaSectionBanner(
                slot = LexiaPhotoSlot.JURISPRUDENCIA,
                eyebrow = "Análisis estratégico",
                title = "Simulador de Predicción de Sentencia",
                subtitle = "Ponderación basada en solidez legal, prueba y antecedentes jurisprudenciales."
            )
        }
        item {
            LexiaCorporateCard {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Solidez Legal: ${fuerza.toInt()}%", style = MaterialTheme.typography.labelLarge, color = lexiaColors.textPrimary)
                    Slider(
                        value = fuerza.toFloat(),
                        onValueChange = { fuerza = it.toDouble() },
                        valueRange = 0f..100f,
                        colors = SliderDefaults.colors(thumbColor = GoldPrimary, activeTrackColor = GoldPrimary)
                    )
                    Text("Prueba Documental: ${prueba.toInt()}%", style = MaterialTheme.typography.labelLarge, color = lexiaColors.textPrimary)
                    Slider(
                        value = prueba.toFloat(),
                        onValueChange = { prueba = it.toDouble() },
                        valueRange = 0f..100f,
                        colors = SliderDefaults.colors(thumbColor = GoldPrimary, activeTrackColor = GoldPrimary)
                    )
                    Text("Precedentes CSJ: ${precedente.toInt()}%", style = MaterialTheme.typography.labelLarge, color = lexiaColors.textPrimary)
                    Slider(
                        value = precedente.toFloat(),
                        onValueChange = { precedente = it.toDouble() },
                        valueRange = 0f..100f,
                        colors = SliderDefaults.colors(thumbColor = GoldPrimary, activeTrackColor = GoldPrimary)
                    )
                }
            }
        }
        item {
            LexiaCorporateCard(highlighted = true) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("PROBABILIDAD ESTIMADA", style = MaterialTheme.typography.labelSmall, color = GoldLight)
                    Text(
                        "Probabilidad Estimada: ${pred.prob}%",
                        style = MaterialTheme.typography.headlineMedium,
                        color = DarkCreamText
                    )
                    Text(
                        "Rango probable: ${pred.desde}% al ${pred.hasta}%",
                        style = MaterialTheme.typography.titleMedium,
                        color = GoldLight
                    )
                    HorizontalDivider(color = Color.White.copy(alpha = 0.16f))
                    Text(pred.lectura, style = MaterialTheme.typography.bodyMedium, color = Color(0xFFD4CCBA))
                }
            }
        }
    }
}

@Composable
fun AnonimizadorTab() {
    var textoInput by remember {
        mutableStateOf("Juan Pérez con C.I. 1.234.567 y RUC 80012345-6, domiciliado en Asunción, envió un correo a contacto@empresa.com.py contratando a ACME S.A.")
    }
    val textoAnon = remember(textoInput) { LexiaCalc.anonimizar(textoInput) }
    val lexiaColors = LocalLexiaColors.current

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            LexiaSectionBanner(
                slot = LexiaPhotoSlot.SEDE_RECEPCION,
                eyebrow = "Ley N° 7593/2025 · Protección de Datos",
                title = "Anonimizador Local",
                subtitle = "Protección de datos personales y secreto profesional directamente en dispositivo."
            )
        }
        item {
            LexiaCorporateCard {
                OutlinedTextField(
                    value = textoInput,
                    onValueChange = { textoInput = it },
                    label = { Text("Texto con datos sensibles") },
                    shape = RoundedCornerShape(11.dp),
                    colors = lexiaFieldColors(),
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 4
                )
            }
        }
        item {
            LexiaCorporateCard {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    LexiaEyebrow("Resultado protegido")
                    Text("Texto Anonimizado", style = MaterialTheme.typography.titleMedium, color = lexiaColors.textPrimary)
                    Text(textoAnon, style = MaterialTheme.typography.bodyMedium, color = lexiaColors.textMuted)
                }
            }
        }
    }
}
