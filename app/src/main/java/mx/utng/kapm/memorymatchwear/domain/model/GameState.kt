package mx.utng.kapm.memorymatchwear.domain.model

/**
 * Estado inmutable completo del juego en un momento dado.
 * La UI (Compose) observa este estado y se redibuja cuando cambia.
 */
data class GameState(
    val cards: List<Card> = emptyList(),
    val firstSelectedId: Int? = null,
    val secondSelectedId: Int? = null,
    val matchedPairs: Int = 0,
    val totalPairs: Int = 6,
    val isWon: Boolean = false,
    val elapsedSeconds: Int = 0,
    val moves: Int = 0,
    val isInputLocked: Boolean = false // true durante la pausa de 800ms al fallar
)