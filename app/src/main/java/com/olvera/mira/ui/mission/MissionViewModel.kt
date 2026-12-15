package com.olvera.mira.ui.mission

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.olvera.mira.di.appContainer
import com.olvera.mira.domain.model.Mission
import com.olvera.mira.domain.repository.MissionRepository
import com.olvera.mira.domain.repository.ProgressRepository
import com.olvera.mira.ui.navigation.MiraRoutes
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class MissionUiState(
    val isLoading: Boolean = true,
    val mission: Mission? = null,
    val isUnlocked: Boolean = false,
    val isCompleted: Boolean = false,
    val photoUri: String? = null
)

class MissionViewModel(
    savedStateHandle: SavedStateHandle,
    missionRepository: MissionRepository,
    progressRepository: ProgressRepository
) : ViewModel() {

    private val day: Int = checkNotNull(savedStateHandle[MiraRoutes.ARG_DAY])

    val uiState: StateFlow<MissionUiState> = progressRepository.progress
        .map { progress ->
            MissionUiState(
                isLoading = false,
                mission = missionRepository.getDailyMission(day),
                isUnlocked = progress.isUnlocked(day),
                isCompleted = progress.isCompleted(day),
                photoUri = progress.photoUris[day]
            )
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), MissionUiState())

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val container = appContainer()
                MissionViewModel(
                    createSavedStateHandle(),
                    container.missionRepository,
                    container.progressRepository
                )
            }
        }
    }
}
