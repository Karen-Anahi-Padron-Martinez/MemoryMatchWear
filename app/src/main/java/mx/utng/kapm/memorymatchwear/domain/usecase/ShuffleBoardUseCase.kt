package mx.utng.kapm.memorymatchwear.domain.usecase


import mx.utng.kapm.memorymatchwear.domain.model.Card
import mx.utng.kapm.memorymatchwear.domain.model.CardSymbol
import mx.utng.kapm.memorymatchwear.domain.model.GameState

/**
 * Crea un tablero nuevo: toma los 6 símbolos, los duplica (2 de cada uno),
 * los mezcla aleatoriamente y construye el GameState inicial.
 */
class ShuffleBoardUseCase {

    operator fun invoke(): GameState {
        val cards = CardSymbol.entries
            .flatMap { symbol -> listOf(symbol, symbol) } // 2 de cada símbolo
            .shuffled()
            .mapIndexed { index, symbol ->
                Card(id = index, symbol = symbol)
            }

        return GameState(
            cards = cards,
            totalPairs = CardSymbol.entries.size
        )
    }
}