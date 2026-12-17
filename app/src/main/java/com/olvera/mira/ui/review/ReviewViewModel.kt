package com.olvera.mira.ui.review

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.olvera.mira.domain.repository.ProgressRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ReviewViewModel(
    private val progressRepository: ProgressRepository
) : ViewModel() {

    private val _isSubmitting = MutableStateFlow(false)
    val isSubmitting = _isSubmitting.asStateFlow()

    // Marks the day as done with its photo, then calls onSaved.
    fun submit(day: Int, photoUri: String, onSaved: () -> Unit) {
        if (_isSubmitting.value) return

        viewModelScope.launch {
            _isSubmitting.value = true
            try {
                progressRepository.completeDay(day, photoUri)
                onSaved()
            } finally {
                _isSubmitting.value = false
            }
        }
    }
}
