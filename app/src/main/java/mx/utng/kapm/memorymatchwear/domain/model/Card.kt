package mx.utng.kapm.memorymatchwear.domain.model

/**
 * Representa una tarjeta individual del tablero.
 * Es INMUTABLE: cualquier cambio se hace con .copy(), nunca asignando
 * directamente a una propiedad (por eso todo es `val`).
 */
data class Card(
    val id: Int,
    val symbol: CardSymbol,
    val isFlipped: Boolean = false,
    val isMatched: Boolean = false
)