package com.olvera.mira.ui.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.olvera.mira.di.appContainer
import com.olvera.mira.domain.model.PhotographyInterest
import com.olvera.mira.domain.model.PhotographyLevel
import com.olvera.mira.domain.model.UserProfile
import com.olvera.mira.domain.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class OnboardingViewModel(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(OnboardingUiState())

    val uiState = _uiState.asStateFlow()

    fun nextStep() {
        _uiState.update { state ->
            if (!state.canContinue) state
            else state.copy(
                currentStep = (state.currentStep + 1)
                    .coerceAtMost(OnboardingUiState.LAST_STEP)
            )
        }
    }

    fun previousStep() {
        _uiState.update { state ->
            state.copy(currentStep = (state.currentStep - 1).coerceAtLeast(0))
        }
    }

    fun toggleInterest(interest: PhotographyInterest) {
        _uiState.update { state ->
            val updated =
                if (interest in state.selectedInterests) state.selectedInterests - interest
                else state.selectedInterests + interest
            state.copy(selectedInterests = updated)
        }
    }

    fun selectLevel(level: PhotographyLevel) {
        _uiState.update { it.copy(level = level) }
    }

    fun setDailyMinutes(minutes: Int) {
        _uiState.update { it.copy(dailyMinutes = minutes.coerceIn(5, 60)) }
    }

    fun finish() {
        val state = _uiState.value
        if (state.isSaving) return
        _uiState.update { it.copy(isSaving = true, errorMessage = null) }
        viewModelScope.launch {
            try {
                userRepository.saveProfile(
                    UserProfile(
                        interests = state.selectedInterests,
                        level = state.level,
                        dailyMinutes = state.dailyMinutes,
                        onboardingCompleted = true
                    )
                )
                _uiState.update { it.copy(isSaving = false, isFinished = true) }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(isSaving = false, errorMessage = e.message ?: "No se pudo guardar.")
                }
            }
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer { OnboardingViewModel(appContainer().userRepository) }
        }
    }
}
