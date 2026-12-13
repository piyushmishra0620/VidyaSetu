package com.example.vidyasetu.core.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object (DAO) for [MaterialEntity] database operations in VidyaSetu.
 *
 * Provides reactive [Flow] queries and asynchronous suspend methods for managing learning materials,
 * local file downloads, subject/course filtering, searches, and pagination.
 */
@Dao
interface MaterialDao {

    // ==========================================
    // Insert & Update Operations
    // ==========================================

    /**
     * Inserts a single study [MaterialEntity] into the database.
     * Replaces existing record on primary key conflict.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMaterial(material: MaterialEntity)

    /**
     * Inserts multiple [MaterialEntity] items into the database.
     * Replaces existing records on primary key conflict.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMaterials(materials: List<MaterialEntity>)

    /**
     * Updates an existing [MaterialEntity] record.
     */
    @Update
    suspend fun updateMaterial(material: MaterialEntity)

    /**
     * Updates download status, local storage file path, and offline availability flag for a material.
     */
    @Query("UPDATE materials SET download_status = :status, local_file_path = :localFilePath, is_downloaded = :isDownloaded WHERE id = :id")
    suspend fun updateDownloadStatus(
        id: String,
        status: String,
        localFilePath: String?,
        isDownloaded: Boolean,
    )

    // ==========================================
    // Delete Operations
    // ==========================================

    /**
     * Deletes a single [MaterialEntity] record.
     */
    @Delete
    suspend fun deleteMaterial(material: MaterialEntity)

    /**
     * Deletes a material by its ID.
     */
    @Query("DELETE FROM materials WHERE id = :id")
    suspend fun deleteMaterialById(id: String)

    /**
     * Deletes all cached materials.
     */
    @Query("DELETE FROM materials")
    suspend fun deleteAllMaterials()

    // ==========================================
    // Query & Retrieval Operations (Reactive Flow)
    // ==========================================

    /**
     * Retrieves all study materials ordered alphabetically by title.
     */
    @Query("SELECT * FROM materials ORDER BY title ASC")
    fun getAllMaterials(): Flow<List<MaterialEntity>>

    /**
     * Retrieves a single study material by its unique ID.
     * Emits null if no matching record exists.
     */
    @Query("SELECT * FROM materials WHERE id = :id")
    fun getMaterialById(id: String): Flow<MaterialEntity?>

    /**
     * Searches materials matching query string against title or description.
     */
    @Query("SELECT * FROM materials WHERE title LIKE '%' || :query || '%' OR description LIKE '%' || :query || '%' ORDER BY title ASC")
    fun searchMaterials(query: String): Flow<List<MaterialEntity>>

    /**
     * Retrieves study materials filtered by subject.
     */
    @Query("SELECT * FROM materials WHERE subject = :subject ORDER BY title ASC")
    fun getMaterialsBySubject(subject: String): Flow<List<MaterialEntity>>

    /**
     * Retrieves study materials associated with a specific course.
     */
    @Query("SELECT * FROM materials WHERE course_id = :courseId ORDER BY title ASC")
    fun getMaterialsByCourse(courseId: String): Flow<List<MaterialEntity>>

    /**
     * Filters study materials by resource type (e.g. PDF, VIDEO, NOTES, DOCUMENT).
     */
    @Query("SELECT * FROM materials WHERE type = :type ORDER BY title ASC")
    fun getMaterialsByType(type: String): Flow<List<MaterialEntity>>

    /**
     * Retrieves all materials that are downloaded and available for offline viewing.
     */
    @Query("SELECT * FROM materials WHERE is_downloaded = 1 ORDER BY title ASC")
    fun getDownloadedMaterials(): Flow<List<MaterialEntity>>

    /**
     * Retrieves a paginated subset of study materials.
     */
    @Query("SELECT * FROM materials ORDER BY title ASC LIMIT :limit OFFSET :offset")
    fun getMaterialsPaged(limit: Int, offset: Int): Flow<List<MaterialEntity>>
}
