package mx.utng.kapm.memorymatchwear.data.datasource

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Extensión a nivel de archivo: crea el DataStore asociado al Context
private val Context.dataStore by preferencesDataStore(name = "memory_match_prefs")

/**
 * Fuente de datos concreta: lee y escribe en DataStore Preferences.
 * Esta es la única clase del proyecto que "sabe" cómo se persisten los datos.
 */
class BestTimeDataSource(private val context: Context) {

    private val bestTimeKey = intPreferencesKey("best_time_seconds")
    private val bestMovesKey = intPreferencesKey("best_moves")

    val bestTimeFlow: Flow<Int?> = context.dataStore.data.map { prefs ->
        prefs[bestTimeKey]
    }

    val bestMovesFlow: Flow<Int?> = context.dataStore.data.map { prefs ->
        prefs[bestMovesKey]
    }

    suspend fun saveBestTime(seconds: Int) {
        context.dataStore.edit { prefs ->
            prefs[bestTimeKey] = seconds
        }
    }

    suspend fun saveBestMoves(moves: Int) {
        context.dataStore.edit { prefs ->
            prefs[bestMovesKey] = moves
        }
    }
}