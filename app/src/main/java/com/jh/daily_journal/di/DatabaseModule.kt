package com.jh.daily_journal.di

import android.content.Context
import androidx.room.Room
import com.jh.daily_journal.data.EntryDao
import com.jh.daily_journal.data.local.EntryDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {


    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): EntryDatabase {
        return Room.databaseBuilder(context, EntryDatabase::class.java, "entry_db")
            .fallbackToDestructiveMigration()
            .build()
    }


    @Provides
    fun provideEntryDao(db: EntryDatabase): EntryDao = db.entryDao()
}