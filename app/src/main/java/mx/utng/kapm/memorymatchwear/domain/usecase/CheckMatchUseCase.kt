package mx.utng.kapm.memorymatchwear.domain.usecase

import mx.utng.kapm.memorymatchwear.domain.model.GameState

/**
 * Verifica si las dos tarjetas actualmente seleccionadas hacen pareja.
 * Compara SÍMBOLOS, nunca IDs (criterio #5 del checklist).
 */
class CheckMatchUseCase {

    operator fun invoke(state: GameState): Boolean {
        val firstId = state.firstSelectedId ?: return false
        val secondId = state.secondSelectedId ?: return false

        val firstCard = state.cards.find { it.id == firstId } ?: return false
        val secondCard = state.cards.find { it.id == secondId } ?: return false

        return firstCard.symbol == secondCard.symbol
    }
}