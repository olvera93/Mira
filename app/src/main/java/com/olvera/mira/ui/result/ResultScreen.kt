package com.olvera.mira.ui.result

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.olvera.mira.domain.model.Mission
import com.olvera.mira.ui.review.PhotoFromUri
import com.olvera.mira.ui.theme.MiraInk
import com.olvera.mira.ui.theme.MiraLime
import com.olvera.mira.ui.theme.MiraNightBackground
import com.olvera.mira.ui.theme.MiraNightCard
import com.olvera.mira.ui.theme.MiraNightSurface
import com.olvera.mira.ui.theme.MiraTextPrimary
import com.olvera.mira.ui.theme.MiraTextSecondary

/** Screen 6 of the concept: "Resultado". Shown right after the photo is sent. */
@Composable
fun ResultScreen(
    day: Int,
    photoUri: String,
    mission: Mission?,
    completedDays: Int,
    totalDays: Int,
    onContinue: () -> Unit,
    modifier: Modifier = Modifier
) {
    val safeTotal = totalDays.coerceAtLeast(1)
    val safeCompleted = completedDays.coerceIn(0, safeTotal)
    val isChallengeCompleted = safeCompleted == safeTotal

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MiraNightBackground)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "DÍA $day COMPLETADO",
                color = MiraLime,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.8.sp
            )

            Text(
                text = if (isChallengeCompleted) {
                    "¡Completaste el reto!"
                } else {
                    "¡Bien hecho!"
                },
                color = MiraTextPrimary,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            if (photoUri.isNotEmpty()) {
                PhotoFromUri(
                    uri = photoUri,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                )
            }

            mission?.let {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MiraNightSurface),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "HOY PRACTICASTE",
                            color = MiraTextSecondary,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = it.technique,
                            color = MiraTextPrimary,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MiraNightSurface),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "$safeCompleted de $safeTotal días completados",
                        color = MiraTextPrimary,
                        style = MaterialTheme.typography.bodyLarge
                    )
                    LinearProgressIndicator(
                        progress = { safeCompleted / safeTotal.toFloat() },
                        color = MiraLime,
                        trackColor = MiraNightCard,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp))
                    )
                    Text(
                        text = if (isChallengeCompleted) {
                            "Ya miras tu ciudad con otros ojos."
                        } else {
                            "Mañana te espera el día ${day + 1}."
                        },
                        color = MiraTextSecondary,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }

        Button(
            onClick = onContinue,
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
            Text("Volver a Inicio", fontWeight = FontWeight.SemiBold)
        }
    }
}
