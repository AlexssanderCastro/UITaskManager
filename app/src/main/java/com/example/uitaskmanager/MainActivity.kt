package com.example.uitaskmanager

import android.Manifest
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.uitaskmanager.data.ThemeMode
import com.example.uitaskmanager.notification.NotificationHelper
import com.example.uitaskmanager.ui.TaskListScreen
import com.example.uitaskmanager.ui.TaskViewModel
import com.example.uitaskmanager.ui.theme.UITaskManagerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Garante que o canal de notificação exista assim que o app abre.
        NotificationHelper.ensureChannel(this)

        setContent {
            val viewModel: TaskViewModel = viewModel()

            // Solicita a permissão de notificação (Android 13+) na primeira abertura.
            val permissionLauncher = rememberLauncherForActivityResult(
                ActivityResultContracts.RequestPermission()
            ) { /* O usuário concedeu ou não; o app funciona nos dois casos. */ }

            LaunchedEffect(Unit) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                }
            }

            // Define o tema atual a partir da preferência salva pelo usuário.
            val systemDark = isSystemInDarkTheme()
            val isDark = when (viewModel.themeMode) {
                ThemeMode.SYSTEM -> systemDark
                ThemeMode.LIGHT -> false
                ThemeMode.DARK -> true
            }

            val tasks by viewModel.tasks.collectAsState()

            UITaskManagerTheme(darkTheme = isDark, dynamicColor = false) {
                TaskListScreen(
                    tasks = tasks,
                    isDarkTheme = isDark,
                    onToggleTheme = {
                        viewModel.updateThemeMode(
                            if (isDark) ThemeMode.LIGHT else ThemeMode.DARK
                        )
                    },
                    onAddTask = { title, category, message, timeInMillis ->
                        viewModel.addTask(title, category, message, timeInMillis)
                    },
                    onDeleteTask = { viewModel.deleteTask(it) },
                    onToggleEnabled = { viewModel.toggleEnabled(it) }
                )
            }
        }
    }
}
