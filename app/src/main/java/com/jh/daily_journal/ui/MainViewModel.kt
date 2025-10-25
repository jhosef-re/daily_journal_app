package com.jh.daily_journal.ui

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.jh.daily_journal.data.database.AppDatabase
import com.jh.daily_journal.data.model.Entry
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import java.time.LocalDate

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val TAG = "MainViewModel_DEBUG"

    private val db = Room.databaseBuilder(
        application,
        AppDatabase::class.java,
        "daily_journal_db"
    )
        .fallbackToDestructiveMigration()
        .build()

    private val entryDao = db.entryDao()

    init {
        // 🔍 DEBUG: Ver toda la BD al iniciar
        viewModelScope.launch {
            entryDao.getAllEntriesFlow().collect { allEntries ->
                Log.d(TAG, "═══════════════════════════════════")
                Log.d(TAG, "📊 TOTAL EN BASE DE DATOS: ${allEntries.size}")
                Log.d(TAG, "═══════════════════════════════════")
                allEntries.forEachIndexed { index, entry ->
                    Log.d(TAG, "[$index] ID: ${entry.id}")
                    Log.d(TAG, "     Fecha: ${entry.date}")
                    Log.d(TAG, "     Mood: ${entry.mood}")
                    Log.d(TAG, "     Nota: ${entry.note}")
                    Log.d(TAG, "     Status: ${entry.status} (${if (entry.status) "ARCHIVADO" else "ACTIVO"})")
                    Log.d(TAG, "     ---")
                }
                Log.d(TAG, "═══════════════════════════════════")
            }
        }

        // 🔍 DEBUG: Ver entradas "activas" específicamente
        viewModelScope.launch {
            entryDao.getAllEntriesActivate().collect { activeEntries ->
                Log.d(TAG, "🟢 ENTRADAS ACTIVAS (status=false): ${activeEntries.size}")
                activeEntries.forEach { entry ->
                    Log.d(TAG, "   ✓ ID ${entry.id}: ${entry.mood} - ${entry.date}")
                }
            }
        }
    }

    fun insertEntry(mood: String, note: String) {
        viewModelScope.launch {
            val currentDate = LocalDate.now().toString()
            val entry = Entry(
                mood = mood,
                note = note,
                status = false, // ✅ FALSE = activo (no archivado)
                date = currentDate
            )

            Log.d(TAG, "💾 INTENTANDO INSERTAR:")
            Log.d(TAG, "   Mood: $mood")
            Log.d(TAG, "   Nota: $note")
            Log.d(TAG, "   Status: false (ACTIVO)")
            Log.d(TAG, "   Fecha: $currentDate")

            try {
                entryDao.insert(entry)
                Log.d(TAG, "✅ INSERCIÓN EXITOSA")

                // Verificar inmediatamente después de insertar
                delay(500)
                val allEntries = entryDao.getAllEntriesFlow()
                allEntries.collect { entries ->
                    Log.d(TAG, "🔄 VERIFICACIÓN POST-INSERCIÓN: ${entries.size} entradas totales")
                }
            } catch (e: Exception) {
                Log.e(TAG, "❌ ERROR AL INSERTAR: ${e.message}")
                e.printStackTrace()
            }
        }
    }

    fun getAllEntries(): Flow<List<Entry>> {
        Log.d(TAG, "📖 Solicitando TODAS las entradas")
        return entryDao.getAllEntriesFlow()
    }

    fun getAllEntriesActivate(): Flow<List<Entry>> {
        Log.d(TAG, "📗 Solicitando entradas ACTIVAS (status=false)")
        return entryDao.getAllEntriesActivate()
    }

    fun updateStatus(entryId: Int, newStatus: Boolean) {
        viewModelScope.launch {
            Log.d(TAG, "🔄 Actualizando entrada $entryId a status=$newStatus")
            try {
                entryDao.updateStatus(entryId, newStatus)
                Log.d(TAG, "✅ Status actualizado correctamente")
            } catch (e: Exception) {
                Log.e(TAG, "❌ ERROR al actualizar status: ${e.message}")
            }
        }
    }

    // 🆕 Método para actualizar una entrada completa
    fun updateEntry(entryId: Int, newMood: String, newNote: String) {
        viewModelScope.launch {
            Log.d(TAG, "✏️ Actualizando entrada $entryId")
            Log.d(TAG, "   Nuevo mood: $newMood")
            Log.d(TAG, "   Nueva nota: $newNote")
            try {
                entryDao.updateEntry(entryId, newMood, newNote)
                Log.d(TAG, "✅ Entrada actualizada correctamente")
            } catch (e: Exception) {
                Log.e(TAG, "❌ ERROR al actualizar entrada: ${e.message}")
                e.printStackTrace()
            }
        }
    }

    // 🆕 Obtener entrada por ID
    suspend fun getEntryById(entryId: Int): Entry? {
        return try {
            entryDao.getEntryById(entryId)
        } catch (e: Exception) {
            Log.e(TAG, "❌ ERROR al obtener entrada: ${e.message}")
            null
        }
    }

    // 🆕 MÉTODO DE PRUEBA: Insertar entrada de prueba
    fun insertTestEntry() {
        viewModelScope.launch {
            val testEntry = Entry(
                mood = "Genial",
                note = "Esta es una entrada de prueba automática",
                status = false,
                date = LocalDate.now().toString()
            )
            Log.d(TAG, "🧪 Insertando entrada de PRUEBA...")
            entryDao.insert(testEntry)
            Log.d(TAG, "✅ Entrada de prueba insertada")
        }
    }

    // 🆕 Limpiar toda la base de datos
    fun clearDatabase() {
        viewModelScope.launch {
            db.clearAllTables()
            Log.d(TAG, "🗑️ Base de datos completamente limpiada")
        }
    }
}

// Función de extensión para delay
suspend fun delay(timeMillis: Long) {
    kotlinx.coroutines.delay(timeMillis)
}