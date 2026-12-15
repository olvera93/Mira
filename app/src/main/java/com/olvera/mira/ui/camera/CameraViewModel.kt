package com.olvera.mira.ui.camera

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.olvera.mira.di.appContainer
import com.olvera.mira.domain.model.Mission
import com.olvera.mira.domain.repository.MissionRepository
import com.olvera.mira.ui.navigation.MiraDestinations
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CameraUiState(
    val mission: Mission? = null,
    val showGrid: Boolean = true,
    val showLevel: Boolean = true,
    val isCapturing: Boolean = false,
    val errorMessage: String? = null
)

class CameraViewModel(
    savedStateHandle: SavedStateHandle,
    missionRepository: MissionRepository
) : ViewModel() {

    val day: Int = checkNotNull(savedStateHandle[MiraDestinations.ARG_DAY])

    private val _uiState = MutableStateFlow(CameraUiState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val mission = missionRepository.getDailyMission(day)
            _uiState.update { it.copy(mission = mission) }
        }
    }

    fun toggleGrid() = _uiState.update { it.copy(showGrid = !it.showGrid) }

    fun toggleLevel() = _uiState.update { it.copy(showLevel = !it.showLevel) }

    fun onCaptureStarted() = _uiState.update { it.copy(isCapturing = true, errorMessage = null) }

    fun onCaptureFinished() = _uiState.update { it.copy(isCapturing = false) }

    fun onCaptureFailed(message: String?) = _uiState.update {
        it.copy(isCapturing = false, errorMessage = message ?: "No se pudo tomar la foto.")
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                CameraViewModel(createSavedStateHandle(), appContainer().missionRepository)
            }
        }
    }
}
