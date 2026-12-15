package com.olvera.mira.ui.placeholder

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.olvera.mira.ui.home.HomeDestination
import com.olvera.mira.ui.theme.MiraTextPrimary
import com.olvera.mira.ui.theme.TextMuted

/** Placeholder for tabs planned in later milestones (Explorar, Retos, Perfil). */
@Composable
fun ComingSoonScreen(destination: HomeDestination, modifier: Modifier = Modifier) {
    when (destination) {
        HomeDestination.EXPLORE -> ComingSoonScreen(
            emoji = "🗺️",
            title = "Explorar",
            description = "Un mapa con misiones fotográficas cerca de ti.",
            modifier = modifier
        )
        HomeDestination.CHALLENGES -> ComingSoonScreen(
            emoji = "🤝",
            title = "Retos",
            description = "Invita a tus amigos y comparen sus fotos de cada día.",
            modifier = modifier
        )
        HomeDestination.PROFILE -> ComingSoonScreen(
            emoji = "👤",
            title = "Perfil",
            description = "Tus habilidades, insignias y fotos favoritas.",
            modifier = modifier
        )
        HomeDestination.HOME -> Unit
    }
}

@Composable
fun ComingSoonScreen(
    emoji: String,
    title: String,
    description: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically)
    ) {
        Text(emoji, fontSize = 56.sp)
        Text(title, style = MaterialTheme.typography.headlineSmall, color = MiraTextPrimary)
        Text(description, color = TextMuted, textAlign = TextAlign.Center)
        Text("Próximamente", style = MaterialTheme.typography.labelLarge, color = TextMuted)
    }
}
