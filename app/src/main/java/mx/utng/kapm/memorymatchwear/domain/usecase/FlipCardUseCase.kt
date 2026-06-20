package mx.utng.kapm.memorymatchwear.domain.usecase

import mx.utng.kapm.memorymatchwear.domain.model.GameState

/**
 * Voltea una tarjeta si la jugada es válida.
 * Ignora el toque (retorna el mismo estado) si:
 *  - el input está bloqueado (durante la animación de fallo)
 *  - la tarjeta ya está volteada
 *  - la tarjeta ya fue encontrada (matched)
 *  - ya hay dos tarjetas seleccionadas esperando verificación
 * (criterio #4 del checklist)
 */
class FlipCardUseCase {

    operator fun invoke(state: GameState, cardId: Int): GameState {
        if (state.isInputLocked) return state

        val card = state.cards.find { it.id == cardId } ?: return state
        if (card.isFlipped || card.isMatched) return state

        // Ya hay dos seleccionadas: ignorar toques extra
        if (state.firstSelectedId != null && state.secondSelectedId != null) return state

        val updatedCards = state.cards.map {
            if (it.id == cardId) it.copy(isFlipped = true) else it
        }

        return if (state.firstSelectedId == null) {
            state.copy(
                cards = updatedCards,
                firstSelectedId = cardId
            )
        } else {
            state.copy(
                cards = updatedCards,
                secondSelectedId = cardId,
                moves = state.moves + 1
            )
        }
    }
}