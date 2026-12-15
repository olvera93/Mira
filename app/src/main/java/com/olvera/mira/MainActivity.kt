package com.olvera.mira

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.background
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.olvera.mira.ui.navigation.MiraDestinations
import com.olvera.mira.ui.navigation.MiraNavHost
import com.olvera.mira.ui.theme.MiraTheme
import kotlinx.coroutines.flow.first

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val userRepository = (application as MiraApplication).container.userRepository

        setContent {
            MiraTheme {
                // Read the saved profile once to decide where the app starts.
                val startDestination by produceState<String?>(initialValue = null) {
                    val profile = userRepository.profile.first()
                    value = if (profile.onboardingCompleted) {
                        MiraDestinations.HOME
                    } else {
                        MiraDestinations.ONBOARDING
                    }
                }

                val start = startDestination
                if (start == null) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(MaterialTheme.colorScheme.background),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                } else {
                    MiraNavHost(startDestination = start, modifier = Modifier.fillMaxSize())
                }
            }
        }
    }
}
