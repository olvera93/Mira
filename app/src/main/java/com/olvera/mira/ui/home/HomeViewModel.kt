package com.olvera.mira.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.olvera.mira.di.appContainer
import com.olvera.mira.domain.repository.MissionRepository
import com.olvera.mira.domain.repository.ProgressRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class HomeViewModel(
    private val missionRepository: MissionRepository,
    progressRepository: ProgressRepository
) : ViewModel() {

    val uiState: StateFlow<HomeUiState> = progressRepository.progress
        .map { progress ->
            val missions = missionRepository.getAllMissions()
            val current = progress.currentDay
            HomeUiState(
                isLoading = false,
                completedDays = progress.completedCount,
                points = missions
                    .filter { progress.isCompleted(it.dayNumber) }
                    .sumOf { it.points },
                badges = missions
                    .filter { progress.isCompleted(it.dayNumber) }
                    .map { EarnedBadge(it.emoji, it.badgeName) },
                photoUris = progress.photoUris.toSortedMap().values.toList(),
                totalDays = progress.totalDays,
                dailyMission = missions.firstOrNull { it.dayNumber == current },
                isChallengeComplete = progress.isChallengeComplete,
                days = missions.map { mission ->
                    DayItem(
                        dayNumber = mission.dayNumber,
                        title = mission.title,
                        technique = mission.technique,
                        isUnlocked = progress.isUnlocked(mission.dayNumber),
                        isCompleted = progress.isCompleted(mission.dayNumber),
                        isCurrent = mission.dayNumber == current
                    )
                }
            )
        }
        .catch { e -> emit(HomeUiState(isLoading = false, errorMessage = e.message)) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HomeUiState())

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val container = appContainer()
                HomeViewModel(container.missionRepository, container.progressRepository)
            }
        }
    }
}
