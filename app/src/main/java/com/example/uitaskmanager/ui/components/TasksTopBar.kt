package com.example.uitaskmanager.ui.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/**
 * Barra superior do app: exibe o título e o interruptor de **alternância de tema**
 * (claro/escuro).
 *
 * @param isDarkTheme   indica se o tema escuro está ativo (controla o estado do Switch).
 * @param onToggleTheme callback chamado quando o usuário toca no interruptor.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TasksTopBar(
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit
) {
    TopAppBar(
        title = { Text("Lembretes", fontWeight = FontWeight.Bold) },
        actions = {
            // Indicador visual + interruptor de tema
            Text(if (isDarkTheme) "🌙" else "☀️")
            Switch(
                checked = isDarkTheme,
                onCheckedChange = { onToggleTheme() }
            )
            Spacer(Modifier.width(8.dp))
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary,
            actionIconContentColor = MaterialTheme.colorScheme.onPrimary
        )
    )
}
