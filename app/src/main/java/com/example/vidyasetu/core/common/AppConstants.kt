package com.example.vidyasetu.core.common

/**
 * Global application-wide constants for VidyaSetu.
 *
 * Contains non-sensitive configuration values, pagination limits, validation rules,
 * date/time formatting patterns, and database/datastore identifiers shared across modules.
 */
object AppConstants {

    // Application Info
    const val APP_NAME = "VidyaSetu"

    // Pagination Settings
    object Pagination {
        const val DEFAULT_PAGE_SIZE = 20
        const val INITIAL_PAGE_INDEX = 1
        const val PREFETCH_DISTANCE = 5
    }

    // Input Validation Limits
    object Validation {
        const val MIN_PASSWORD_LENGTH = 8
        const val MAX_PASSWORD_LENGTH = 32
        const val MIN_NAME_LENGTH = 2
        const val MAX_NAME_LENGTH = 50
        const val PHONE_NUMBER_LENGTH = 10
        const val OTP_LENGTH = 6
        const val MAX_FILE_SIZE_BYTES = 10 * 1024 * 1024L // 10 MB limit for file uploads
    }

    // Shared Date & Time Formats
    object DateFormats {
        const val DISPLAY_DATE = "dd MMM yyyy"
        const val DISPLAY_DATE_TIME = "dd MMM yyyy, hh:mm a"
        const val DISPLAY_TIME = "hh:mm a"
        const val API_DATE = "yyyy-MM-dd"
        const val API_DATE_TIME = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'"
    }

    // Timeouts and Delays (in milliseconds / seconds)
    object Timeouts {
        const val NETWORK_TIMEOUT_SECONDS = 30L
        const val SEARCH_DEBOUNCE_MS = 300L
        const val SPLASH_DELAY_MS = 2000L
    }

    // Local Storage & Database Identifiers
    object Storage {
        const val DATABASE_NAME = "vidyasetu_db"
        const val USER_PREFERENCES_NAME = "vidyasetu_user_preferences"
    }

    // Notification Channel Identifiers
    object Notifications {
        const val CHANNEL_ID_GENERAL = "vidyasetu_general_notifications"
        const val CHANNEL_NAME_GENERAL = "General Notifications"
        const val CHANNEL_ID_DEADLINES = "vidyasetu_deadline_reminders"
        const val CHANNEL_NAME_DEADLINES = "Admission & Scholarship Deadlines"
    }
}
