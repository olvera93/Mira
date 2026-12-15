package com.olvera.mira.domain.model

data class UserProfile(
    val interests: Set<PhotographyInterest> = emptySet(),
    val level: PhotographyLevel = PhotographyLevel.BEGINNER,
    val dailyMinutes: Int = 10,
    val onboardingCompleted: Boolean = false
)
