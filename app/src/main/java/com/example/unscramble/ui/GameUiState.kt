package com.example.unscramble.ui

/**
 * Todo lo que la pantalla necesita para dibujarse. Vive en el ViewModel,
 * no en el composable, para que sobreviva a las recomposiciones y a
 * cambios de configuración como rotar el celular.
 */
data class GameUiState(
    val currentScrambledWord: String = "",
    val currentWordCount: Int = 1,
    val score: Int = 0,
    val isGuessedWordWrong: Boolean = false,
    val isGameOver: Boolean = false
)
