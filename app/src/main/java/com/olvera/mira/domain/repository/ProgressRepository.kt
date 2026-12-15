package com.olvera.mira.domain.repository

import com.olvera.mira.domain.model.ChallengeProgress
import kotlinx.coroutines.flow.Flow

/** Stores which challenge days are done and the photo taken for each. */
interface ProgressRepository {

    val progress: Flow<ChallengeProgress>

    suspend fun completeDay(dayNumber: Int, photoUri: String?)
}
