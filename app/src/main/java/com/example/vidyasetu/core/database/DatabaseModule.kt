package com.example.vidyasetu.core.database

import android.content.Context
import androidx.room.Room
import com.example.vidyasetu.core.common.AppConstants
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module that provides singleton instances of [AppDatabase] and its associated DAOs
 * ([InstitudeDao] and [MaterialDao]) across the application.
 */
@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    /**
     * Provides a singleton instance of [AppDatabase] built using application context
     * and [AppConstants.Storage.DATABASE_NAME].
     */
    @Provides
    @Singleton
    fun provideAppDatabase(
        @ApplicationContext context: Context
    ): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            AppConstants.Storage.DATABASE_NAME
        ).build()
    }

    /**
     * Provides an instance of [InstitudeDao] from the [AppDatabase].
     */
    @Provides
    @Singleton
    fun provideInstituteDao(
        database: AppDatabase
    ): InstitudeDao {
        return database.instituteDao()
    }

    /**
     * Provides an instance of [MaterialDao] from the [AppDatabase].
     */
    @Provides
    @Singleton
    fun provideMaterialDao(
        database: AppDatabase
    ): MaterialDao {
        return database.materialDao()
    }
}
