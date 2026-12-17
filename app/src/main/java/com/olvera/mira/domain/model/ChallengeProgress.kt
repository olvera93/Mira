package com.olvera.mira.domain.model

const val CHALLENGE_TOTAL_DAYS = 7

data class ChallengeProgress(
    val completedDays: Set<Int> = emptySet(),
    val photoUris: Map<Int, String> = emptyMap()
) {

    val completedCount: Int
        get() = completedDays.count { it in 1..CHALLENGE_TOTAL_DAYS }

    // The first day that isn't done yet, or the last day once all 7 are done.
    val currentDay: Int
        get() = (1..CHALLENGE_TOTAL_DAYS).firstOrNull { it !in completedDays }
            ?: CHALLENGE_TOTAL_DAYS

    val isChallengeCompleted: Boolean
        get() = completedCount == CHALLENGE_TOTAL_DAYS

    fun isDayCompleted(day: Int): Boolean = day in completedDays
}
