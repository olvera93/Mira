package com.olvera.mira.di

import android.content.Context
import androidx.datastore.preferences.preferencesDataStore
import com.olvera.mira.data.mission.LocalMissionRepository
import com.olvera.mira.data.preferences.DataStoreUserRepository
import com.olvera.mira.domain.repository.MissionRepository
import com.olvera.mira.domain.repository.UserRepository

private val Context.userDataStore by preferencesDataStore(name = "mira_user")

/** Manual dependency container; swap for Hilt once the graph grows. */
class AppContainer(context: Context) {

    val missionRepository: MissionRepository = LocalMissionRepository()

    val userRepository: UserRepository =
        DataStoreUserRepository(context.applicationContext.userDataStore)
}
