package com.example.vidyasetu.core.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object (DAO) for [InstituteEntity] database operations in VidyaSetu.
 *
 * Provides reactive [Flow] queries and asynchronous suspend methods for caching,
 * searching, filtering, and managing institute data locally.
 */
@Dao
interface InstitudeDao {

    // ==========================================
    // Insert & Update Operations
    // ==========================================

    /**
     * Inserts a single [InstituteEntity] into the database.
     * Replaces existing record on primary key conflict.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertInstitute(institute: InstituteEntity)

    /**
     * Inserts a list of [InstituteEntity] items into the database.
     * Replaces existing records on primary key conflict.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertInstitutes(institutes: List<InstituteEntity>)

    /**
     * Updates an existing [InstituteEntity] record.
     */
    @Update
    suspend fun updateInstitute(institute: InstituteEntity)

    /**
     * Updates the saved/bookmarked status of an institute by its ID.
     */
    @Query("UPDATE institutes SET is_saved = :isSaved WHERE id = :id")
    suspend fun updateSavedStatus(id: String, isSaved: Boolean)

    // ==========================================
    // Delete Operations
    // ==========================================

    /**
     * Deletes a single [InstituteEntity] from the database.
     */
    @Delete
    suspend fun deleteInstitute(institute: InstituteEntity)

    /**
     * Deletes an institute by its ID.
     */
    @Query("DELETE FROM institutes WHERE id = :id")
    suspend fun deleteInstituteById(id: String)

    /**
     * Deletes all cached institutes from the database table.
     */
    @Query("DELETE FROM institutes")
    suspend fun deleteAllInstitutes()

    // ==========================================
    // Query & Retrieval Operations (Reactive Flow)
    // ==========================================

    /**
     * Retrieves all institutes ordered alphabetically by name.
     */
    @Query("SELECT * FROM institutes ORDER BY name ASC")
    fun getAllInstitutes(): Flow<List<InstituteEntity>>

    /**
     * Retrieves a single institute by its unique ID.
     * Emits null if no matching record exists.
     */
    @Query("SELECT * FROM institutes WHERE id = :id")
    fun getInstituteById(id: String): Flow<InstituteEntity?>

    /**
     * Searches institutes by matching query against name or code.
     */
    @Query("SELECT * FROM institutes WHERE name LIKE '%' || :query || '%' OR code LIKE '%' || :query || '%' ORDER BY name ASC")
    fun searchInstitutes(query: String): Flow<List<InstituteEntity>>

    /**
     * Filters institutes by institution type (e.g. University, College, School).
     */
    @Query("SELECT * FROM institutes WHERE type = :type ORDER BY name ASC")
    fun getInstitutesByType(type: String): Flow<List<InstituteEntity>>

    /**
     * Filters institutes by location (city, state, or location text).
     */
    @Query("SELECT * FROM institutes WHERE city LIKE '%' || :location || '%' OR state LIKE '%' || :location || '%' OR location LIKE '%' || :location || '%' ORDER BY name ASC")
    fun getInstitutesByLocation(location: String): Flow<List<InstituteEntity>>

    /**
     * Retrieves all user-saved/bookmarked institutes.
     */
    @Query("SELECT * FROM institutes WHERE is_saved = 1 ORDER BY name ASC")
    fun getSavedInstitutes(): Flow<List<InstituteEntity>>
}
