package com.example.vidyasetu.core.database

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Room database entity representing educational learning material in VidyaSetu.
 *
 * Stores metadata and file path references for study resources (PDFs, notes, documents, videos).
 * Enables offline access, download management, subject/course filtering, and local caching.
 *
 * Binary file contents are saved directly in local storage, while this entity retains the [localFilePath].
 */
@Entity(
    tableName = "materials",
    indices = [
        Index(value = ["title"]),
        Index(value = ["type"]),
        Index(value = ["subject"]),
        Index(value = ["course_id"]),
        Index(value = ["is_downloaded"]),
    ],
)
data class MaterialEntity(
    @PrimaryKey
    @ColumnInfo(name = "id")
    val id: String,

    @ColumnInfo(name = "title")
    val title: String,

    @ColumnInfo(name = "description")
    val description: String? = null,

    @ColumnInfo(name = "type")
    val type: String,

    @ColumnInfo(name = "subject")
    val subject: String? = null,

    @ColumnInfo(name = "course_id")
    val courseId: String? = null,

    @ColumnInfo(name = "course_name")
    val courseName: String? = null,

    @ColumnInfo(name = "file_url")
    val fileUrl: String? = null,

    @ColumnInfo(name = "local_file_path")
    val localFilePath: String? = null,

    @ColumnInfo(name = "file_size_bytes")
    val fileSizeBytes: Long? = null,

    @ColumnInfo(name = "download_status")
    val downloadStatus: String = "NOT_DOWNLOADED",

    @ColumnInfo(name = "is_downloaded")
    val isDownloaded: Boolean = false,

    @ColumnInfo(name = "created_at")
    val createdAt: Long? = null,

    @ColumnInfo(name = "updated_at")
    val updatedAt: Long = System.currentTimeMillis(),
)
