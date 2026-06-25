package com.example.uitaskmanager.notification

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/**
 * Recebe o broadcast disparado pelo [AlarmManager][android.app.AlarmManager] no
 * horário programado e exibe a notificação do lembrete. Funciona mesmo com o
 * aplicativo fechado.
 */
class ReminderReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val id = intent.getLongExtra(EXTRA_ID, 0L)
        val title = intent.getStringExtra(EXTRA_TITLE) ?: "Lembrete"
        val category = intent.getStringExtra(EXTRA_CATEGORY) ?: ""
        val message = intent.getStringExtra(EXTRA_MESSAGE)
            ?: "Está na hora da sua tarefa!"

        NotificationHelper.showReminder(
            context = context,
            notificationId = id.toInt(),
            title = title,
            category = category,
            message = message
        )
    }

    companion object {
        const val EXTRA_ID = "extra_id"
        const val EXTRA_TITLE = "extra_title"
        const val EXTRA_CATEGORY = "extra_category"
        const val EXTRA_MESSAGE = "extra_message"
    }
}
