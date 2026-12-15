package com.olvera.mira.domain.model

/**
 * Progress through a multi-day challenge.
 *
 * Days unlock in order: day 1 is always open and each later day opens once
 * the previous one is completed.
 */
data class ChallengeProgress(
    val totalDays: Int = 7,
    val completedDays: Set<Int> = emptySet(),
    /** Content URI (as string) of the photo taken for each completed day. */
    val photoUris: Map<Int, String> = emptyMap()
) {
    val completedCount: Int get() = completedDays.count { it in 1..totalDays }

    /** Points earned so far; every completed mission is worth [pointsPerDay]. */
    fun points(pointsPerDay: Int = 100): Int = completedCount * pointsPerDay

    val isChallengeComplete: Boolean get() = completedCount >= totalDays

    /** The first day that is not completed yet, or null when all are done. */
    val currentDay: Int?
        get() = (1..totalDays).firstOrNull { it !in completedDays }

    fun isUnlocked(day: Int): Boolean =
        day in 1..totalDays && (day == 1 || (day - 1) in completedDays)

    fun isCompleted(day: Int): Boolean = day in completedDays
}
