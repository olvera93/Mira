package com.olvera.mira.domain.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ChallengeProgressTest {

    @Test
    fun `a new challenge starts on day 1`() {
        val progress = ChallengeProgress()

        assertEquals(0, progress.completedCount)
        assertEquals(1, progress.currentDay)
        assertFalse(progress.isChallengeCompleted)
    }

    @Test
    fun `after day 1 the current day is day 2`() {
        val progress = ChallengeProgress(completedDays = setOf(1))

        assertEquals(1, progress.completedCount)
        assertEquals(2, progress.currentDay)
        assertTrue(progress.isDayCompleted(1))
        assertFalse(progress.isDayCompleted(2))
    }

    @Test
    fun `a skipped day comes back as the current day`() {
        val progress = ChallengeProgress(completedDays = setOf(1, 3))

        assertEquals(2, progress.currentDay)
    }

    @Test
    fun `all 7 days completes the challenge and stays on day 7`() {
        val progress = ChallengeProgress(completedDays = (1..7).toSet())

        assertEquals(7, progress.completedCount)
        assertEquals(7, progress.currentDay)
        assertTrue(progress.isChallengeCompleted)
    }

    @Test
    fun `days outside 1 to 7 are not counted`() {
        val progress = ChallengeProgress(completedDays = setOf(0, 1, 8))

        assertEquals(1, progress.completedCount)
    }
}
