package com.example.lexiapy.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.lexiapy.data.LexiaCalc

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculadorasScreen() {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Honorarios", "Laboral", "Intereses", "Multas", "Predicción", "Anonimizador")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        ScrollableTabRow(
            selectedTabIndex = selectedTab,
            edgePadding = 16.dp
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title) },
                    modifier = Modifier.testTag("tab_$index")
                )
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
fun HonorariosCalculatorTab() {
    var montoStr by remember { mutableStateOf("100000000") }
    var instancia by remember { mutableStateOf("1a") }
    var modalidad by remember { mutableStateOf("porcentaje") }

    val monto = montoStr.toDoubleOrNull() ?: 0.0
    val resultado = remember(monto, instancia, modalidad) {
        LexiaCalc.calcularHonorarios(monto, instancia, modalidad)
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("Calculadora de Honorarios (Ley 1376/88)", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Arancel de Abogados y Procuradores", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        item {
            OutlinedTextField(
                value = montoStr,
                onValueChange = { montoStr = it },
                label = { Text("Monto del Juicio (Guaraníes)") },
                modifier = Modifier.fillMaxWidth().testTag("input_monto_juicio")
            )
        }
        item {
            Text("Instancia procesal", style = MaterialTheme.typography.labelLarge)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(selected = instancia == "1a", onClick = { instancia = "1a" }, label = { Text("1ª Instancia") })
                FilterChip(selected = instancia == "2a", onClick = { instancia = "2a" }, label = { Text("2ª / 3ª Instancia") })
            }
        }
        item {
            Text("Modalidad de cálculo", style = MaterialTheme.typography.labelLarge)
            Column {
                RadioButtonRow("Porcentaje (Art. 32)", modalidad == "porcentaje") { modalidad = "porcentaje" }
                RadioButtonRow("Jornales (Arts. 44+)", modalidad == "jornales") { modalidad = "jornales" }
                RadioButtonRow("Mixta", modalidad == "mixta") { modalidad = "mixta" }
            }
        }
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Resultado Estimado", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text("Honorario Mínimo: ${LexiaCalc.formatGs(resultado.min)}")
                    Text("Honorario Máximo: ${LexiaCalc.formatGs(resultado.max)}")
                    HorizontalDivider()
                    Text("Fundamento Legal: ${resultado.fundamento}", style = MaterialTheme.typography.bodySmall)
                    Text("Jornal mínimo CSJ/MTESS: ${LexiaCalc.formatGs(LexiaCalc.JORNAL_MINIMO)}", style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
fun RadioButtonRow(text: String, selected: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(selected = selected, onClick = onClick)
        Spacer(modifier = Modifier.width(8.dp))
        Text(text)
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
            Text("Liquidación Laboral Estimada", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Artículos 84, 218 y 219 — Código del Trabajo (Ley 213/93)", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        item {
            OutlinedTextField(
                value = salarioStr,
                onValueChange = { salarioStr = it },
                label = { Text("Salario Mensual (Gs.)") },
                modifier = Modifier.fillMaxWidth()
            )
        }
        item {
            OutlinedTextField(
                value = aniosStr,
                onValueChange = { aniosStr = it },
                label = { Text("Antigüedad (Años)") },
                modifier = Modifier.fillMaxWidth()
            )
        }
        item {
            Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Estimación de Liquidación", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text("Monto Total Estimado: ${LexiaCalc.formatGs(total)}", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                    Text("Incluye indemnización por despido injustificado, aguinaldo proporcional y vacaciones.", style = MaterialTheme.typography.bodySmall)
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
            Text("Intereses Juicio Ejecutivo", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Cálculo simple de intereses moratorios sobre obligaciones dinerarias.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        item { OutlinedTextField(value = capitalStr, onValueChange = { capitalStr = it }, label = { Text("Capital (Gs.)") }, modifier = Modifier.fillMaxWidth()) }
        item { OutlinedTextField(value = tasaStr, onValueChange = { tasaStr = it }, label = { Text("Tasa Mensual (%)") }, modifier = Modifier.fillMaxWidth()) }
        item { OutlinedTextField(value = diasStr, onValueChange = { diasStr = it }, label = { Text("Días de mora") }, modifier = Modifier.fillMaxWidth()) }
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Desglose de Deuda", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text("Intereses Calculados: ${LexiaCalc.formatGs(res.intereses)}")
                    Text("Total General (Capital + Intereses): ${LexiaCalc.formatGs(res.total)}", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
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

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("Multas MTESS (Decreto N° 1989/24)", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Infracciones laborales y cálculo en jornales mínimos.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        item {
            Text("Gravedad de la Infracción")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Leve", "Media", "Grave").forEach { g ->
                    FilterChip(selected = gravedad == g, onClick = { gravedad = g }, label = { Text(g) })
                }
            }
        }
        item {
            Text("Tamaño de la Empresa")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Pequeña", "Mediana", "Grande").forEach { t ->
                    FilterChip(selected = tamano == t, onClick = { tamano = t }, label = { Text(t) })
                }
            }
        }
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Sanción Estimada", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text("Jornales Mínimos: ${multa.jornales} jornales")
                    Text("Monto Estimado: ${LexiaCalc.formatGs(multa.monto)}", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.error)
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

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("Simulador de Predicción de Sentencia", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Ponderación basada en solidez legal, prueba y antecedentes jurisprudenciales.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        item {
            Text("Solidez Legal: ${fuerza.toInt()}%")
            Slider(value = fuerza.toFloat(), onValueChange = { fuerza = it.toDouble() }, valueRange = 0f..100f)
        }
        item {
            Text("Prueba Documental: ${prueba.toInt()}%")
            Slider(value = prueba.toFloat(), onValueChange = { prueba = it.toDouble() }, valueRange = 0f..100f)
        }
        item {
            Text("Precedentes CSJ: ${precedente.toInt()}%")
            Slider(value = precedente.toFloat(), onValueChange = { precedente = it.toDouble() }, valueRange = 0f..100f)
        }
        item {
            Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Probabilidad Estimada: ${pred.prob}%", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                    Text("Rango probable: ${pred.desde}% al ${pred.hasta}%")
                    HorizontalDivider()
                    Text(pred.lectura, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}

@Composable
fun AnonimizadorTab() {
    var textoInput by remember { mutableStateOf("Juan Pérez con C.I. 1.234.567 y RUC 80012345-6, domiciliado en Asunción, envió un correo a contacto@empresa.com.py contratando a ACME S.A.") }
    val textoAnon = remember(textoInput) { LexiaCalc.anonimizar(textoInput) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("Anonimizador Local (Ley N° 7593/2025)", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Protección de datos personales y secreto profesional directamente en dispositivo.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        item {
            OutlinedTextField(
                value = textoInput,
                onValueChange = { textoInput = it },
                label = { Text("Texto con datos sensibles") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 4
            )
        }
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Texto Anonimizado", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(textoAnon, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}
