package mx.utng.kapm.memorymatchwear.presentation

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import mx.utng.kapm.memorymatchwear.data.datasource.BestTimeDataSource
import mx.utng.kapm.memorymatchwear.data.repository.BestTimeRepositoryImpl
import mx.utng.kapm.memorymatchwear.domain.usecase.CheckMatchUseCase
import mx.utng.kapm.memorymatchwear.domain.usecase.FlipCardUseCase
import mx.utng.kapm.memorymatchwear.domain.usecase.ShuffleBoardUseCase
import mx.utng.kapm.memorymatchwear.presentation.board.MemoryViewModel

/**
 * Grafo de dependencias explícito (DI manual, sin Hilt/Dagger).
 * Aquí se "cablean" todas las piezas: datasource -> repository -> usecases -> ViewModel.
 */
class GameViewModelFactory(
    private val context: Context
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MemoryViewModel::class.java)) {
            val dataSource = BestTimeDataSource(context.applicationContext)
            val repository = BestTimeRepositoryImpl(dataSource)

            @Suppress("UNCHECKED_CAST")
            return MemoryViewModel(
                shuffleBoardUseCase = ShuffleBoardUseCase(),
                flipCardUseCase = FlipCardUseCase(),
                checkMatchUseCase = CheckMatchUseCase(),
                bestTimeRepository = repository
            ) as T
        }
        throw IllegalArgumentException("ViewModel desconocido: ${modelClass.name}")
    }
}