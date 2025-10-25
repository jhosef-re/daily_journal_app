package com.jh.daily_journal.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.jh.daily_journal.data.model.Entry
import kotlinx.coroutines.flow.Flow

@Dao
interface EntryDao {
    @Query("SELECT * FROM entries ORDER BY date DESC")
    fun getAllEntriesFlow(): Flow<List<Entry>>

    @Query("SELECT * FROM entries WHERE status = 0 ORDER BY date DESC")
    fun getAllEntriesActivate(): Flow<List<Entry>>

    @Insert(onConflict = OnConflictStrategy.Companion.REPLACE)
    suspend fun insert(entry: Entry)

    @Query("UPDATE entries SET status = :newStatus WHERE id = :entryId")
    suspend fun updateStatus(entryId: Int, newStatus: Boolean)

    @Delete
    suspend fun delete(entry: Entry)

    @Query("UPDATE entries SET mood = :newMood, note = :newNote WHERE id = :entryId")
    suspend fun updateEntry(entryId: Int, newMood: String, newNote: String)

    @Query("SELECT * FROM entries WHERE id = :entryId LIMIT 1")
    suspend fun getEntryById(entryId: Int): Entry?
}