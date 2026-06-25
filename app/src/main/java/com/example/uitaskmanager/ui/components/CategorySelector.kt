package com.example.uitaskmanager.ui.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.uitaskmanager.data.Categories

/**
 * Seletor de **categoria** usado no cadastro de tarefas.
 *
 * Mostra chips com as categorias sugeridas (toque para selecionar) e um campo de
 * texto que também aceita qualquer categoria digitada livremente.
 *
 * @param category         categoria atual.
 * @param onCategoryChange chamado quando o usuário escolhe um chip ou digita.
 */
@Composable
fun CategorySelector(
    category: String,
    onCategoryChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = "Categoria",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(8.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Categories.suggestions.forEach { suggestion ->
                FilterChip(
                    selected = category == suggestion,
                    onClick = { onCategoryChange(suggestion) },
                    label = { Text("${Categories.emojiFor(suggestion)} $suggestion") }
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = category,
            onValueChange = onCategoryChange,
            label = { Text("Categoria (ou digite outra)") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
