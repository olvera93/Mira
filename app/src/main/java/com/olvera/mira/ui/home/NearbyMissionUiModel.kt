package com.olvera.mira.ui.home

import androidx.annotation.DrawableRes

data class NearbyMissionUiModel(
    val id: String,
    val title: String,
    val category: String,
    val distance: String,
    val difficulty: String,
    @DrawableRes val imageRes: Int
)
