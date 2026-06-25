package com.example.uitaskmanager.ui

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.uitaskmanager.data.Task
import com.example.uitaskmanager.data.TaskRepository
import com.example.uitaskmanager.data.ThemeMode
import com.example.uitaskmanager.data.ThemePreferences
import com.example.uitaskmanager.notification.ReminderScheduler
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * ViewModel que conecta a UI (Compose) ao banco de dados (Room) e ao agendamento
 * de lembretes. Mantém o estado da lista de tarefas (observada do Room) e da
 * preferência de tema.
 */
class TaskViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = TaskRepository.get(application)
    private val themePreferences = ThemePreferences.get(application)

    /**
     * Lista de tarefas observada do banco (Room -> Flow -> StateFlow). Sempre que
     * o banco muda, a UI é atualizada automaticamente.
     */
    val tasks: StateFlow<List<Task>> = repository.tasks
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    /** Modo de tema atual (claro/escuro/sistema), observado pela tela. */
    var themeMode by mutableStateOf(themePreferences.getThemeMode())
        private set

    /** Cadastra uma nova tarefa e agenda a notificação correspondente. */
    fun addTask(title: String, category: String, message: String, timeInMillis: Long) {
        if (title.isBlank() || timeInMillis <= System.currentTimeMillis()) return

        val finalMessage = message.ifBlank { "Está na hora de: $title" }
        val task = Task(
            id = System.currentTimeMillis(),
            title = title.trim(),
            category = category.trim(),
            message = finalMessage.trim(),
            timeInMillis = timeInMillis,
            enabled = true
        )
        viewModelScope.launch {
            repository.add(task)
            ReminderScheduler.schedule(getApplication(), task)
        }
    }

    /** Remove a tarefa e cancela seu lembrete. */
    fun deleteTask(task: Task) {
        ReminderScheduler.cancel(getApplication(), task.id)
        viewModelScope.launch { repository.delete(task) }
    }

    /** Ativa/desativa o lembrete da tarefa, reagendando ou cancelando o alarme. */
    fun toggleEnabled(task: Task) {
        val updated = task.copy(enabled = !task.enabled)
        if (updated.enabled) {
            ReminderScheduler.schedule(getApplication(), updated)
        } else {
            ReminderScheduler.cancel(getApplication(), updated.id)
        }
        viewModelScope.launch { repository.update(updated) }
    }

    /** Atualiza e persiste o modo de tema escolhido pelo usuário. */
    fun updateThemeMode(mode: ThemeMode) {
        themePreferences.setThemeMode(mode)
        themeMode = mode
    }
}
