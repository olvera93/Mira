package com.olvera.mira.ui.navigation

import android.net.Uri
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.olvera.mira.R
import com.olvera.mira.ui.camera.CameraScreen
import com.olvera.mira.ui.home.HomeScreen
import com.olvera.mira.ui.home.HomeUiState
import com.olvera.mira.ui.mission.detail.MissionDetailScreen
import com.olvera.mira.ui.review.ReviewScreen

private object MiraRoutes {
    const val HOME = "home"
    const val MISSION_DETAIL = "mission_detail"

    const val CAMERA = "camera"

    const val ARG_URI = "uri"
    const val REVIEW = "review?$ARG_URI={$ARG_URI}"

    // The photo Uri contains "/" and ":", so it must be encoded to fit in a route.
    fun review(uri: Uri) = "review?$ARG_URI=${Uri.encode(uri.toString())}"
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
                },
                onPhotoTaken = { uri ->
                    navController.navigate(MiraRoutes.review(uri))
                }
            )
        }

        composable(
            route = MiraRoutes.REVIEW,
            arguments = listOf(
                navArgument(MiraRoutes.ARG_URI) { type = NavType.StringType }
            )
        ) { entry ->
            val photoUri = entry.arguments?.getString(MiraRoutes.ARG_URI).orEmpty()

            ReviewScreen(
                photoUri = photoUri,
                mission = homeUiState.dailyMission,
                onRetake = {
                    navController.popBackStack()
                },
                onSubmit = {
                    // Step 10 saves the day here; for now go back to Inicio.
                    navController.navigate(MiraRoutes.HOME) {
                        popUpTo(MiraRoutes.HOME) { inclusive = true }
                    }
                }
            )
        }
    }
}
