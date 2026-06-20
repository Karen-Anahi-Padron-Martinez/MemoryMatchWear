package mx.utng.kapm.memorymatchwear.presentation

import android.os.Bundle
import android.os.VibrationEffect
import android.os.Vibrator
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import mx.utng.kapm.memorymatchwear.domain.model.GameEffect
import mx.utng.kapm.memorymatchwear.presentation.board.BoardScreen
import mx.utng.kapm.memorymatchwear.presentation.board.VictoryScreen

class GameActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MemoryMatchApp()
        }
    }

    @Composable
    private fun MemoryMatchApp() {
        val factory = remember { GameViewModelFactory(applicationContext) }
        val viewModel = viewModel<mx.utng.kapm.memorymatchwear.presentation.board.MemoryViewModel>(factory = factory)

        var showVictory by remember { mutableStateOf(false) }
        val state by viewModel.state.collectAsState()
        val bestTime by viewModel.bestTime.collectAsState(initial = null)

        if (showVictory) {
            VictoryScreen(
                elapsedSeconds = state.elapsedSeconds,
                moves = state.moves,
                previousBestTime = bestTime,
                onPlayAgain = {
                    showVictory = false
                    viewModel.startNewGame()
                }
            )
        } else {
            BoardScreen(
                viewModel = viewModel,
                onGameWon = { showVictory = true },
                onHapticFeedback = { effect -> triggerHaptic(effect) }
            )
        }
    }

    private fun triggerHaptic(effect: GameEffect) {
        val vibrator = getSystemService(Vibrator::class.java) ?: return

        val pattern = when (effect) {
            is GameEffect.MatchFound -> VibrationEffect.createOneShot(80, VibrationEffect.DEFAULT_AMPLITUDE)
            is GameEffect.MatchFailed -> VibrationEffect.createOneShot(150, VibrationEffect.DEFAULT_AMPLITUDE)
            is GameEffect.GameWon -> VibrationEffect.createWaveform(longArrayOf(0, 100, 50, 100, 50, 200), -1)
        }

        vibrator.vibrate(pattern)
    }
}