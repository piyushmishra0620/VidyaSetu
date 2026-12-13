package com.example.vidyasetu.core.datastore

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey

/**
 * Defines Jetpack DataStore preference keys and constants used by VidyaSetu.
 *
 * This object holds non-sensitive user preference keys utilized in Preferences DataStore
 * for managing UI state, onboarding status, theme/language preferences, and notification settings.
 *
 * IMPORTANT SECURITY NOTE:
 * Do not store sensitive authentication credentials (such as access tokens, refresh tokens,
 * passwords, or API keys) in ordinary Preferences DataStore. Secure storage mechanisms (such as
 * EncryptedSharedPreferences or Android Keystore) must be used for sensitive data.
 */
object UserPreference {

    /**
     * Key representing whether the user has completed the onboarding flow.
     * Type: [Boolean] (Default: `false`)
     */
    val IS_ONBOARDED = booleanPreferencesKey("is_onboarded")

    /**
     * Key representing the user's preferred application theme (e.g., "SYSTEM", "LIGHT", "DARK").
     * Type: [String] (Default: `"SYSTEM"`)
     */
    val SELECTED_THEME = stringPreferencesKey("selected_theme")

    /**
     * Key representing the user's selected application language locale code (e.g., "en", "hi").
     * Type: [String] (Default: `"en"`)
     */
    val SELECTED_LANGUAGE = stringPreferencesKey("selected_language")

    /**
     * Key representing whether push/local notifications are enabled by the user.
     * Type: [Boolean] (Default: `true`)
     */
    val NOTIFICATIONS_ENABLED = booleanPreferencesKey("notifications_enabled")

    /**
     * Key representing the cached unique identifier of the currently logged-in user.
     * Type: [String] (Nullable / Default: `""`)
     */
    val USER_ID = stringPreferencesKey("user_id")
}
