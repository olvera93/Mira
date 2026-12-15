package com.olvera.mira.ui.navigation

import android.net.Uri
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.olvera.mira.ui.camera.CameraScreen
import com.olvera.mira.ui.camera.CameraViewModel
import com.olvera.mira.ui.home.HomeScreen
import com.olvera.mira.ui.home.HomeViewModel
import com.olvera.mira.ui.mission.LessonScreen
import com.olvera.mira.ui.mission.MissionScreen
import com.olvera.mira.ui.mission.MissionViewModel
import com.olvera.mira.ui.onboarding.OnboardingScreen
import com.olvera.mira.ui.onboarding.OnboardingViewModel
import com.olvera.mira.ui.placeholder.ComingSoonScreen
import com.olvera.mira.ui.result.ResultScreen
import com.olvera.mira.ui.result.ResultViewModel
import com.olvera.mira.ui.review.ReviewScreen
import com.olvera.mira.ui.review.ReviewViewModel
import com.olvera.mira.ui.theme.Charcoal
import com.olvera.mira.ui.theme.Cream
import com.olvera.mira.ui.theme.Gold
import com.olvera.mira.ui.theme.OnCream
import com.olvera.mira.ui.theme.TextMuted

object MiraDestinations {
    const val ARG_DAY = "day"
    const val ARG_URI = "uri"

    const val ONBOARDING = "onboarding"
    const val HOME = "home"
    const val EXPLORE = "explore"
    const val CHALLENGES = "challenges"
    const val PROFILE = "profile"
    const val MISSION = "mission/{$ARG_DAY}"
    const val LESSON = "lesson/{$ARG_DAY}"
    const val CAMERA = "camera/{$ARG_DAY}"
    const val REVIEW = "review/{$ARG_DAY}?$ARG_URI={$ARG_URI}"
    const val RESULT = "result/{$ARG_DAY}"

    fun mission(day: Int) = "mission/$day"
    fun lesson(day: Int) = "lesson/$day"
    fun camera(day: Int) = "camera/$day"
    fun review(day: Int, uri: Uri) = "review/$day?$ARG_URI=${Uri.encode(uri.toString())}"
    fun result(day: Int) = "result/$day"
}

private enum class Tab(val route: String, val label: String, val icon: ImageVector) {
    HOME(MiraDestinations.HOME, "Inicio", Icons.Filled.Home),
    EXPLORE(MiraDestinations.EXPLORE, "Explorar", Icons.Filled.Search),
    CHALLENGES(MiraDestinations.CHALLENGES, "Retos", Icons.Filled.FavoriteBorder),
    PROFILE(MiraDestinations.PROFILE, "Perfil", Icons.Filled.Person)
}

private val dayArgument = navArgument(MiraDestinations.ARG_DAY) { type = NavType.IntType }

