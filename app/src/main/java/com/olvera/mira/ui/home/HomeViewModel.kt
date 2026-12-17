package com.olvera.mira.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.olvera.mira.domain.repository.MissionRepository
import com.olvera.mira.domain.repository.ProgressRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val missionRepository: MissionRepository,
    private val progressRepository: ProgressRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        HomeUiState()
    )

    val uiState = _uiState.asStateFlow()

    init {
        // Every time a day is completed, DataStore emits again:
        // update the counter and load the mission for the next day.
        viewModelScope.launch {
            progressRepository.progress.collect { progress ->
                _uiState.update {
                    it.copy(completedDays = progress.completedCount)
                }

                loadDailyMission(dayNumber = progress.currentDay)
            }
        }
    }

    private suspend fun loadDailyMission(dayNumber: Int) {
        _uiState.update {
            it.copy(
                isLoading = true,
                errorMessage = null
            )
        }

        try {
            val mission = missionRepository.getDailyMission(dayNumber)

            _uiState.update { currentState ->
                currentState.copy(
                    isLoading = false,
                    dailyMission = mission,
                    errorMessage = if (mission == null) {
                        "No se encontró la misión."
                    } else {
                        null
                    }
                )
            }
        } catch (e: Exception) {
            _uiState.update {
                it.copy(
                    isLoading = false,
                    errorMessage = e.message
                )
            }
        }
    }
}
