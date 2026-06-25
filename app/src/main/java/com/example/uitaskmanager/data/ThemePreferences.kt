package com.example.uitaskmanager.data

import android.content.Context

/** Modos de tema suportados pelo aplicativo. */
enum class ThemeMode {
    /** Segue a configuração do sistema (padrão na primeira execução). */
    SYSTEM,

    /** Tema claro forçado pelo usuário. */
    LIGHT,

    /** Tema escuro forçado pelo usuário. */
    DARK
}

/**
 * Persiste a preferência de tema escolhida pelo usuário em SharedPreferences,
 * garantindo que o estado selecionado (claro/escuro) seja mantido entre sessões.
 */
class ThemePreferences private constructor(context: Context) {

    private val prefs = context.applicationContext
        .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getThemeMode(): ThemeMode {
        val name = prefs.getString(KEY_THEME, ThemeMode.SYSTEM.name) ?: ThemeMode.SYSTEM.name
        return runCatching { ThemeMode.valueOf(name) }.getOrDefault(ThemeMode.SYSTEM)
    }

    fun setThemeMode(mode: ThemeMode) {
        prefs.edit().putString(KEY_THEME, mode.name).apply()
    }

    companion object {
        private const val PREFS_NAME = "settings_prefs"
        private const val KEY_THEME = "theme_mode"

        @Volatile
        private var instance: ThemePreferences? = null

        fun get(context: Context): ThemePreferences =
            instance ?: synchronized(this) {
                instance ?: ThemePreferences(context).also { instance = it }
            }
    }
}
