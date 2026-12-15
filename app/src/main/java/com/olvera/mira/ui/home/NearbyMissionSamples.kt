package com.olvera.mira.ui.home

import com.olvera.mira.R

object NearbyMissionSamples {

    val items = listOf(
        NearbyMissionUiModel(
            id = "reflections",
            title = "Reflejos en la ciudad",
            category = "Reflejos",
            distance = "300 m",
            difficulty = "Fácil",
            imageRes = R.drawable.interest_reflections
        ),
        NearbyMissionUiModel(
            id = "colors",
            title = "Colores locales",
            category = "Color",
            distance = "750 m",
            difficulty = "Fácil",
            imageRes = R.drawable.interest_colors
        ),
        NearbyMissionUiModel(
            id = "composition",
            title = "Detalles ocultos",
            category = "Composición",
            distance = "1.2 km",
            difficulty = "Medio",
            imageRes = R.drawable.interest_composition
        )
    )
}