@Composable
fun MiraNavHost(
    startDestination: String,
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBottomBar = Tab.entries.any { it.route == currentRoute }

    // The "+" button jumps straight into today's mission camera.
    val homeViewModel: HomeViewModel = viewModel(factory = HomeViewModel.Factory)
    val homeState by homeViewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        modifier = modifier,
        bottomBar = {
            if (showBottomBar) {
                MiraBottomBar(
                    currentRoute = currentRoute,
                    onSelectTab = { navController.navigateToTab(it.route) },
                    onCapture = {
                        homeState.dailyMission?.let {
                            navController.navigate(MiraDestinations.camera(it.dayNumber))
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(MiraDestinations.ONBOARDING) {
                val viewModel: OnboardingViewModel = viewModel(factory = OnboardingViewModel.Factory)
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()
                OnboardingScreen(
                    uiState = uiState,
                    onNext = viewModel::nextStep,
                    onPrevious = viewModel::previousStep,
                    onToggleInterest = viewModel::toggleInterest,
                    onSelectLevel = viewModel::selectLevel,
                    onSelectMinutes = viewModel::setDailyMinutes,
                    onFinish = viewModel::finish,
                    onFinished = {
                        navController.navigate(MiraDestinations.HOME) {
                            popUpTo(MiraDestinations.ONBOARDING) { inclusive = true }
                        }
                    }
                )
            }

            composable(MiraDestinations.HOME) {
                HomeScreen(
                    uiState = homeState,
                    onOpenMission = { day -> navController.navigate(MiraDestinations.mission(day)) }
                )
            }

            composable(MiraDestinations.EXPLORE) {
                ComingSoonScreen(
                    emoji = "🗺️",
                    title = "Explorar",
                    description = "Un mapa con misiones fotográficas cerca de ti."
                )
            }

            composable(MiraDestinations.CHALLENGES) {
                ComingSoonScreen(
                    emoji = "🤝",
                    title = "Retos",
                    description = "Invita a tus amigos y comparen sus fotos de cada día."
                )
            }

            composable(MiraDestinations.PROFILE) {
                ComingSoonScreen(
                    emoji = "👤",
                    title = "Perfil",
                    description = "Tus habilidades, insignias y fotos favoritas."
                )
            }

            composable(MiraDestinations.MISSION, arguments = listOf(dayArgument)) {
                val viewModel: MissionViewModel = viewModel(factory = MissionViewModel.Factory)
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()
                MissionScreen(
                    uiState = uiState,
                    onOpenCamera = { day -> navController.navigate(MiraDestinations.camera(day)) },
                    onOpenLesson = { day -> navController.navigate(MiraDestinations.lesson(day)) },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(MiraDestinations.LESSON, arguments = listOf(dayArgument)) {
                val viewModel: MissionViewModel = viewModel(factory = MissionViewModel.Factory)
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()
                LessonScreen(
                    uiState = uiState,
                    onBack = { navController.popBackStack() },
                    onUnderstood = { day ->
                        navController.navigate(MiraDestinations.camera(day)) {
                            popUpTo(MiraDestinations.LESSON) { inclusive = true }
                        }
                    }
                )
            }

            composable(MiraDestinations.CAMERA, arguments = listOf(dayArgument)) {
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
                        navController.navigate(MiraDestinations.review(viewModel.day, uri))
                    },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(
                MiraDestinations.REVIEW,
                arguments = listOf(
                    dayArgument,
                    navArgument(MiraDestinations.ARG_URI) { type = NavType.StringType }
                )
            ) { entry ->
                val day = entry.arguments?.getInt(MiraDestinations.ARG_DAY) ?: 1
                val viewModel: ReviewViewModel = viewModel(factory = ReviewViewModel.Factory)
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()
                ReviewScreen(
                    uiState = uiState,
                    onToggleCheck = viewModel::toggleCheck,
                    onSubmit = viewModel::completeDay,
                    onRetake = { navController.popBackStack() },
                    onSubmitted = {
                        navController.navigate(MiraDestinations.result(day)) {
                            popUpTo(MiraDestinations.HOME)
                        }
                    }
                )
            }

            composable(MiraDestinations.RESULT, arguments = listOf(dayArgument)) {
                val viewModel: ResultViewModel = viewModel(factory = ResultViewModel.Factory)
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()
                ResultScreen(
                    uiState = uiState,
                    onContinue = { nextDay ->
                        val target = nextDay?.let(MiraDestinations::mission) ?: MiraDestinations.HOME
                        navController.navigate(target) {
                            popUpTo(MiraDestinations.HOME)
                            launchSingleTop = true
                        }
                    }
                )
            }
        }
    }
}

private fun NavHostController.navigateToTab(route: String) {
    navigate(route) {
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}

@Composable
private fun MiraBottomBar(
    currentRoute: String?,
    onSelectTab: (Tab) -> Unit,
    onCapture: () -> Unit
) {
    NavigationBar(containerColor = Charcoal) {
        val colors = NavigationBarItemDefaults.colors(
            selectedIconColor = Gold,
            selectedTextColor = Gold,
            unselectedIconColor = TextMuted,
            unselectedTextColor = TextMuted,
            indicatorColor = Charcoal
        )
        Tab.entries.forEachIndexed { index, tab ->
            if (index == 2) {
                Box(
                    modifier = Modifier.weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    FloatingActionButton(
                        onClick = onCapture,
                        shape = CircleShape,
                        containerColor = Cream,
                        contentColor = OnCream,
                        modifier = Modifier.size(52.dp)
                    ) {
                        Icon(Icons.Filled.Add, contentDescription = "Tomar foto de la misión de hoy")
                    }
                }
            }
            NavigationBarItem(
                selected = currentRoute == tab.route,
                onClick = { onSelectTab(tab) },
                icon = { Icon(tab.icon, contentDescription = null) },
                label = { Text(tab.label) },
                colors = colors
            )
        }
    }
}
