package mx.utng.kapm.memorymatchwear.presentation.board

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import mx.utng.kapm.memorymatchwear.domain.model.GameEffect
import mx.utng.kapm.memorymatchwear.domain.model.GameState
import mx.utng.kapm.memorymatchwear.domain.repository.BestTimeRepository
import mx.utng.kapm.memorymatchwear.domain.usecase.CheckMatchUseCase
import mx.utng.kapm.memorymatchwear.domain.usecase.FlipCardUseCase
import mx.utng.kapm.memorymatchwear.domain.usecase.ShuffleBoardUseCase

/**
 * Orquesta todos los casos de uso y expone el estado a la UI.
 * Toda la lógica de tiempo (delay 800ms, timer) vive aquí, NUNCA en el
 * Composable (criterio #7 del checklist).
 */
class MemoryViewModel(
    private val shuffleBoardUseCase: ShuffleBoardUseCase,
    private val flipCardUseCase: FlipCardUseCase,
    private val checkMatchUseCase: CheckMatchUseCase,
    private val bestTimeRepository: BestTimeRepository
) : ViewModel() {

    private val _state = MutableStateFlow(GameState())
    val state: StateFlow<GameState> = _state.asStateFlow()

    private val _effects = Channel<GameEffect>(Channel.BUFFERED)
    val effects = _effects.receiveAsFlow()

    val bestTime = bestTimeRepository.getBestTime()
    val bestMoves = bestTimeRepository.getBestMoves()

    private var timerJob: Job? = null

    init {
        startNewGame()
    }

    fun startNewGame() {
        timerJob?.cancel()
        _state.value = shuffleBoardUseCase()
        startTimer()
    }

    fun onCardClicked(cardId: Int) {
        val current = _state.value
        if (current.isInputLocked) return

        val newState = flipCardUseCase(current, cardId)
        _state.value = newState

        // Si ya hay dos tarjetas seleccionadas, evaluamos la jugada
        if (newState.firstSelectedId != null && newState.secondSelectedId != null) {
            evaluateMatch()
        }
    }

    private fun evaluateMatch() {
        viewModelScope.launch {
            val current = _state.value
            val isMatch = checkMatchUseCase(current)

            if (isMatch) {
                handleMatchFound(current)
            } else {
                handleMatchFailed(current)
            }
        }
    }

    private suspend fun handleMatchFound(current: GameState) {
        val updatedCards = current.cards.map { card ->
            if (card.id == current.firstSelectedId || card.id == current.secondSelectedId) {
                card.copy(isMatched = true)
            } else card
        }

        val newMatchedPairs = current.matchedPairs + 1
        val won = newMatchedPairs == current.totalPairs

        _state.value = current.copy(
            cards = updatedCards,
            firstSelectedId = null,
            secondSelectedId = null,
            matchedPairs = newMatchedPairs,
            isWon = won
        )

        _effects.send(GameEffect.MatchFound)

        if (won) {
            onGameWon()
        }
    }

    private suspend fun handleMatchFailed(current: GameState) {
        // Bloqueamos input durante la pausa para que el jugador vea las cartas
        _state.value = current.copy(isInputLocked = true)
        _effects.send(GameEffect.MatchFailed)

        delay(800) // la pausa vive aquí, no en el Composable

        val resetCards = _state.value.cards.map { card ->
            if (card.id == current.firstSelectedId || card.id == current.secondSelectedId) {
                card.copy(isFlipped = false)
            } else card
        }

        _state.value = _state.value.copy(
            cards = resetCards,
            firstSelectedId = null,
            secondSelectedId = null,
            isInputLocked = false
        )
    }

    private suspend fun onGameWon() {
        timerJob?.cancel()
        _effects.send(GameEffect.GameWon)

        val elapsed = _state.value.elapsedSeconds
        val moves = _state.value.moves

        val currentBest = bestTimeRepository.getBestTime()
        // Guardamos siempre: la VictoryScreen decide si es récord comparando
        bestTimeRepository.saveBestTime(elapsed)
        bestTimeRepository.saveBestMoves(moves)
    }

    private fun startTimer() {
        timerJob = viewModelScope.launch {
            while (true) {
                delay(1000)
                _state.value = _state.value.copy(
                    elapsedSeconds = _state.value.elapsedSeconds + 1
                )
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel() // criterio #9 del checklist
    }
}