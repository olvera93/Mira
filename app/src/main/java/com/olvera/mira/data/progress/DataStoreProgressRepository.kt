package com.olvera.mira.data.progress

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.olvera.mira.domain.model.CHALLENGE_TOTAL_DAYS
import com.olvera.mira.domain.model.ChallengeProgress
import com.olvera.mira.domain.repository.ProgressRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import okio.IOException

private val Context.progressStore by
preferencesDataStore(name = "mira_challenge_progress")

private object ProgressKeys {

    val COMPLETED_DAYS =
        stringSetPreferencesKey("completed_days")

    fun photoForDay(day: Int) =
        stringPreferencesKey("photo_day_$day")
}

class DataStoreProgressRepository(
    context: Context
) : ProgressRepository {

    private val dataStore = context.progressStore

    override val progress: Flow<ChallengeProgress> =
        dataStore.data
            .catch { exception ->
                if (exception is IOException) {
                    emit(emptyPreferences())
                } else {
                    throw exception
                }
            }
            .map { preferences ->
                val completedDays =
                    preferences[ProgressKeys.COMPLETED_DAYS]
                        .orEmpty()
                        .mapNotNull { it.toIntOrNull() }
                        .toSet()

                val photoUris =
                    (1..CHALLENGE_TOTAL_DAYS)
                        .mapNotNull { day ->
                            preferences[ProgressKeys.photoForDay(day)]
                                ?.let { uri -> day to uri }
                        }
                        .toMap()

                ChallengeProgress(
                    completedDays = completedDays,
                    photoUris = photoUris
                )
            }

    override suspend fun completeDay(day: Int, photoUri: String) {
        dataStore.edit { storedPreferences ->
            val completedDays =
                storedPreferences[ProgressKeys.COMPLETED_DAYS].orEmpty()

            storedPreferences[ProgressKeys.COMPLETED_DAYS] =
                completedDays + day.toString()

            storedPreferences[ProgressKeys.photoForDay(day)] = photoUri
        }
    }
}
