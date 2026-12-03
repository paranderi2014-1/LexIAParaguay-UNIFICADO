package com.example.lexiapy.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lexiapy.ui.components.LexiaPhotoSlot
import com.example.lexiapy.ui.components.ThemedPhotoBackground
import com.example.lexiapy.ui.theme.DarkCreamText
import com.example.lexiapy.ui.theme.GoldInk
import com.example.lexiapy.ui.theme.GoldLight
import com.example.lexiapy.ui.theme.GoldPrimary
import com.example.lexiapy.ui.theme.LocalLexiaColors
import com.example.lexiapy.ui.theme.Navy800

data class ChatMessage(val text: String, val isUser: Boolean)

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
    val lexiaColors = LocalLexiaColors.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(lexiaColors.background)
    ) {
        // Photographic corporate assistant header (switches Day/Night photo)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(104.dp)
        ) {
            ThemedPhotoBackground(
                slot = LexiaPhotoSlot.BIBLIOTECA,
                contentDescription = "Asistente IA Lexia",
                modifier = Modifier.matchParentSize()
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.horizontalGradient(
                            colorStops = arrayOf(
                                0.0f to Color(0xED081221),
                                0.65f to Color(0xBF0C1B31),
                                1.0f to Color(0x7A0C1B31)
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = "CONSULTORÍA JURÍDICA · PARAGUAY",
                    style = MaterialTheme.typography.labelSmall,
                    letterSpacing = 1.8.sp,
                    color = GoldLight
                )
                Text(
                    text = "Asistente IA • Lexia",
                    style = MaterialTheme.typography.headlineMedium,
                    color = DarkCreamText
                )
            }
        }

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
                        shape = RoundedCornerShape(
                            topStart = 14.dp,
                            topEnd = 14.dp,
                            bottomStart = if (msg.isUser) 14.dp else 4.dp,
                            bottomEnd = if (msg.isUser) 4.dp else 14.dp
                        ),
                        color = if (msg.isUser) {
                            if (lexiaColors.isDark) GoldPrimary else Navy800
                        } else {
                            lexiaColors.paperCard
                        },
                        border = if (msg.isUser) null else BorderStroke(1.dp, lexiaColors.cardBorder),
                        modifier = Modifier.widthIn(max = 310.dp)
                    ) {
                        Text(
                            text = msg.text,
                            modifier = Modifier.padding(14.dp),
                            style = MaterialTheme.typography.bodyMedium,
                            color = if (msg.isUser) {
                                if (lexiaColors.isDark) GoldInk else DarkCreamText
                            } else {
                                lexiaColors.textPrimary
                            }
                        )
                    }
                }
            }
        }

        Surface(
            color = lexiaColors.paperCard,
            border = BorderStroke(1.dp, lexiaColors.cardBorder),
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
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = GoldPrimary,
                        unfocusedBorderColor = lexiaColors.cardBorder,
                        focusedTextColor = lexiaColors.textPrimary,
                        unfocusedTextColor = lexiaColors.textPrimary,
                        focusedContainerColor = lexiaColors.warmSurface,
                        unfocusedContainerColor = lexiaColors.warmSurface
                    ),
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
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = GoldPrimary,
                        contentColor = GoldInk
                    ),
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("btn_send_chat")
                ) {
                    Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Enviar")
                }
            }
        }
    }
}
