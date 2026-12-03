package com.example.lexiapy.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import com.example.lexiapy.ui.screens.*

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Home : Screen("home", "Inicio", Icons.Default.Home)
    object Calculadoras : Screen("calculadoras", "Calculadoras", Icons.Default.Calculate)
    object Jurisprudencia : Screen("jurisprudencia", "Jurisprudencia", Icons.Default.Gavel)
    object Contratos : Screen("contratos", "Contratos", Icons.Default.Description)
    object Asistente : Screen("asistente", "Asistente", Icons.Default.SmartToy)
    object Vigilancia : Screen("vigilancia", "Vigilancia", Icons.Default.Visibility)
    object Fuentes : Screen("fuentes", "Fuentes", Icons.Default.AccountBalance)
    object Precios : Screen("precios", "Precios", Icons.Default.Star)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LexiaApp() {
    var currentRoute by remember { mutableStateOf("home") }

    val items = listOf(
        Screen.Home,
        Screen.Calculadoras,
        Screen.Jurisprudencia,
        Screen.Contratos,
        Screen.Asistente,
        Screen.Vigilancia
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("LEX IA PY • Paraguay") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                ),
                actions = {
                    IconButton(onClick = { currentRoute = "precios" }) {
                        Icon(Icons.Default.Star, contentDescription = "Precios", tint = MaterialTheme.colorScheme.secondary)
                    }
                    IconButton(onClick = { currentRoute = "fuentes" }) {
                        Icon(Icons.Default.Info, contentDescription = "Fuentes", tint = MaterialTheme.colorScheme.onPrimary)
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                items.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = screen.title) },
                        label = { Text(screen.title) },
                        selected = currentRoute == screen.route,
                        onClick = { currentRoute = screen.route },
                        modifier = Modifier.testTag("nav_${screen.route}")
                    )
                }
            }
        }
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            color = MaterialTheme.colorScheme.background
        ) {
            when (currentRoute) {
                "home" -> HomeScreen(onNavigate = { route -> currentRoute = route })
                "calculadoras" -> CalculadorasScreen()
                "jurisprudencia" -> JurisprudenciaScreen()
                "contratos" -> ContratosScreen()
                "asistente" -> AsistenteScreen()
                "vigilancia" -> VigilanciaScreen()
                "fuentes" -> FuentesScreen()
                "precios" -> PreciosScreen()
                else -> HomeScreen(onNavigate = { route -> currentRoute = route })
            }
        }
    }
}
