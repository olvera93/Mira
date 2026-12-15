package com.olvera.mira.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import com.olvera.mira.ui.placeholder.ComingSoonScreen
import com.olvera.mira.ui.theme.MiraNightBackground

@Composable
fun HomeScreen(
    uiState: HomeUiState,
    onMissionClick: () -> Unit,
    onCameraClick: () -> Unit,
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

        if (selectedDestination != HomeDestination.HOME) {
            ComingSoonScreen(
                destination = selectedDestination,
                modifier = modifier.weight(1f)
            )
        } else Column(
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
        }

        HomeBottomBar(
            selectedDestination = selectedDestination,
            onDestinationSelected = { destination ->
                selectedDestination = destination
            },
            onCameraClick = onCameraClick
        )
    }
}