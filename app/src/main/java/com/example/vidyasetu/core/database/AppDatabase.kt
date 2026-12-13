package com.example.vidyasetu.core.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * The main Room database for VidyaSetu.
 *
 * Exposes DAOs for interacting with local SQLite tables:
 * - [InstitudeDao] for institute caching and search.
 * - [MaterialDao] for learning material management and offline downloads.
 *
 * Registers entities:
 * - [InstituteEntity]
 * - [MaterialEntity]
 * - [ProgressEntity]
 */
@Database(
    entities = [
        InstituteEntity::class,
        MaterialEntity::class,
        ProgressEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun instituteDao(): InstitudeDao
    abstract fun materialDao(): MaterialDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        private const val DATABASE_NAME = "vidyasetu.db"

        /**
         * Returns the singleton instance of [AppDatabase].
         *
        * @param context Application context.
        * @return The singleton [AppDatabase] instance.
         */
        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: buildDatabase(context).also { INSTANCE = it }
            }
        }

        private fun buildDatabase(context: Context): AppDatabase {
            return Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                DATABASE_NAME
            )
                // Avoid destructive database migrations in production.
                // Follow Room's recommended migration approach by defining explicit
                // Migration objects (e.g., .addMigrations(MIGRATION_1_2)) when updating schema versions.
                .build()
        }
    }
}
