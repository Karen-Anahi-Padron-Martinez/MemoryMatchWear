package mx.utng.kapm.memorymatchwear.data.repository

import kotlinx.coroutines.flow.Flow
import mx.utng.kapm.memorymatchwear.data.datasource.BestTimeDataSource
import mx.utng.kapm.memorymatchwear.domain.repository.BestTimeRepository

/**
 * Implementación concreta de BestTimeRepository.
 * Delega todo el trabajo real al DataSource — esta clase solo "traduce"
 * entre el contrato del dominio y la fuente de datos.
 */
class BestTimeRepositoryImpl(
    private val dataSource: BestTimeDataSource
) : BestTimeRepository {

    override fun getBestTime(): Flow<Int?> = dataSource.bestTimeFlow

    override fun getBestMoves(): Flow<Int?> = dataSource.bestMovesFlow

    override suspend fun saveBestTime(seconds: Int) {
        dataSource.saveBestTime(seconds)
    }

    override suspend fun saveBestMoves(moves: Int) {
        dataSource.saveBestMoves(moves)
    }
}