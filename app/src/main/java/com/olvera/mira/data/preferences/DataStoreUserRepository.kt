package com.olvera.mira.data.preferences

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import com.olvera.mira.domain.model.ChallengeProgress
import com.olvera.mira.domain.model.PhotographyInterest
import com.olvera.mira.domain.model.PhotographyLevel
import com.olvera.mira.domain.model.UserProfile
import com.olvera.mira.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class DataStoreUserRepository(
    private val dataStore: DataStore<Preferences>
) : UserRepository {

    override val profile: Flow<UserProfile> = dataStore.data.map { prefs ->
        UserProfile(
            interests = prefs[Keys.INTERESTS].orEmpty()
                .mapNotNull { name -> PhotographyInterest.entries.firstOrNull { it.name == name } }
                .toSet(),
            level = prefs[Keys.LEVEL]
                ?.let { name -> PhotographyLevel.entries.firstOrNull { it.name == name } }
                ?: PhotographyLevel.BEGINNER,
            dailyMinutes = prefs[Keys.DAILY_MINUTES] ?: 10,
            onboardingCompleted = prefs[Keys.ONBOARDING_COMPLETED] ?: false
        )
    }

    override val progress: Flow<ChallengeProgress> = dataStore.data.map { prefs ->
        val completed = prefs[Keys.COMPLETED_DAYS].orEmpty()
            .mapNotNull { it.toIntOrNull() }
            .toSet()
        val photos = completed.mapNotNull { day ->
            prefs[photoKey(day)]?.let { day to it }
        }.toMap()
        ChallengeProgress(completedDays = completed, photoUris = photos)
    }

    override suspend fun saveProfile(profile: UserProfile) {
        dataStore.edit { prefs ->
            prefs[Keys.INTERESTS] = profile.interests.map { it.name }.toSet()
            prefs[Keys.LEVEL] = profile.level.name
            prefs[Keys.DAILY_MINUTES] = profile.dailyMinutes
            prefs[Keys.ONBOARDING_COMPLETED] = profile.onboardingCompleted
        }
    }

    override suspend fun completeDay(dayNumber: Int, photoUri: String?) {
        dataStore.edit { prefs ->
            prefs[Keys.COMPLETED_DAYS] =
                prefs[Keys.COMPLETED_DAYS].orEmpty() + dayNumber.toString()
            if (photoUri != null) prefs[photoKey(dayNumber)] = photoUri
        }
    }

    private fun photoKey(day: Int) = stringPreferencesKey("photo_day_$day")

    private object Keys {
        val INTERESTS = stringSetPreferencesKey("interests")
        val LEVEL = stringPreferencesKey("level")
        val DAILY_MINUTES = intPreferencesKey("daily_minutes")
        val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
        val COMPLETED_DAYS = stringSetPreferencesKey("completed_days")
    }
}
