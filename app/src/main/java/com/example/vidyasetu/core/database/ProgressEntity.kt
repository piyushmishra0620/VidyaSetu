package com.example.vidyasetu.core.database

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Room database entity representing a student's learning progress in VidyaSetu.
 *
 * Tracks lesson completion, overall course/subject progress, last activity timestamps,
 * and sync flags for offline progress tracking and WorkManager synchronization with the backend.
 */
@Entity(
    tableName = "learning_progress",
    indices = [
        Index(value = ["user_id"]),
        Index(value = ["course_id"]),
        Index(value = ["status"]),
        Index(value = ["is_synced"]),
    ],
)
data class ProgressEntity(
    @PrimaryKey
    @ColumnInfo(name = "id")
    val id: String,

    @ColumnInfo(name = "user_id")
    val userId: String,

    @ColumnInfo(name = "course_id")
    val courseId: String? = null,

    @ColumnInfo(name = "course_title")
    val courseTitle: String? = null,

    @ColumnInfo(name = "subject")
    val subject: String? = null,

    @ColumnInfo(name = "topic_id")
    val topicId: String? = null,

    @ColumnInfo(name = "completed_lessons")
    val completedLessons: Int = 0,

    @ColumnInfo(name = "total_lessons")
    val totalLessons: Int = 0,

    @ColumnInfo(name = "completion_percentage")
    val completionPercentage: Float = 0f,

    @ColumnInfo(name = "status")
    val status: String = "NOT_STARTED",

    @ColumnInfo(name = "last_accessed_at")
    val lastAccessedAt: Long? = null,

    @ColumnInfo(name = "is_synced")
    val isSynced: Boolean = false,

    @ColumnInfo(name = "last_synced_at")
    val lastSyncedAt: Long? = null,

    @ColumnInfo(name = "updated_at")
    val updatedAt: Long = System.currentTimeMillis(),
) {

    /**
     * Safely derives the completion percentage based on [completedLessons] and [totalLessons].
     */
    val calculatedPercentage: Float
        get() = if (totalLessons > 0) {
            ((completedLessons.toFloat() / totalLessons.toFloat()) * 100f).coerceIn(0f, 100f)
        } else {
            0f
        }
}
