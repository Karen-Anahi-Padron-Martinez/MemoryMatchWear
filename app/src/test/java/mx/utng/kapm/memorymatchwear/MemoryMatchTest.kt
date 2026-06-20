package mx.utng.kapm.memorymatchwear

import mx.utng.kapm.memorymatchwear.domain.model.CardSymbol
import mx.utng.kapm.memorymatchwear.domain.usecase.CheckMatchUseCase
import mx.utng.kapm.memorymatchwear.domain.usecase.FlipCardUseCase
import mx.utng.kapm.memorymatchwear.domain.usecase.ShuffleBoardUseCase
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Tests de la lógica de dominio pura — corren sin emulador
 * porque domain no depende de Android (criterio #11 del checklist).
 */
class MemoryMatchTest {

    private val shuffleBoardUseCase = ShuffleBoardUseCase()
    private val flipCardUseCase = FlipCardUseCase()
    private val checkMatchUseCase = CheckMatchUseCase()

    @Test
    fun `shuffle produce exactamente 2 tarjetas de cada simbolo`() {
        val state = shuffleBoardUseCase()

        val counts = state.cards.groupingBy { it.symbol }.eachCount()

        assertEquals(CardSymbol.entries.size, counts.size)
        counts.values.forEach { count ->
            assertEquals(2, count)
        }
    }

    @Test
    fun `shuffle produce 12 cartas en total`() {
        val state = shuffleBoardUseCase()
        assertEquals(12, state.cards.size)
    }

    @Test
    fun `flip ignora tarjetas ya volteadas`() {
        var state = shuffleBoardUseCase()
        state = flipCardUseCase(state, state.cards[0].id)
        val stateAfterSecondTouch = flipCardUseCase(state, state.cards[0].id)

        assertEquals(state, stateAfterSecondTouch)
    }

    @Test
    fun `flip ignora tarjetas ya encontradas`() {
        val state = shuffleBoardUseCase()
        val matchedCard = state.cards[0].copy(isMatched = true)
        val stateWithMatch = state.copy(
            cards = state.cards.map { if (it.id == matchedCard.id) matchedCard else it }
        )

        val result = flipCardUseCase(stateWithMatch, matchedCard.id)

        assertEquals(stateWithMatch, result)
    }

    @Test
    fun `checkMatch compara simbolos no ids`() {
        var state = shuffleBoardUseCase()
        // Forzamos dos cartas del mismo símbolo aunque tengan IDs distintos
        val symbol = state.cards[0].symbol
        val pairCard = state.cards.first { it.symbol == symbol && it.id != state.cards[0].id }

        state = state.copy(
            firstSelectedId = state.cards[0].id,
            secondSelectedId = pairCard.id
        )

        assertTrue(checkMatchUseCase(state))
    }

    @Test
    fun `checkMatch retorna false si los simbolos son distintos`() {
        var state = shuffleBoardUseCase()
        val first = state.cards[0]
        val second = state.cards.first { it.symbol != first.symbol }

        state = state.copy(
            firstSelectedId = first.id,
            secondSelectedId = second.id
        )

        assertFalse(checkMatchUseCase(state))
    }
}