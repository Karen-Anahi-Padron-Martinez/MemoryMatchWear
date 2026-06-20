package mx.utng.kapm.memorymatchwear.presentation.board

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.Text
import mx.utng.kapm.memorymatchwear.domain.model.GameEffect

/**
 * Pantalla principal del tablero. Adapta la cuadrícula 3x4 a la
 * pantalla circular dejando un padding mayor para que las tarjetas
 * de las esquinas no se corten con el borde redondo del reloj.
 */
@Composable
fun BoardScreen(
    viewModel: MemoryViewModel,
    onGameWon: () -> Unit,
    onHapticFeedback: (GameEffect) -> Unit
) {
    val state by viewModel.state.collectAsState()

    // Escuchamos los efectos de una sola vez (vibración, navegación a victoria)
    LaunchedEffect(Unit) {
        viewModel.effects.collect { effect ->
            onHapticFeedback(effect)
            if (effect is GameEffect.GameWon) {
                onGameWon()
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 18.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "⏱ ${state.elapsedSeconds}s   🎯 ${state.moves}",
            modifier = Modifier.padding(bottom = 6.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
            modifier = Modifier
                .fillMaxSize()
                .aspectRatio(1f) // mantiene la cuadrícula cuadrada dentro del círculo
        ) {
            items(state.cards, key = { it.id }) { card ->
                CardItem(
                    card = card,
                    onClick = { viewModel.onCardClicked(card.id) }
                )
            }
        }
    }
}