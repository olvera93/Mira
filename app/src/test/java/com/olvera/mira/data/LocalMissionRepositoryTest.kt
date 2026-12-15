package com.olvera.mira.data

import com.olvera.mira.data.mission.LocalMissionRepository
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class LocalMissionRepositoryTest {

    private val repository = LocalMissionRepository()

    @Test
    fun `has one mission for each of the seven days`() = runBlocking {
        val days = repository.getAllMissions().map { it.dayNumber }
        assertEquals((1..7).toList(), days)
    }

    @Test
    fun `every mission has teaching content and a self check`() = runBlocking {
        repository.getAllMissions().forEach { mission ->
            assertTrue(mission.id, mission.lesson.keyPoints.isNotEmpty())
            assertTrue(mission.id, mission.selfCheck.isNotEmpty())
            assertTrue(mission.id, mission.badgeName.isNotBlank())
            assertTrue(mission.id, mission.practiceSteps.isNotEmpty())
            assertTrue(mission.id, mission.photoObjective.isNotBlank())
            assertTrue(mission.id, mission.techniqueExplanation.isNotBlank())
        }
    }

    @Test
    fun `mission ids are unique`() = runBlocking {
        val ids = repository.getAllMissions().map { it.id }
        assertEquals(ids.size, ids.toSet().size)
    }

    @Test
    fun `unknown day returns null`() = runBlocking {
        assertNull(repository.getDailyMission(99))
    }
}
