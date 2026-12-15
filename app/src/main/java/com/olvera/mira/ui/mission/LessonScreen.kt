package com.olvera.mira.ui.mission

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.olvera.mira.ui.components.Eyebrow
import com.olvera.mira.ui.components.MiraPrimaryButton
import com.olvera.mira.R
import com.olvera.mira.ui.theme.Gold
import com.olvera.mira.ui.theme.Ink
import com.olvera.mira.ui.theme.Graphite
import com.olvera.mira.ui.theme.TextMuted
import com.olvera.mira.ui.theme.TextPrimary

/** Screen 11 of the concept: "Aprendizaje" (technique of the day). */
@Composable
fun LessonScreen(
    uiState: MissionUiState,
    onBack: () -> Unit,
    onUnderstood: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val mission = uiState.mission ?: return
    val lesson = mission.lesson

    Column(modifier = modifier.fillMaxSize().background(Ink)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = onBack) {
                Text("←", style = MaterialTheme.typography.headlineSmall, color = TextPrimary)
            }
            Text("Técnica del día", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.onboarding_city),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(24.dp))
            )
            Eyebrow(mission.technique)
            Text(lesson.title, style = MaterialTheme.typography.headlineSmall)
            Text("⏱ 1 min · Tutorial rápido", style = MaterialTheme.typography.bodySmall, color = TextMuted)
            Text(mission.techniqueExplanation)

            lesson.keyPoints.forEachIndexed { index, point ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(Graphite)
                            .border(1.dp, Gold, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("${index + 1}", fontWeight = FontWeight.Bold)
                    }
                    Text(point, modifier = Modifier.weight(1f))
                }
            }

            Text("💡 ${lesson.proTip}", color = TextMuted)
        }

        Box(modifier = Modifier.padding(20.dp)) {
            MiraPrimaryButton(
                text = "Entendido, ¡vamos!",
                onClick = { onUnderstood(mission.dayNumber) },
                enabled = uiState.isUnlocked
            )
        }
    }
}
