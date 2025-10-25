package com.jh.daily_journal.di

import com.jh.daily_journal.data.EntryDao
import com.jh.daily_journal.data.repository.EntryRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    @Provides
    @Singleton
    fun provideEntryRepository(dao: EntryDao) = EntryRepository(dao)
}