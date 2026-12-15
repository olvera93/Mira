package com.olvera.mira.domain

import com.olvera.mira.domain.model.ChallengeProgress
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ChallengeProgressTest {

    @Test
    fun `only day one is unlocked at the start`() {
        val progress = ChallengeProgress()
        assertTrue(progress.isUnlocked(1))
        assertFalse(progress.isUnlocked(2))
        assertEquals(1, progress.currentDay)
    }

    @Test
    fun `completing a day unlocks the next one`() {
        val progress = ChallengeProgress(completedDays = setOf(1, 2))
        assertTrue(progress.isUnlocked(3))
        assertFalse(progress.isUnlocked(4))
        assertEquals(3, progress.currentDay)
        assertEquals(200, progress.points())
    }

    @Test
    fun `days outside the challenge are never unlocked`() {
        val progress = ChallengeProgress(completedDays = (1..7).toSet())
        assertFalse(progress.isUnlocked(0))
        assertFalse(progress.isUnlocked(8))
    }

    @Test
    fun `challenge completes after all seven days`() {
        val progress = ChallengeProgress(completedDays = (1..7).toSet())
        assertTrue(progress.isChallengeComplete)
        assertNull(progress.currentDay)
        assertEquals(7, progress.completedCount)
    }
}
