package com.olvera.mira.ui.result

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.olvera.mira.di.appContainer
import com.olvera.mira.domain.model.Mission
import com.olvera.mira.domain.repository.MissionRepository
import com.olvera.mira.domain.repository.UserRepository
import com.olvera.mira.ui.navigation.MiraDestinations
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class ResultUiState(
    val mission: Mission? = null,
    val totalDays: Int = 7,
    val nextDay: Int? = null
)

class ResultViewModel(
    savedStateHandle: SavedStateHandle,
    missionRepository: MissionRepository,
    userRepository: UserRepository
) : ViewModel() {

    private val day: Int = checkNotNull(savedStateHandle[MiraDestinations.ARG_DAY])

    val uiState: StateFlow<ResultUiState> = userRepository.progress
        .map { progress ->
            ResultUiState(
                mission = missionRepository.getDailyMission(day),
                totalDays = progress.totalDays,
                nextDay = progress.currentDay
            )
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ResultUiState())

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val container = appContainer()
                ResultViewModel(
                    createSavedStateHandle(),
                    container.missionRepository,
                    container.userRepository
                )
            }
        }
    }
}
