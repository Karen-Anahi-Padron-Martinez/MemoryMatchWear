
# Memory Match — Wear OS

Juego de memoria para relojes inteligentes con Wear OS, desarrollado con Jetpack Compose y arquitectura Clean Architecture.

##  ¿Qué hace el juego?
El tablero tiene 12 tarjetas (6 pares) con conceptos de Android, dispuestas en una cuadrícula 3×4 sobre pantalla circular. El jugador toca una tarjeta → se anima el flip y se revela el ícono → toca una segunda → si coinciden permanecen visibles → si no, se voltean de nuevo tras una pausa de 800ms.

### Las 6 parejas de conceptos Android
| Emoji | Concepto |
|-------|----------|
| ⚡ | StateFlow |
| 🏛 | ViewModel |
| 🗄 | Room |
| 🔄 | Flow |
| 🎨 | Compose |
| 🔗 | DataLayer |

## 🏗️ Arquitectura
El proyecto sigue **Clean Architecture** con 3 capas bien separadas:
domain/         ← Modelos y casos de uso (sin dependencias de Android)

data/           ← DataStore para persistir mejor tiempo y movimientos

presentation/   ← ViewModel + Composables de Wear OS

## 📂 Estructura del proyecto
app/src/main/java/mx/utng/memorymatch/

├── domain/

│   ├── model/

│   │   ├── Card.kt

│   │   ├── CardSymbol.kt

│   │   ├── GameState.kt

│   │   └── GameEffect.kt

│   ├── usecase/

│   │   ├── ShuffleBoardUseCase.kt

│   │   ├── FlipCardUseCase.kt

│   │   └── CheckMatchUseCase.kt

│   └── repository/

│       └── BestTimeRepository.kt

├── data/

│   ├── datasource/

│   │   └── BestTimeDataSource.kt

│   └── repository/

│       └── BestTimeRepositoryImpl.kt

└── presentation/

├── GameActivity.kt

├── GameViewModelFactory.kt

└── board/

├── MemoryViewModel.kt

├── BoardScreen.kt

├── CardItem.kt

└── VictoryScreen.kt

## 🛠️ Stack tecnológico
- **Wear OS** con Jetpack Compose para Wear
- **ViewModel + StateFlow** para gestión de estado inmutable
- **DataStore Preferences** para persistencia del mejor tiempo
- **Coroutines** para el timer y el delay de 800ms
- **Channel** para efectos hápticos de una sola vez
- **DI manual** (sin Hilt/Dagger) con ViewModelFactory

## ✅ Checklist de calidad
- [x] Modelos de dominio sin dependencias de Android
- [x] Casos de uso como funciones puras
- [x] GameState 100% inmutable (todo `val`, cambios con `.copy()`)
- [x] FlipCardUseCase ignora toques inválidos
- [x] CheckMatchUseCase compara símbolos, no IDs
- [x] Animación flip 3D con `graphicsLayer` y rotación compensada
- [x] Delay de 800ms vive en el ViewModel, no en el Composable
- [x] Efectos hápticos por `Channel` separado del `StateFlow`
- [x] `timerJob` cancelado en `onCleared()`
- [x] VictoryScreen compara contra récord previo
- [x] 6 tests unitarios sin emulador
- [x] Historial Git con Conventional Commits + tag v1.0.0

## 🧪 Correr los tests
```bash
./gradlew :app:test
```

## 🚀 Mejoras futuras
- Comparación precisa de récord previo antes de guardar el nuevo tiempo
- Animación de celebración al ganar con confeti
- Dificultades: fácil (4 pares), normal (6 pares), difícil (8 pares)
- Sonidos además de vibración háptica

## 👩‍💻 Autora
Karen Anahí Padrón Martínez — UTNG
