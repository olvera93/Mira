package com.olvera.mira.ui

import com.olvera.mira.domain.model.ChallengeProgress
import com.olvera.mira.domain.model.PhotographyInterest
import com.olvera.mira.domain.model.UserProfile
import com.olvera.mira.domain.repository.UserRepository
import com.olvera.mira.ui.onboarding.OnboardingViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class OnboardingViewModelTest {

    private val fakeRepository = object : UserRepository {
        override val profile: Flow<UserProfile> = flowOf(UserProfile())
        override val progress: Flow<ChallengeProgress> = flowOf(ChallengeProgress())
        override suspend fun saveProfile(profile: UserProfile) = Unit
        override suspend fun completeDay(dayNumber: Int, photoUri: String?) = Unit
    }

    @Test
    fun `cannot leave interests step without choosing one`() {
        val viewModel = OnboardingViewModel(fakeRepository)
        viewModel.nextStep()
        viewModel.nextStep()
        assertEquals(1, viewModel.uiState.value.currentStep)

        viewModel.toggleInterest(PhotographyInterest.COMPOSITION)
        viewModel.nextStep()
        assertEquals(2, viewModel.uiState.value.currentStep)
    }

    @Test
    fun `toggling an interest twice removes it`() {
        val viewModel = OnboardingViewModel(fakeRepository)
        viewModel.toggleInterest(PhotographyInterest.COLORS)
        viewModel.toggleInterest(PhotographyInterest.COLORS)
        assertTrue(viewModel.uiState.value.selectedInterests.isEmpty())
    }

    @Test
    fun `daily minutes are clamped`() {
        val viewModel = OnboardingViewModel(fakeRepository)
        viewModel.setDailyMinutes(500)
        assertEquals(60, viewModel.uiState.value.dailyMinutes)
    }
}
