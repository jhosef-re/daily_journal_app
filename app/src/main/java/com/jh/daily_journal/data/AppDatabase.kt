package com.jh.daily_journal.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.jh.daily_journal.data.EntryDao
import com.jh.daily_journal.data.model.Entry

@Database(entities = [Entry::class], version = 2)
abstract class AppDatabase : RoomDatabase() {
    abstract fun entryDao(): EntryDao
}
