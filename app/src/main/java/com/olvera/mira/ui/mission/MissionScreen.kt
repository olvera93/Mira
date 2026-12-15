package com.olvera.mira.ui.mission

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.olvera.mira.ui.components.Eyebrow
import com.olvera.mira.ui.components.MiraPrimaryButton
import com.olvera.mira.ui.components.MiraSecondaryButton
import com.olvera.mira.ui.components.SunsetHeader
import com.olvera.mira.ui.components.UriImage
import com.olvera.mira.ui.theme.Charcoal
import com.olvera.mira.ui.theme.Gold
import com.olvera.mira.ui.theme.TextMuted
import com.olvera.mira.ui.theme.TextPrimary

/** Screen 3 of the concept: "Detalle de misión". */
@Composable
fun MissionScreen(
    uiState: MissionUiState,
    onOpenCamera: (Int) -> Unit,
    onOpenLesson: (Int) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val mission = uiState.mission

    Column(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            SunsetHeader(
                emoji = mission?.emoji ?: "📷",
                height = 260.dp,
                cornerRadius = 0.dp
            ) {
                TextButton(onClick = onBack, modifier = Modifier.align(Alignment.TopStart)) {
                    Text("←", style = MaterialTheme.typography.headlineSmall, color = TextPrimary)
                }
            }

            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                when {
                    uiState.isLoading -> Text("Cargando misión...", color = TextMuted)
                    mission == null -> Text("No se encontró la misión.")
                    else -> {
                        Eyebrow("Día ${mission.dayNumber} · ${mission.technique}")
                        Text(mission.title, style = MaterialTheme.typography.headlineSmall)
                        Text(mission.hook, color = TextMuted)
                        Text(mission.instructions)

                        MiraSecondaryButton(
                            text = "▶  Aprende la técnica (1 min)",
                            onClick = { onOpenLesson(mission.dayNumber) }
                        )

                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Charcoal)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text("Tip", style = MaterialTheme.typography.titleSmall, color = Gold)
                                Text(mission.lesson.proTip)
                                Text(
                                    "Tiempo sugerido: ${mission.durationMinutes} min · +${mission.points} pts",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextMuted
                                )
                            }
                        }

                        if (uiState.isCompleted) {
                            Text("✓ Misión completada", style = MaterialTheme.typography.titleMedium, color = Gold)
                            uiState.photoUri?.let { uri ->
                                UriImage(
                                    uri = uri,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(16.dp))
                                )
                            }
                        } else if (!uiState.isUnlocked) {
                            Text(
                                "🔒 Completa el día anterior para desbloquear esta misión.",
                                color = TextMuted
                            )
                        }
                    }
                }
            }
        }

        if (mission != null && uiState.isUnlocked) {
            Box(modifier = Modifier.padding(20.dp)) {
                MiraPrimaryButton(
                    text = if (uiState.isCompleted) "Tomar otra foto" else "¡Listo, voy a tomar mi foto!",
                    onClick = { onOpenCamera(mission.dayNumber) }
                )
            }
        }
    }
}
