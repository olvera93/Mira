package com.olvera.mira.domain.repository

import com.olvera.mira.domain.model.ChallengeProgress
import com.olvera.mira.domain.model.UserProfile
import kotlinx.coroutines.flow.Flow

interface UserRepository {

    val profile: Flow<UserProfile>

    val progress: Flow<ChallengeProgress>

    suspend fun saveProfile(profile: UserProfile)

    suspend fun completeDay(dayNumber: Int, photoUri: String?)
}
