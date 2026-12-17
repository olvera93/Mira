package com.olvera.mira.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.olvera.mira.domain.repository.MissionRepository
import com.olvera.mira.domain.repository.ProgressRepository

class HomeViewModelFactory(
    private val missionRepository: MissionRepository,
    private val progressRepository: ProgressRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {
        if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HomeViewModel(missionRepository, progressRepository) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class: ${modelClass.name}"
        )
    }
}
