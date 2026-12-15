package com.olvera.mira.ui.mission.detail

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.olvera.mira.domain.model.Mission
import com.olvera.mira.ui.theme.MiraInk
import com.olvera.mira.ui.theme.MiraLime
import com.olvera.mira.ui.theme.MiraNightBackground
import com.olvera.mira.ui.theme.MiraNightBorder
import com.olvera.mira.ui.theme.MiraNightSurface
import com.olvera.mira.ui.theme.MiraTextPrimary
import com.olvera.mira.ui.theme.MiraTextSecondary

@Composable
fun MissionDetailScreen(
    mission: Mission,
    imageRes: Int,
    onBack: () -> Unit,
    onStartCapture: () -> Unit,
    modifier: Modifier = Modifier,
    onLearnTechnique: (() -> Unit)? = null,
    isUnlocked: Boolean = true
) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MiraNightBackground)
    ) {

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
        ) {

            Box {
                Image(
                    painter = painterResource(imageRes),
                    contentDescription = mission.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(260.dp)
                )

                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp)
                        .background(
                            Color.Black.copy(alpha = 0.55f),
                            RoundedCornerShape(50.dp)
                        )
                ) {
                    Text(
                        text = "←",
                        color = Color.White,
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            }

            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {

                Text(
                    text = "DÍA ${mission.dayNumber} · TÉCNICA",
                    color = MiraLime,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = mission.title,
                    color = MiraTextPrimary,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = mission.hook,
                    color = MiraTextSecondary,
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = mission.instructions,
                    color = MiraTextPrimary,
                    style = MaterialTheme.typography.bodyLarge
                )

                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MiraNightSurface
                    ),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {

                        Text(
                            text = "TÉCNICA FOTOGRÁFICA",
                            color = MiraLime,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = mission.technique,
                            color = MiraTextPrimary,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text(
                            text = mission.techniqueExplanation,
                            color = MiraTextSecondary,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }

                if (mission.practiceSteps.isNotEmpty()) {
                    Text(
                        text = "PRÁCTICA",
                        color = MiraLime,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        mission.practiceSteps.forEachIndexed { index, step ->
                            PracticeStep(number = index + 1, text = step)
                        }
                    }
                }

                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MiraLime.copy(alpha = 0.12f)
                    ),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "OBJETIVO DE TU FOTO",
                            color = MiraLime,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = mission.photoObjective,
                            color = MiraTextPrimary,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }

                if (onLearnTechnique != null) {
                    OutlinedButton(
                        onClick = onLearnTechnique,
                        shape = RoundedCornerShape(50.dp),
                        border = BorderStroke(1.dp, MiraNightBorder),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = MiraNightSurface,
                            contentColor = MiraTextPrimary
                        )
                    ) {
                        Text("▶  Aprende la técnica (1 min)")
                    }
                }

                Text(
                    text = "Tiempo estimado: ${mission.durationMinutes} minutos",
                    color = MiraTextSecondary,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        if (!isUnlocked) {
            Text(
                text = "🔒 Completa el día anterior para desbloquear esta misión.",
                color = MiraTextSecondary,
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
            )
        } else Button(
            onClick = onStartCapture,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp)
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MiraLime,
                contentColor = MiraInk
            )
        ) {
            Text(
                text = "¡Listo, voy a tomar mi foto!",
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun PracticeStep(
    number: Int,
    text: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top
    ) {
        Box(
            modifier = Modifier
                .size(28.dp)
                .background(MiraNightSurface, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = number.toString(),
                color = MiraLime,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold
            )
        }

        Text(
            text = text,
            color = MiraTextPrimary,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.weight(1f)
        )
    }
}