package com.olvera.mira.ui.navigation

import android.net.Uri
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.olvera.mira.R
import com.olvera.mira.data.mission.FakeMissionRepository
import com.olvera.mira.data.progress.DataStoreProgressRepository
import com.olvera.mira.domain.model.Mission
import com.olvera.mira.domain.repository.MissionRepository
import com.olvera.mira.ui.camera.CameraScreen
import com.olvera.mira.ui.home.HomeScreen
import com.olvera.mira.ui.home.HomeUiState
import com.olvera.mira.ui.mission.detail.MissionDetailScreen
import com.olvera.mira.ui.result.ResultScreen
import com.olvera.mira.ui.review.ReviewScreen
import com.olvera.mira.ui.review.ReviewViewModel
import com.olvera.mira.ui.review.ReviewViewModelFactory

private object MiraRoutes {
    const val HOME = "home"

    const val ARG_DAY = "day"
    const val ARG_URI = "uri"

    const val MISSION_DETAIL = "mission_detail/{$ARG_DAY}"
    const val CAMERA = "camera/{$ARG_DAY}"
    const val REVIEW = "review/{$ARG_DAY}?$ARG_URI={$ARG_URI}"

    fun missionDetail(day: Int) = "mission_detail/$day"
    fun camera(day: Int) = "camera/$day"

    // The photo Uri contains "/" and ":", so it must be encoded to fit in a route.
    fun review(day: Int, uri: Uri) = "review/$day?$ARG_URI=${Uri.encode(uri.toString())}"

    const val RESULT = "result/{$ARG_DAY}?$ARG_URI={$ARG_URI}"

    fun result(day: Int, uri: String) = "result/$day?$ARG_URI=${Uri.encode(uri)}"
}

@Composable
fun MiraNavigation(
    homeUiState: HomeUiState,
    modifier: Modifier = Modifier,
    missionRepository: MissionRepository = remember { FakeMissionRepository() }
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
                    homeUiState.dailyMission?.let { mission ->
                        navController.navigate(MiraRoutes.missionDetail(mission.dayNumber))
                    }
                }
            )
        }

        composable(
            route = MiraRoutes.MISSION_DETAIL,
            arguments = listOf(
                navArgument(MiraRoutes.ARG_DAY) { type = NavType.IntType }
            )
        ) { entry ->
            val day = entry.arguments?.getInt(MiraRoutes.ARG_DAY) ?: 1
            val mission = homeUiState.dailyMission

            if (mission != null) {
                MissionDetailScreen(
                    mission = mission,
                    imageRes = R.drawable.onboarding_city,
                    onBack = {
                        navController.popBackStack()
                    },
                    onStartCapture = {
                        navController.navigate(MiraRoutes.camera(day))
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

        composable(
            route = MiraRoutes.CAMERA,
            arguments = listOf(
                navArgument(MiraRoutes.ARG_DAY) { type = NavType.IntType }
            )
        ) { entry ->
            val day = entry.arguments?.getInt(MiraRoutes.ARG_DAY) ?: 1

            CameraScreen(
                onBack = {
                    navController.popBackStack()
                },
                onPhotoTaken = { uri ->
                    navController.navigate(MiraRoutes.review(day, uri))
                }
            )
        }

        composable(
            route = MiraRoutes.REVIEW,
            arguments = listOf(
                navArgument(MiraRoutes.ARG_DAY) { type = NavType.IntType },
                navArgument(MiraRoutes.ARG_URI) { type = NavType.StringType }
            )
        ) { entry ->
            val day = entry.arguments?.getInt(MiraRoutes.ARG_DAY) ?: 1
            val photoUri = entry.arguments?.getString(MiraRoutes.ARG_URI).orEmpty()

            val context = LocalContext.current
            val reviewViewModel: ReviewViewModel = viewModel(
                factory = ReviewViewModelFactory(
                    DataStoreProgressRepository(context.applicationContext)
                )
            )
            val isSubmitting by reviewViewModel.isSubmitting.collectAsStateWithLifecycle()

            ReviewScreen(
                photoUri = photoUri,
                mission = homeUiState.dailyMission,
                onRetake = {
                    navController.popBackStack()
                },
                isSubmitting = isSubmitting,
                onSubmit = {
                    reviewViewModel.submit(day, photoUri) {
                        // Camera and Entrega leave the back stack: back from Resultado goes to Inicio.
                        navController.navigate(MiraRoutes.result(day, photoUri)) {
                            popUpTo(MiraRoutes.HOME)
                        }
                    }
                }
            )
        }

        composable(
            route = MiraRoutes.RESULT,
            arguments = listOf(
                navArgument(MiraRoutes.ARG_DAY) { type = NavType.IntType },
                navArgument(MiraRoutes.ARG_URI) { type = NavType.StringType }
            )
        ) { entry ->
            val day = entry.arguments?.getInt(MiraRoutes.ARG_DAY) ?: 1
            val photoUri = entry.arguments?.getString(MiraRoutes.ARG_URI).orEmpty()

            // Inicio already moved on to the next day, so look up the mission that was just done.
            val mission by produceState<Mission?>(initialValue = null, day) {
                value = missionRepository.getDailyMission(day)
            }

            ResultScreen(
                day = day,
                photoUri = photoUri,
                mission = mission,
                completedDays = homeUiState.completedDays,
                totalDays = homeUiState.totalDays,
                onContinue = {
                    navController.popBackStack()
                }
            )
        }
    }
}
