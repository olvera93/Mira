package com.olvera.mira.ui.onboarding

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.olvera.mira.ui.components.Eyebrow
import com.olvera.mira.ui.components.MiraPrimaryButton
import com.olvera.mira.ui.components.MiraSecondaryButton
import com.olvera.mira.ui.theme.Charcoal
import com.olvera.mira.ui.theme.Gold
import com.olvera.mira.ui.theme.Graphite
import com.olvera.mira.ui.theme.Ink
import com.olvera.mira.ui.theme.TextMuted
import com.olvera.mira.ui.theme.TextPrimary
import com.olvera.mira.ui.theme.Wordmark
import com.olvera.mira.domain.model.PhotographyInterest
import com.olvera.mira.domain.model.PhotographyLevel

@Composable
fun OnboardingScreen(
    uiState: OnboardingUiState,
    onNext: () -> Unit,
    onPrevious: () -> Unit,
    onToggleInterest: (PhotographyInterest) -> Unit,
    onSelectLevel: (PhotographyLevel) -> Unit,
    onSelectMinutes: (Int) -> Unit,
    onFinish: () -> Unit,
    onFinished: () -> Unit,
    modifier: Modifier = Modifier
) {
    LaunchedEffect(uiState.isFinished) {
        if (uiState.isFinished) onFinished()
    }

    if (uiState.currentStep == 0) {
        WelcomeScreen(onStart = onNext, modifier = modifier)
        return
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Eyebrow("Paso ${uiState.currentStep} de ${OnboardingUiState.LAST_STEP}")

        when (uiState.currentStep) {
            1 -> InterestsStep(uiState, onToggleInterest, onPrevious, onNext)
            else -> AdventureStep(uiState, onSelectLevel, onSelectMinutes, onPrevious, onFinish)
        }

        uiState.errorMessage?.let {
            Text(text = it, color = MaterialTheme.colorScheme.error)
        }
    }
}

/** Screen 1 of the concept: "Bienvenida". */
@Composable
private fun WelcomeScreen(onStart: () -> Unit, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    0f to Color(0xFF2B1D12),
                    0.45f to Color(0xFF6B3F17),
                    0.75f to Color(0xFF241911),
                    1f to Ink
                )
            )
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("MIRA", style = Wordmark, color = TextPrimary)
            Text(
                "Tu ciudad\nes tu próxima aventura",
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary,
                textAlign = TextAlign.Center
            )
        }
        Column(
            modifier = Modifier.align(Alignment.BottomCenter),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            MiraPrimaryButton(text = "Empezar mi aventura", onClick = onStart)
            Text(
                "Descubre. Aprende. Captura.",
                style = MaterialTheme.typography.bodySmall,
                color = TextMuted
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun InterestsStep(
    uiState: OnboardingUiState,
    onToggleInterest: (PhotographyInterest) -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit
) {
    Text(
        text = "¿Qué te gustaría aprender?",
        style = MaterialTheme.typography.headlineMedium
    )
    Text("Elige uno o más temas.")

    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        PhotographyInterest.entries.forEach { interest ->
            FilterChip(
                selected = interest in uiState.selectedInterests,
                onClick = { onToggleInterest(interest) },
                label = { Text(interest.label) }
            )
        }
    }

    NavigationRow(
        onPrevious = onPrevious,
        primaryLabel = "Continuar",
        primaryEnabled = uiState.canContinue,
        onPrimary = onNext
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AdventureStep(
    uiState: OnboardingUiState,
    onSelectLevel: (PhotographyLevel) -> Unit,
    onSelectMinutes: (Int) -> Unit,
    onPrevious: () -> Unit,
    onFinish: () -> Unit
) {
    Text(text = "Define tu aventura.", style = MaterialTheme.typography.headlineMedium)

    Text("¿Cuál es tu nivel?", style = MaterialTheme.typography.titleMedium)
    PhotographyLevel.entries.forEach { level ->
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (uiState.level == level) Graphite else Charcoal
            ),
            border = if (uiState.level == level) BorderStroke(1.dp, Gold) else null,
            modifier = Modifier
                .fillMaxWidth()
                .selectable(
                    selected = uiState.level == level,
                    onClick = { onSelectLevel(level) },
                    role = Role.RadioButton
                )
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(selected = uiState.level == level, onClick = null)
                Column(modifier = Modifier.padding(start = 12.dp)) {
                    Text(level.label, style = MaterialTheme.typography.titleSmall)
                    Text(level.description, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }

    Text("¿Cuánto tiempo al día?", style = MaterialTheme.typography.titleMedium)
    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        OnboardingUiState.MINUTE_OPTIONS.forEach { minutes ->
            FilterChip(
                selected = uiState.dailyMinutes == minutes,
                onClick = { onSelectMinutes(minutes) },
                label = { Text("$minutes min") }
            )
        }
    }

    NavigationRow(
        onPrevious = onPrevious,
        primaryLabel = if (uiState.isSaving) "Guardando..." else "Comenzar reto",
        primaryEnabled = !uiState.isSaving,
        onPrimary = onFinish
    )
}

@Composable
private fun NavigationRow(
    onPrevious: () -> Unit,
    primaryLabel: String,
    primaryEnabled: Boolean,
    onPrimary: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        MiraPrimaryButton(text = primaryLabel, onClick = onPrimary, enabled = primaryEnabled)
        MiraSecondaryButton(
            text = "Atrás",
            onClick = onPrevious,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
