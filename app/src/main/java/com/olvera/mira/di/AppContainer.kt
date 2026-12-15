package com.olvera.mira.di

import android.content.Context
import com.olvera.mira.data.mission.LocalMissionRepository
import com.olvera.mira.data.preferences.DataStoreUserPreferencesRepository
import com.olvera.mira.data.progress.DataStoreProgressRepository
import com.olvera.mira.domain.repository.MissionRepository
import com.olvera.mira.domain.repository.ProgressRepository
import com.olvera.mira.domain.repository.UserPreferencesRepository

/** Manual dependency container; swap for Hilt once the graph grows. */
class AppContainer(context: Context) {

    private val appContext = context.applicationContext

    val missionRepository: MissionRepository = LocalMissionRepository()

    val preferencesRepository: UserPreferencesRepository =
        DataStoreUserPreferencesRepository(appContext)

    val progressRepository: ProgressRepository = DataStoreProgressRepository(appContext)
}
