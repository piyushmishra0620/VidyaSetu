package com.example.vidyasetu.core.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject

/**
 * Implementation of [UserPreferencesRepository] using Jetpack Preferences DataStore.
 *
 * Provides reactive data streams and asynchronous mutation methods for non-sensitive user preferences.
 */
class UserPreferencesRepositoryImp @Inject constructor(
    private val dataStore: DataStore<Preferences>
) : UserPreferencesRepository {

    override val isOnboarded: Flow<Boolean> = dataStore.data
        .catch { exception ->
            if (exception is IOException) emit(emptyPreferences()) else throw exception
        }
        .map { preferences ->
            preferences[UserPreference.IS_ONBOARDED] ?: false
        }

    override suspend fun updateOnboardingStatus(completed: Boolean) {
        dataStore.edit { preferences ->
            preferences[UserPreference.IS_ONBOARDED] = completed
        }
    }

    override val selectedTheme: Flow<String> = dataStore.data
        .catch { exception ->
            if (exception is IOException) emit(emptyPreferences()) else throw exception
        }
        .map { preferences ->
            preferences[UserPreference.SELECTED_THEME] ?: "SYSTEM"
        }

    override suspend fun updateTheme(theme: String) {
        dataStore.edit { preferences ->
            preferences[UserPreference.SELECTED_THEME] = theme
        }
    }

    override val selectedLanguage: Flow<String> = dataStore.data
        .catch { exception ->
            if (exception is IOException) emit(emptyPreferences()) else throw exception
        }
        .map { preferences ->
            preferences[UserPreference.SELECTED_LANGUAGE] ?: "en"
        }

    override suspend fun updateLanguage(languageCode: String) {
        dataStore.edit { preferences ->
            preferences[UserPreference.SELECTED_LANGUAGE] = languageCode
        }
    }

    override val notificationsEnabled: Flow<Boolean> = dataStore.data
        .catch { exception ->
            if (exception is IOException) emit(emptyPreferences()) else throw exception
        }
        .map { preferences ->
            preferences[UserPreference.NOTIFICATIONS_ENABLED] ?: true
        }

    override suspend fun updateNotificationsEnabled(enabled: Boolean) {
        dataStore.edit { preferences ->
            preferences[UserPreference.NOTIFICATIONS_ENABLED] = enabled
        }
    }

    override val userId: Flow<String?> = dataStore.data
        .catch { exception ->
            if (exception is IOException) emit(emptyPreferences()) else throw exception
        }
        .map { preferences ->
            preferences[UserPreference.USER_ID]
        }

    override suspend fun updateUserId(userId: String?) {
        dataStore.edit { preferences ->
            if (userId.isNullOrBlank()) {
                preferences.remove(UserPreference.USER_ID)
            } else {
                preferences[UserPreference.USER_ID] = userId
            }
        }
    }

    override suspend fun clearPreferences() {
        dataStore.edit { preferences ->
            preferences.clear()
        }
    }
}
