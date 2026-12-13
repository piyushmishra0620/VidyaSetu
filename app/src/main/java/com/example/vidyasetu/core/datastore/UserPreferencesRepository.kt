package com.example.vidyasetu.core.datastore

import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for accessing and modifying VidyaSetu's application preferences
 * stored via Jetpack Preferences DataStore.
 *
 * Exposes reactive [Flow] streams for observing non-sensitive user preferences and
 * suspend functions for performing updates asynchronously.
 */
interface UserPreferencesRepository {

    /**
     * Observable stream emitting whether the user has completed onboarding.
     */
    val isOnboarded: Flow<Boolean>

    /**
     * Updates the onboarding completion status.
     *
     * @param completed True if onboarding is completed, false otherwise.
     */
    suspend fun updateOnboardingStatus(completed: Boolean)

    /**
     * Observable stream emitting the user's preferred application theme (e.g., "SYSTEM", "LIGHT", "DARK").
     */
    val selectedTheme: Flow<String>

    /**
     * Updates the preferred application theme.
     *
     * @param theme Theme identifier string.
     */
    suspend fun updateTheme(theme: String)

    /**
     * Observable stream emitting the user's selected application language code (e.g., "en", "hi").
     */
    val selectedLanguage: Flow<String>

    /**
     * Updates the selected application language code.
     *
     * @param languageCode Language locale code string.
     */
    suspend fun updateLanguage(languageCode: String)

    /**
     * Observable stream emitting whether push/local notifications are enabled.
     */
    val notificationsEnabled: Flow<Boolean>

    /**
     * Updates the notification preference.
     *
     * @param enabled True to enable notifications, false to disable.
     */
    suspend fun updateNotificationsEnabled(enabled: Boolean)

    /**
     * Observable stream emitting the cached unique user ID (or null/empty if unauthenticated).
     */
    val userId: Flow<String?>

    /**
     * Updates or clears the cached user ID.
     *
     * @param userId Unique user ID string or null/empty.
     */
    suspend fun updateUserId(userId: String?)

    /**
     * Clears all non-sensitive user preferences stored in DataStore (e.g., on sign out or reset).
     */
    suspend fun clearPreferences()
}
