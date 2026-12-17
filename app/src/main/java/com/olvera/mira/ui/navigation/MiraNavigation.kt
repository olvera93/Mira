package com.olvera.mira.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.olvera.mira.R
import com.olvera.mira.ui.camera.CameraScreen
import com.olvera.mira.ui.home.HomeScreen
import com.olvera.mira.ui.home.HomeUiState
import com.olvera.mira.ui.mission.detail.MissionDetailScreen

private object MiraRoutes {
    const val HOME = "home"
    const val MISSION_DETAIL = "mission_detail"

    const val CAMERA = "camera"
}

@Composable
fun MiraNavigation(
    homeUiState: HomeUiState,
    modifier: Modifier = Modifier
) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = MiraRoutes.HOME,
        modifier = modifier
    ) {
        composable(MiraRoutes.HOME) {
            HomeScreen(
                uiState = homeUiState,
                onMissionClick = {
                    navController.navigate(MiraRoutes.MISSION_DETAIL)
                }
            )
        }

        composable(MiraRoutes.MISSION_DETAIL) {
            val mission = homeUiState.dailyMission

            if (mission != null) {
                MissionDetailScreen(
                    mission = mission,
                    imageRes = R.drawable.onboarding_city,
                    onBack = {
                        navController.popBackStack()
                    },
                    onStartCapture = {
                        navController.navigate(MiraRoutes.CAMERA)
                    }
                )
            } else {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No hay una misión disponible.")
                }
            }
        }

        composable(MiraRoutes.CAMERA) {
            CameraScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}