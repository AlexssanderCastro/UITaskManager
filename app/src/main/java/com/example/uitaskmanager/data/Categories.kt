package com.example.uitaskmanager.data

/**
 * Categorias sugeridas para as tarefas. O usuário pode escolher uma destas ou
 * digitar qualquer outra livremente no cadastro.
 */
object Categories {

    /** Lista de categorias sugeridas exibidas como chips na tela de cadastro. */
    val suggestions: List<String> = listOf(
        "Beber Água",
        "Estudar",
        "Medicamento",
        "Exercício",
        "Compromisso",
        "Trabalho"
    )

    /** Retorna um emoji representativo para a categoria (apenas estético). */
    fun emojiFor(category: String): String = when {
        category.contains("água", ignoreCase = true) ||
            category.contains("agua", ignoreCase = true) -> "💧"
        category.contains("estud", ignoreCase = true) -> "📚"
        category.contains("medic", ignoreCase = true) ||
            category.contains("remédio", ignoreCase = true) ||
            category.contains("remedio", ignoreCase = true) -> "💊"
        category.contains("exerc", ignoreCase = true) ||
            category.contains("treino", ignoreCase = true) -> "🏃"
        category.contains("compromiss", ignoreCase = true) ||
            category.contains("reuni", ignoreCase = true) -> "📅"
        category.contains("trabalho", ignoreCase = true) -> "💼"
        category.isBlank() -> "🔔"
        else -> "✅"
    }
}
