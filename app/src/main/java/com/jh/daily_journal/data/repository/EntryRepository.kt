package com.jh.daily_journal.data.repository

import com.jh.daily_journal.data.EntryDao
import com.jh.daily_journal.data.model.Entry
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class EntryRepository @Inject constructor(private val dao: EntryDao) {
    fun getAllEntries() = dao.getAllEntriesFlow()

    suspend fun addEntry(entry: Entry) = dao.insert(entry)

    suspend fun deleteEntry(entry: Entry) = dao.delete(entry)

    suspend fun getAllEntriesActivate() = dao.getAllEntriesActivate()

    suspend fun toggleStatus(entryId: Int, currentStatus: Boolean) = dao.updateStatus(entryId, !currentStatus)
}