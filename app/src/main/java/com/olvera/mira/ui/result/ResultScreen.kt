package com.olvera.mira.ui.result

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.olvera.mira.ui.components.HexBadge
import com.olvera.mira.ui.components.MiraPrimaryButton
import com.olvera.mira.ui.theme.Charcoal
import com.olvera.mira.ui.theme.Gold
import com.olvera.mira.ui.theme.Success
import com.olvera.mira.ui.theme.TextMuted

/** Screen 6 of the concept: "Resultado". */
@Composable
fun ResultScreen(
    uiState: ResultUiState,
    onContinue: (nextDay: Int?) -> Unit,
    modifier: Modifier = Modifier
) {
    val mission = uiState.mission ?: return

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text("¡Misión completada!", style = MaterialTheme.typography.headlineSmall)
            Text("Día ${mission.dayNumber} de ${uiState.totalDays}", color = TextMuted)

            HexBadge(emoji = mission.emoji, modifier = Modifier.padding(vertical = 8.dp))

            Text(mission.badgeName, style = MaterialTheme.typography.titleLarge)
            Text("+${mission.points} puntos", style = MaterialTheme.typography.titleMedium, color = Gold)

            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Charcoal),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    "“${mission.feedback}”",
                    fontStyle = FontStyle.Italic,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(16.dp)
                )
            }

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CheckLine("Tomaste tu foto")
                CheckLine("Aplicaste ${mission.technique.lowercase()}")
                CheckLine("Completaste el día ${mission.dayNumber}")
            }
        }

        val next = uiState.nextDay
        MiraPrimaryButton(
            text = if (next != null) "Continuar al día $next →" else "Ver mi reto completo →",
            onClick = { onContinue(next) }
        )
    }
}

@Composable
private fun CheckLine(text: String) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("✓", color = Success, style = MaterialTheme.typography.titleMedium)
        Text(text)
    }
}
