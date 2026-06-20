package mx.utng.kapm.memorymatchwear.presentation.board

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.Button
import androidx.wear.compose.material.Text

/**
 * Pantalla de victoria. Compara elapsedSeconds contra bestTime para
 * decidir si mostramos "¡Nuevo récord!" (criterio #10 del checklist).
 *
 * IMPORTANTE: bestTime que recibe esta pantalla debe ser el valor
 * GUARDADO ANTES de esta partida (el récord previo), no el que se
 * acaba de guardar — si no, siempre va a decir "nuevo récord".
 */
@Composable
fun VictoryScreen(
    elapsedSeconds: Int,
    moves: Int,
    previousBestTime: Int?,
    onPlayAgain: () -> Unit
) {
    val isNewRecord = previousBestTime == null || elapsedSeconds < previousBestTime

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "🏆 ¡Ganaste!", fontWeight = FontWeight.Bold)

        if (isNewRecord) {
            Text(text = "✨ ¡Nuevo récord!")
        }

        Text(text = "Tiempo: ${elapsedSeconds}s")
        Text(text = "Movimientos: $moves")

        Button(onClick = onPlayAgain) {
            Text(text = "Reintentar")
        }
    }
}