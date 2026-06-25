package com.example.uitaskmanager.notification

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.uitaskmanager.data.TaskRepository

/**
 * Reagenda os lembretes ativos após o aparelho ser reiniciado.
 *
 * Os alarmes do [AlarmManager][android.app.AlarmManager] são perdidos quando o
 * dispositivo desliga; este receiver lê as tarefas salvas no banco (Room) e
 * reagenda aquelas que ainda estão ativas e com horário no futuro.
 *
 * Como o `onReceive` roda na thread principal e o Room não permite consultas
 * síncronas nela, usamos [goAsync] + uma thread em background.
 */
class BootReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Intent.ACTION_BOOT_COMPLETED) return

        val pendingResult = goAsync()
        Thread {
            try {
                val now = System.currentTimeMillis()
                TaskRepository.get(context).getAllSync()
                    .filter { it.enabled && it.timeInMillis > now }
                    .forEach { ReminderScheduler.schedule(context, it) }
            } finally {
                pendingResult.finish()
            }
        }.start()
    }
}
