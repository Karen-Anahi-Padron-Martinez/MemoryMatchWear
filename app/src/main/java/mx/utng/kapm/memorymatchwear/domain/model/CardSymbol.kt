package mx.utng.kapm.memorymatchwear.domain.model

/**
 * Los 6 conceptos de Android que aparecen como parejas en el tablero.
 * Cada símbolo tiene un emoji y una etiqueta para mostrarse en pantalla.
 */
enum class CardSymbol(val emoji: String, val label: String) {
    STATE_FLOW("⚡", "StateFlow"),
    VIEW_MODEL("🏛", "ViewModel"),
    ROOM("🗄", "Room"),
    FLOW("🔄", "Flow"),
    COMPOSE("🎨", "Compose"),
    DATA_LAYER("🔗", "DataLayer")
}