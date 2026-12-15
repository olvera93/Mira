package com.olvera.mira.ui.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.olvera.mira.ui.theme.MiraInk
import com.olvera.mira.ui.theme.MiraLime
import com.olvera.mira.ui.theme.MiraNightCard
import com.olvera.mira.ui.theme.MiraNightSurface
import com.olvera.mira.ui.theme.MiraTextPrimary
import com.olvera.mira.ui.theme.MiraTextSecondary

@Composable
fun WeeklyProgress(
    completedDays: Int,
    totalDays: Int,
    modifier: Modifier = Modifier
) {

    val safeTotal = totalDays.coerceAtLeast(1)
    val safeCompleted = completedDays.coerceIn(0, safeTotal)

    val currentDay = (safeCompleted + 1).coerceAtMost(safeTotal)

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MiraNightSurface
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "TU RETO DE $safeTotal DÍAS",
                    color = MiraTextPrimary,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 0.8.sp
                )

                Text(
                    text = if (safeCompleted == safeTotal) {
                        "COMPLETADO"
                    } else {
                        "DÍA $currentDay"
                    },
                    color = MiraLime,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold
                )
            }

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {

                for (day in 1..safeTotal) {

                    val isCompleted = day <= safeCompleted
                    val isCurrent = day == currentDay

                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {

                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .background(
                                    color = if (isCompleted || isCurrent) {
                                        MiraLime
                                    } else {
                                        MiraNightCard
                                    },
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {

                            Text(
                                text = if (isCompleted) {
                                    "✓"
                                } else {
                                    day.toString()
                                },
                                color = if (isCompleted || isCurrent) {
                                    MiraInk
                                } else {
                                    MiraTextSecondary
                                },
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.labelMedium
                            )
                        }

                        Text(
                            text = "Día $day",
                            color = if (isCurrent || isCompleted) {
                                MiraTextPrimary
                            } else {
                                MiraTextSecondary
                            },
                            fontSize = 9.sp
                        )
                    }
                }
            }

            Text(
                text = "$safeCompleted de $safeTotal misiones completadas",
                color = MiraTextSecondary,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}