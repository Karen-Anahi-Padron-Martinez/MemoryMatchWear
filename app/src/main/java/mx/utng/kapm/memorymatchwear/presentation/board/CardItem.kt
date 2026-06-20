package mx.utng.kapm.memorymatchwear.presentation.board

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.wear.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.getValue
import mx.utng.kapm.memorymatchwear.domain.model.Card

/**
 * Tarjeta individual con animación de flip 3D.
 * La LÓGICA del juego no vive aquí — solo la presentación visual.
 * El delay y las reglas de "se puede tocar o no" ya vienen resueltas
 * en el Card que recibimos (isFlipped, isMatched).
 */
@Composable
fun CardItem(
    card: Card,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isShowingFront = card.isFlipped || card.isMatched

    val rotation by animateFloatAsState(
        targetValue = if (isShowingFront) 180f else 0f,
        animationSpec = tween(durationMillis = 400),
        label = "cardFlipRotation"
    )

    Box(
        modifier = modifier
            .aspectRatio(1f)
            .clip(RoundedCornerShape(8.dp))
            .background(
                if (card.isMatched) Color(0xFF2E7D32) // verde cuando ya hizo match
                else Color(0xFF424242)
            )
            .clickable(enabled = !card.isFlipped && !card.isMatched) { onClick() }
            .graphicsLayer {
                rotationY = rotation
                cameraDistance = 12f * density
            },
        contentAlignment = Alignment.Center
    ) {
        if (rotation <= 90f) {
            // Mitad 1 del giro: mostramos el reverso (boca abajo)
            CardBack()
        } else {
            // Mitad 2 del giro: mostramos el frente, compensando el espejo
            // con una segunda rotación de 180° (criterio #6 del checklist)
            Box(
                modifier = Modifier.graphicsLayer { rotationY = 180f }
            ) {
                CardFront(card)
            }
        }
    }
}

@Composable
private fun CardBack() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "?", fontSize = 20.sp, color = Color.White, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun CardFront(card: Card) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = card.symbol.emoji, fontSize = 18.sp)
    }
}