package com.olvera.mira.domain.repository

import com.olvera.mira.domain.model.ChallengeProgress
import kotlinx.coroutines.flow.Flow

interface ProgressRepository {

    val progress: Flow<ChallengeProgress>

    suspend fun completeDay(day: Int, photoUri: String)
}
