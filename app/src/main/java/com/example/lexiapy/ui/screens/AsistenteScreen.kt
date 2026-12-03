package com.example.lexiapy.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

data class ChatMessage(val text: String, val isUser: Boolean)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AsistenteScreen() {
    var messages by remember {
        mutableStateOf(
            listOf(
                ChatMessage("¡Hola! Soy Lexia, tu asistente legal especializado en derecho paraguayo. ¿En qué puedo ayudarte hoy con doctrina, leyes o redacción?", false)
            )
        )
    }
    var inputText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopAppBar(
            title = { Text("Asistente IA • Lexia") },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
        )
        LazyColumn(
            modifier = Modifier
                .weight(1.0f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(messages) { msg ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = if (msg.isUser) Arrangement.End else Arrangement.Start
                ) {
                    Surface(
                        shape = MaterialTheme.shapes.medium,
                        color = if (msg.isUser) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier.widthIn(max = 300.dp)
                    ) {
                        Text(
                            text = msg.text,
                            modifier = Modifier.padding(12.dp),
                            color = if (msg.isUser) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
        Surface(
            tonalElevation = 4.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .padding(12.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    placeholder = { Text("Pregunta sobre Código Civil, Laboral o Procesal...") },
                    modifier = Modifier
                        .weight(1.0f)
                        .testTag("input_chat"),
                    maxLines = 3
                )
                IconButton(
                    onClick = {
                        if (inputText.isNotBlank()) {
                            val userMsg = inputText
                            messages = messages + ChatMessage(userMsg, true)
                            inputText = ""
                            val reply = when {
                                userMsg.contains("honorarios", ignoreCase = true) -> "Los honorarios profesionales están regulados por la Ley N° 1376/88. En primera instancia se aplica entre 5% y 20% del monto del juicio o por los jornales mínimos según los arts. 44 y siguientes."
                                userMsg.contains("despido", ignoreCase = true) -> "Conforme al Código del Trabajo (Ley 213/93), el despido injustificado da derecho a indemnización por antigüedad, preaviso y proporciones de aguinaldo y vacaciones."
                                else -> "Entendido. Conforme a la legislación vigente en Paraguay y los criterios de la Corte Suprema de Justicia, es fundamental respaldar la presentación con la prueba documental pertinente y observar los plazos procesales."
                            }
                            messages = messages + ChatMessage(reply, false)
                        }
                    },
                    modifier = Modifier.testTag("btn_send_chat")
                ) {
                    Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Enviar", tint = MaterialTheme.colorScheme.primary)
                }
            }
        }
    }
}
