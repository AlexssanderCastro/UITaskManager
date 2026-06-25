package com.example.uitaskmanager.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.uitaskmanager.data.Categories
import com.example.uitaskmanager.data.Task
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Card que representa **uma tarefa** na lista. Mostra o emoji da categoria,
 * o título, a categoria, a data/hora do lembrete e o status. À direita, um
 * interruptor para ativar/desativar o lembrete e um botão para excluir.
 *
 * @param task            a tarefa a ser exibida.
 * @param onToggleEnabled chamado ao ativar/desativar o lembrete.
 * @param onDelete        chamado ao excluir a tarefa.
 */
@Composable
fun TaskItem(
    task: Task,
    onToggleEnabled: () -> Unit,
    onDelete: () -> Unit
) {
    val dateFormat = remember {
        SimpleDateFormat("EEE, dd/MM/yyyy 'às' HH:mm", Locale.forLanguageTag("pt-BR"))
    }
    val isPast = task.timeInMillis <= System.currentTimeMillis()

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Avatar com emoji da categoria
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Text(Categories.emojiFor(task.category), style = MaterialTheme.typography.titleLarge)
            }

            Spacer(Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                if (task.category.isNotBlank()) {
                    Text(
                        text = task.category,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Spacer(Modifier.size(4.dp))
                Text(
                    text = dateFormat.format(Date(task.timeInMillis)),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                val status = when {
                    isPast -> "Horário já passou"
                    task.enabled -> "Lembrete ativo"
                    else -> "Lembrete desativado"
                }
                Text(
                    text = status,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (task.enabled && !isPast)
                        MaterialTheme.colorScheme.secondary
                    else
                        MaterialTheme.colorScheme.outline
                )
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Switch(
                    checked = task.enabled,
                    onCheckedChange = { onToggleEnabled() }
                )
                IconButton(onClick = onDelete) {
                    Text("🗑️", style = MaterialTheme.typography.titleMedium)
                }
            }
        }
    }
}
