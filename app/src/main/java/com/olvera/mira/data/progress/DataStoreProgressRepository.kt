package com.olvera.mira.data.progress

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.olvera.mira.domain.model.ChallengeProgress
import com.olvera.mira.domain.repository.ProgressRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import okio.IOException

private val Context.challengeProgressStore by
preferencesDataStore(name = "mira_challenge_progress")

class DataStoreProgressRepository(
    context: Context
) : ProgressRepository {

    private val dataStore = context.challengeProgressStore

    override val progress: Flow<ChallengeProgress> = dataStore.data
        .catch { exception ->
            if (exception is IOException) emit(emptyPreferences()) else throw exception
        }
        .map { prefs ->
            val completed = prefs[COMPLETED_DAYS].orEmpty()
                .mapNotNull { it.toIntOrNull() }
                .toSet()
            val photos = completed.mapNotNull { day ->
                prefs[photoKey(day)]?.let { day to it }
            }.toMap()
            ChallengeProgress(completedDays = completed, photoUris = photos)
        }

    override suspend fun completeDay(dayNumber: Int, photoUri: String?) {
        dataStore.edit { prefs ->
            prefs[COMPLETED_DAYS] = prefs[COMPLETED_DAYS].orEmpty() + dayNumber.toString()
            if (photoUri != null) prefs[photoKey(dayNumber)] = photoUri
        }
    }

    private fun photoKey(day: Int) = stringPreferencesKey("photo_day_$day")

    private companion object {
        val COMPLETED_DAYS = stringSetPreferencesKey("completed_days")
    }
}
