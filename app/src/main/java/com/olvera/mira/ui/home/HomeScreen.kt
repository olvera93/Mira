package com.olvera.mira.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.olvera.mira.R
import com.olvera.mira.ui.home.components.FeaturedMissionCard
import com.olvera.mira.ui.home.components.HomeHeader
import com.olvera.mira.ui.home.components.NearbyMissionsSection
import com.olvera.mira.ui.home.components.WeeklyProgress
import com.olvera.mira.ui.theme.MiraNightBackground
import com.olvera.mira.ui.theme.MiraTextSecondary

@Composable
fun HomeScreen(
    uiState: HomeUiState,
    onMissionClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    var selectedDestination by rememberSaveable {
        mutableStateOf(HomeDestination.HOME)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MiraNightBackground)
    ) {

        Column(
            modifier = modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            HomeHeader(
                userName = "Gonzalo",
                onProfileClick = {

                }
            )

            WeeklyProgress(
                completedDays = uiState.completedDays,
                totalDays = uiState.totalDays
            )

            uiState.dailyMission?.let { mission ->

                FeaturedMissionCard(
                    mission = mission,
                    imageRes = R.drawable.onboarding_city,
                    onClick = onMissionClick
                )

                NearbyMissionsSection(
                    mission = NearbyMissionSamples.items,
                    onMissionClick = { missionId ->

                    },
                    onSeeAllClick = {

                    }
                )
            }

            if (!uiState.isLoading && uiState.dailyMission == null) {
                Text(
                    text = "La misión de hoy llega pronto.",
                    color = MiraTextSecondary,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        HomeBottomBar(
            selectedDestination = selectedDestination,
            onDestinationSelected = { destination ->
                selectedDestination = destination
            },
            onCameraClick = {}
        )
    }
}