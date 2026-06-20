package mx.utng.kapm.memorymatchwear.domain.model


/**
 * Eventos de una sola vez (no son "estado" persistente).
 * Viajan por un Channel separado del StateFlow del juego (criterio #8
 * del checklist), porque no tiene sentido "recordar" una vibración
 * cuando la pantalla se redibuja.
 */
sealed interface GameEffect {
    data object MatchFound : GameEffect
    data object MatchFailed : GameEffect
    data object GameWon : GameEffect
}