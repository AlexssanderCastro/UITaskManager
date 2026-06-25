package com.example.uitaskmanager.data

import android.content.Context
import kotlinx.coroutines.flow.Flow

/**
 * Repositório de tarefas: camada intermediária entre a UI/ViewModel e o banco de
 * dados Room (Repository Pattern). A interface pública esconde os detalhes do
 * Room, expondo a lista como [Flow] (reativo) e operações `suspend`.
 *
 * Implementado como Singleton para ser compartilhado pela UI e pelos
 * BroadcastReceivers.
 */
class TaskRepository private constructor(context: Context) {

    private val dao = AppDatabase.get(context).taskDao()

    /** Fluxo reativo com todas as tarefas (atualiza a UI automaticamente). */
    val tasks: Flow<List<Task>> = dao.observeAll()

    suspend fun add(task: Task) = dao.upsert(task)

    suspend fun update(task: Task) = dao.upsert(task)

    suspend fun delete(task: Task) = dao.delete(task)

    suspend fun getById(id: Long): Task? = dao.getById(id)

    /** Leitura síncrona para uso em background (ex.: reagendar após o boot). */
    fun getAllSync(): List<Task> = dao.getAllSync()

    companion object {
        @Volatile
        private var instance: TaskRepository? = null

        fun get(context: Context): TaskRepository =
            instance ?: synchronized(this) {
                instance ?: TaskRepository(context).also { instance = it }
            }
    }
}
