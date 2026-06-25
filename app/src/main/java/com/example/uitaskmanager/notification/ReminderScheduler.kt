package com.example.uitaskmanager.notification

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import com.example.uitaskmanager.data.Task

/**
 * Responsável por agendar e cancelar os lembretes usando o [AlarmManager].
 *
 * O AlarmManager dispara um broadcast para o [ReminderReceiver] no horário
 * programado, mesmo que o aplicativo esteja fechado. Quando possível, usa alarme
 * exato ([AlarmManager.setExactAndAllowWhileIdle]); caso a permissão de alarme
 * exato não esteja disponível, faz um agendamento aproximado como alternativa.
 */
object ReminderScheduler {

    /**
     * Agenda o lembrete da [task] para [Task.timeInMillis].
     * Se o horário já passou, nada é agendado.
     */
    fun schedule(context: Context, task: Task) {
        if (task.timeInMillis <= System.currentTimeMillis()) return

        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val pendingIntent = buildPendingIntent(context, task)

        try {
            val canExact = Build.VERSION.SDK_INT < Build.VERSION_CODES.S ||
                alarmManager.canScheduleExactAlarms()

            if (canExact) {
                alarmManager.setExactAndAllowWhileIdle(
                    AlarmManager.RTC_WAKEUP,
                    task.timeInMillis,
                    pendingIntent
                )
            } else {
                // Sem permissão de alarme exato: agenda de forma aproximada.
                alarmManager.setAndAllowWhileIdle(
                    AlarmManager.RTC_WAKEUP,
                    task.timeInMillis,
                    pendingIntent
                )
            }
        } catch (e: SecurityException) {
            alarmManager.setAndAllowWhileIdle(
                AlarmManager.RTC_WAKEUP,
                task.timeInMillis,
                pendingIntent
            )
        }
    }

    /** Cancela o lembrete agendado para a tarefa de id [taskId]. */
    fun cancel(context: Context, taskId: Long) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(context, ReminderReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            taskId.toInt(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        alarmManager.cancel(pendingIntent)
        pendingIntent.cancel()
    }

    private fun buildPendingIntent(context: Context, task: Task): PendingIntent {
        val intent = Intent(context, ReminderReceiver::class.java).apply {
            putExtra(ReminderReceiver.EXTRA_ID, task.id)
            putExtra(ReminderReceiver.EXTRA_TITLE, task.title)
            putExtra(ReminderReceiver.EXTRA_CATEGORY, task.category)
            putExtra(ReminderReceiver.EXTRA_MESSAGE, task.message)
        }
        return PendingIntent.getBroadcast(
            context,
            task.id.toInt(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }
}
