package com.olvera.mira.ui.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.olvera.mira.ui.components.Eyebrow
import com.olvera.mira.ui.components.SunsetHeader
import com.olvera.mira.ui.components.UriImage
import com.olvera.mira.ui.theme.Charcoal
import com.olvera.mira.ui.theme.Cream
import com.olvera.mira.ui.theme.Gold
import com.olvera.mira.ui.theme.Graphite
import com.olvera.mira.ui.theme.OnCream
import com.olvera.mira.ui.theme.Smoke
import com.olvera.mira.ui.theme.TextMuted

/** Screen 2 of the concept: "Inicio". */
@Composable
fun HomeScreen(
    uiState: HomeUiState,
    onOpenMission: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            Column {
                Text("Hola 👋", style = MaterialTheme.typography.headlineMedium)
                Text("Tu ciudad, nuevas historias.", color = TextMuted)
            }
        }

        item {
            DayTracker(days = uiState.days, onOpenDay = onOpenMission)
        }

        item {
            val mission = uiState.dailyMission
            when {
                uiState.isLoading -> Text("Preparando tu misión...", color = TextMuted)
                uiState.errorMessage != null -> Text(
                    uiState.errorMessage,
                    color = MaterialTheme.colorScheme.error
                )
                uiState.isChallengeComplete -> SunsetHeader(emoji = "🏆", height = 200.dp) {
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(20.dp)
                    ) {
                        Eyebrow("Reto completado")
                        Text(uiState.challengeTitle, style = MaterialTheme.typography.titleLarge)
                        Text("Repasa tus fotos tocando cualquier día.")
                    }
                }
                mission != null -> SunsetHeader(emoji = mission.emoji, height = 260.dp) {
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Eyebrow("Día ${mission.dayNumber} · ${mission.technique}")
                        Text(mission.title, style = MaterialTheme.typography.headlineSmall)
                        Text(mission.hook, style = MaterialTheme.typography.bodyMedium)
                        Button(
                            onClick = { onOpenMission(mission.dayNumber) },
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Cream,
                                contentColor = OnCream
                            )
                        ) {
                            Text("Ver misión →", fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }
        }

        item {
            StatsRow(uiState)
        }

        if (uiState.badges.isNotEmpty()) {
            item { SectionTitle("Tus insignias") }
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(uiState.badges) { badge ->
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.width(84.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .clip(CircleShape)
                                    .background(Graphite)
                                    .border(1.dp, Gold, CircleShape),
                                contentAlignment = Alignment.Center
                            ) { Text(badge.emoji, style = MaterialTheme.typography.titleLarge) }
                            Text(
                                badge.name,
                                style = MaterialTheme.typography.labelSmall,
                                color = TextMuted,
                                maxLines = 2
                            )
                        }
                    }
                }
            }
        }

        if (uiState.photoUris.isNotEmpty()) {
            item { SectionTitle("Tus fotos") }
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(uiState.photoUris) { uri ->
                        UriImage(
                            uri = uri,
                            modifier = Modifier
                                .size(width = 110.dp, height = 140.dp)
                                .clip(RoundedCornerShape(14.dp))
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DayTracker(days: List<DayItem>, onOpenDay: (Int) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        days.forEach { day ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable(enabled = day.isUnlocked) { onOpenDay(day.dayNumber) }
            ) {
                val (container, content, border) = when {
                    day.isCompleted -> Triple(Gold, OnCream, null)
                    day.isCurrent -> Triple(Gold, OnCream, null)
                    day.isUnlocked -> Triple(Graphite, Cream, BorderStroke(1.dp, Gold))
                    else -> Triple(Graphite, TextMuted, null)
                }
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(container)
                        .then(if (border != null) Modifier.border(border, CircleShape) else Modifier),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        if (day.isCompleted) "✓" else "${day.dayNumber}",
                        color = content,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    "Día ${day.dayNumber}",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (day.isCurrent) Gold else TextMuted
                )
            }
        }
    }
}

@Composable
private fun StatsRow(uiState: HomeUiState) {
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        StatCard("${uiState.completedDays}/${uiState.totalDays}", "Días", Modifier.weight(1f))
        StatCard("${uiState.points}", "Puntos", Modifier.weight(1f))
        StatCard("${uiState.badges.size}", "Insignias", Modifier.weight(1f))
    }
}

@Composable
private fun StatCard(value: String, label: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Charcoal),
        border = BorderStroke(1.dp, Smoke)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(value, style = MaterialTheme.typography.titleLarge)
            Text(label, style = MaterialTheme.typography.labelMedium, color = TextMuted)
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(text, style = MaterialTheme.typography.titleMedium)
}
