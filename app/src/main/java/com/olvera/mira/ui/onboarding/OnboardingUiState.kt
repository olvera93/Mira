package com.olvera.mira.ui.onboarding

import com.olvera.mira.domain.model.PhotographyInterest
import com.olvera.mira.domain.model.PhotographyLevel

data class OnboardingUiState(
    val currentStep: Int = 0,
    val selectedInterests: Set<PhotographyInterest> = emptySet(),
    val level: PhotographyLevel = PhotographyLevel.BEGINNER,
    val dailyMinutes: Int = 10,
    val isSaving: Boolean = false,
    val isFinished: Boolean = false,
    val errorMessage: String? = null
) {
    val canContinue: Boolean
        get() = currentStep != 1 || selectedInterests.isNotEmpty()

    companion object {
        const val LAST_STEP = 2
        val MINUTE_OPTIONS = listOf(5, 10, 15, 20, 30)
    }
}
