package com.olvera.mira.ui.review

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
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ReviewUiState(
    val photoUri: String,
    val mission: Mission? = null,
    val checkedItems: Set<Int> = emptySet(),
    val isSaving: Boolean = false,
    val isSaved: Boolean = false
) {
    val allChecked: Boolean
        get() = mission != null && checkedItems.size == mission.selfCheck.size
}

class ReviewViewModel(
    savedStateHandle: SavedStateHandle,
    missionRepository: MissionRepository,
    private val userRepository: UserRepository
) : ViewModel() {

    private val day: Int = checkNotNull(savedStateHandle[MiraDestinations.ARG_DAY])

    private val _uiState = MutableStateFlow(
        ReviewUiState(photoUri = checkNotNull(savedStateHandle[MiraDestinations.ARG_URI]))
    )
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val mission = missionRepository.getDailyMission(day)
            _uiState.update { it.copy(mission = mission) }
        }
    }

    fun toggleCheck(index: Int) = _uiState.update { state ->
        val updated =
            if (index in state.checkedItems) state.checkedItems - index
            else state.checkedItems + index
        state.copy(checkedItems = updated)
    }

    fun completeDay() {
        if (_uiState.value.isSaving) return
        _uiState.update { it.copy(isSaving = true) }
        viewModelScope.launch {
            userRepository.completeDay(day, _uiState.value.photoUri)
            _uiState.update { it.copy(isSaving = false, isSaved = true) }
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val container = appContainer()
                ReviewViewModel(
                    createSavedStateHandle(),
                    container.missionRepository,
                    container.userRepository
                )
            }
        }
    }
}
