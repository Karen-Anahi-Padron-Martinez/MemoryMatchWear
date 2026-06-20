package mx.utng.kapm.memorymatchwear.domain.repository

import kotlinx.coroutines.flow.Flow

/**
 * Contrato del dominio para guardar/leer el mejor tiempo y movimientos.
 * El dominio NO sabe que esto se guarda con DataStore — solo conoce
 * esta interfaz. Eso es justo lo que permite que domain no dependa de Android.
 */
interface BestTimeRepository {
    fun getBestTime(): Flow<Int?>
    fun getBestMoves(): Flow<Int?>
    suspend fun saveBestTime(seconds: Int)
    suspend fun saveBestMoves(moves: Int)
}