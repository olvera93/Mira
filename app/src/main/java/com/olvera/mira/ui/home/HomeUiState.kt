package com.olvera.mira.ui.home

import com.olvera.mira.domain.model.Mission

data class HomeUiState(
    val isLoading: Boolean = true,
    val challengeTitle: String = "Mira tu ciudad en 7 días",
    val completedDays: Int = 0,
    val totalDays: Int = 7,
    val points: Int = 0,
    val dailyMission: Mission? = null,
    val days: List<DayItem> = emptyList(),
    val badges: List<EarnedBadge> = emptyList(),
    val photoUris: List<String> = emptyList(),
    val isChallengeComplete: Boolean = false,
    val errorMessage: String? = null
)

data class DayItem(
    val dayNumber: Int,
    val title: String,
    val technique: String,
    val isUnlocked: Boolean,
    val isCompleted: Boolean,
    val isCurrent: Boolean
)

data class EarnedBadge(val emoji: String, val name: String)
