package com.example.uitaskmanager.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

/**
 * DAO (Data Access Object) do Room: define as operações de banco sobre a tabela
 * `tasks`. O Room gera a implementação automaticamente em tempo de compilação.
 */
@Dao
interface TaskDao {

    /** Observa todas as tarefas ordenadas por horário (reativo, via Flow). */
    @Query("SELECT * FROM tasks ORDER BY timeInMillis ASC")
    fun observeAll(): Flow<List<Task>>

    /**
     * Versão síncrona usada pelos BroadcastReceivers (executada fora da thread
     * principal) para reagendar lembretes após o boot.
     */
    @Query("SELECT * FROM tasks ORDER BY timeInMillis ASC")
    fun getAllSync(): List<Task>

    @Query("SELECT * FROM tasks WHERE id = :id")
    suspend fun getById(id: Long): Task?

    /** Insere ou atualiza uma tarefa (upsert). */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(task: Task)

    @Delete
    suspend fun delete(task: Task)
}
