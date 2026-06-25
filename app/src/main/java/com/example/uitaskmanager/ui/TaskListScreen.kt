package com.example.uitaskmanager.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.uitaskmanager.data.Task
import com.example.uitaskmanager.ui.components.EmptyState
import com.example.uitaskmanager.ui.components.TaskItem
import com.example.uitaskmanager.ui.components.TasksTopBar
import com.example.uitaskmanager.ui.theme.UITaskManagerTheme

/**
 * Tela principal. Apenas **orquestra** os componentes reutilizáveis
 * ([TasksTopBar], [TaskItem], [EmptyState]) e o diálogo de cadastro
 * ([AddTaskDialog]); a lógica de cada elemento vive em seu próprio arquivo.
 */
@Composable
fun TaskListScreen(
    tasks: List<Task>,
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    onAddTask: (title: String, category: String, message: String, timeInMillis: Long) -> Unit,
    onDeleteTask: (Task) -> Unit,
    onToggleEnabled: (Task) -> Unit
) {
    var showAddDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TasksTopBar(isDarkTheme = isDarkTheme, onToggleTheme = onToggleTheme)
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddDialog = true },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Text("＋", style = MaterialTheme.typography.headlineMedium)
            }
        }
    ) { innerPadding ->
        if (tasks.isEmpty()) {
            EmptyState(modifier = Modifier.padding(innerPadding))
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(tasks, key = { it.id }) { task ->
                    TaskItem(
                        task = task,
                        onToggleEnabled = { onToggleEnabled(task) },
                        onDelete = { onDeleteTask(task) }
                    )
                }
            }
        }
    }

    if (showAddDialog) {
        AddTaskDialog(
            onDismiss = { showAddDialog = false },
            onConfirm = { title, category, message, timeInMillis ->
                onAddTask(title, category, message, timeInMillis)
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun TaskListPreview() {
    val sample = listOf(
        Task(1, "Beber água", "Beber Água", "Hora de se hidratar!", System.currentTimeMillis() + 3_600_000, true),
        Task(2, "Estudar Compose", "Estudar", "Revisar notificações", System.currentTimeMillis() + 7_200_000, false)
    )
    UITaskManagerTheme(darkTheme = false) {
        TaskListScreen(
            tasks = sample,
            isDarkTheme = false,
            onToggleTheme = {},
            onAddTask = { _, _, _, _ -> },
            onDeleteTask = {},
            onToggleEnabled = {}
        )
    }
}
