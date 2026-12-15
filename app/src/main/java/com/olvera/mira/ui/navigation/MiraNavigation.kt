package com.olvera.mira.ui.navigation

import android.net.Uri
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.olvera.mira.R
import com.olvera.mira.ui.camera.CameraScreen
import com.olvera.mira.ui.camera.CameraViewModel
import com.olvera.mira.ui.home.HomeScreen
import com.olvera.mira.ui.home.HomeUiState
import com.olvera.mira.ui.mission.LessonScreen
import com.olvera.mira.ui.mission.MissionViewModel
import com.olvera.mira.ui.mission.detail.MissionDetailScreen
import com.olvera.mira.ui.result.ResultScreen
import com.olvera.mira.ui.result.ResultViewModel
import com.olvera.mira.ui.review.ReviewScreen
import com.olvera.mira.ui.review.ReviewViewModel
import com.olvera.mira.ui.theme.MiraTextPrimary

object MiraRoutes {
    const val ARG_DAY = "day"
    const val ARG_URI = "uri"

    const val HOME = "home"
    const val MISSION_DETAIL = "mission_detail/{$ARG_DAY}"
    const val LESSON = "lesson/{$ARG_DAY}"
    const val CAMERA = "camera/{$ARG_DAY}"
    const val REVIEW = "review/{$ARG_DAY}?$ARG_URI={$ARG_URI}"
    const val RESULT = "result/{$ARG_DAY}"

    fun missionDetail(day: Int) = "mission_detail/$day"
    fun lesson(day: Int) = "lesson/$day"
    fun camera(day: Int) = "camera/$day"
    fun review(day: Int, uri: Uri) = "review/$day?$ARG_URI=${Uri.encode(uri.toString())}"
    fun result(day: Int) = "result/$day"
}

private val dayArgument = navArgument(MiraRoutes.ARG_DAY) { type = NavType.IntType }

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
                    homeUiState.dailyMission?.let {
                        navController.navigate(MiraRoutes.missionDetail(it.dayNumber))
                    }
                },
                onCameraClick = {
                    homeUiState.dailyMission?.let {
                        navController.navigate(MiraRoutes.camera(it.dayNumber))
                    }
                }
            )
        }

        composable(MiraRoutes.MISSION_DETAIL, arguments = listOf(dayArgument)) {
            val viewModel: MissionViewModel = viewModel(factory = MissionViewModel.Factory)
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            val mission = uiState.mission

            if (mission != null) {
                MissionDetailScreen(
                    mission = mission,
                    imageRes = R.drawable.onboarding_city,
                    onBack = {
                        navController.popBackStack()
                    },
                    onStartCapture = {
                        navController.navigate(MiraRoutes.camera(mission.dayNumber))
                    },
                    onLearnTechnique = {
                        navController.navigate(MiraRoutes.lesson(mission.dayNumber))
                    },
                    isUnlocked = uiState.isUnlocked
                )
            } else if (!uiState.isLoading) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No hay una misión disponible.", color = MiraTextPrimary)
                }
            }
        }

        composable(MiraRoutes.LESSON, arguments = listOf(dayArgument)) {
            val viewModel: MissionViewModel = viewModel(factory = MissionViewModel.Factory)
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            LessonScreen(
                uiState = uiState,
                onBack = { navController.popBackStack() },
                onUnderstood = { day ->
                    navController.navigate(MiraRoutes.camera(day)) {
                        popUpTo(MiraRoutes.LESSON) { inclusive = true }
                    }
                }
            )
        }

        composable(MiraRoutes.CAMERA, arguments = listOf(dayArgument)) {
            val viewModel: CameraViewModel = viewModel(factory = CameraViewModel.Factory)
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            CameraScreen(
                uiState = uiState,
                onToggleGrid = viewModel::toggleGrid,
                onToggleLevel = viewModel::toggleLevel,
                onCaptureStarted = viewModel::onCaptureStarted,
                onCaptureFailed = viewModel::onCaptureFailed,
                onPhotoSaved = { uri ->
                    viewModel.onCaptureFinished()
                    navController.navigate(MiraRoutes.review(viewModel.day, uri))
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            MiraRoutes.REVIEW,
            arguments = listOf(
                dayArgument,
                navArgument(MiraRoutes.ARG_URI) { type = NavType.StringType }
            )
        ) { entry ->
            val day = entry.arguments?.getInt(MiraRoutes.ARG_DAY) ?: 1
            val viewModel: ReviewViewModel = viewModel(factory = ReviewViewModel.Factory)
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            ReviewScreen(
                uiState = uiState,
                onToggleCheck = viewModel::toggleCheck,
                onSubmit = viewModel::completeDay,
                onRetake = { navController.popBackStack() },
                onSubmitted = {
                    navController.navigate(MiraRoutes.result(day)) {
                        popUpTo(MiraRoutes.HOME)
                    }
                }
            )
        }

        composable(MiraRoutes.RESULT, arguments = listOf(dayArgument)) {
            val viewModel: ResultViewModel = viewModel(factory = ResultViewModel.Factory)
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            ResultScreen(
                uiState = uiState,
                onContinue = { nextDay ->
                    val target = nextDay?.let(MiraRoutes::missionDetail) ?: MiraRoutes.HOME
                    navController.navigate(target) {
                        popUpTo(MiraRoutes.HOME)
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}
