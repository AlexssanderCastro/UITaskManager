package com.example.uitaskmanager.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidade do banco de dados Room que representa uma tarefa/lembrete do cotidiano
 * (ex.: beber água, estudar, tomar medicamento, exercícios, compromissos).
 *
 * Cada linha da tabela `tasks` corresponde a uma tarefa.
 *
 * @param id           Identificador único (chave primária). Também é usado como
 *                     requestCode do alarme e como id da notificação.
 * @param title        Título da tarefa (obrigatório).
 * @param category     Categoria livre (ex.: "Beber Água", "Estudar", "Medicamento").
 * @param message      Mensagem personalizada exibida na notificação.
 * @param timeInMillis Horário programado do lembrete (epoch em milissegundos).
 * @param enabled      Indica se o lembrete está ativo (alarme agendado).
 */
@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey val id: Long,
    val title: String,
    val category: String,
    val message: String,
    val timeInMillis: Long,
    val enabled: Boolean = true
)
