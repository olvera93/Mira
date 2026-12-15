package com.olvera.mira.ui.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.olvera.mira.ui.theme.MiraNightSurface
import com.olvera.mira.ui.theme.MiraTextPrimary
import com.olvera.mira.ui.theme.MiraTextSecondary

@Composable
fun HomeHeader(
    userName: String,
    onProfileClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    val displayName = userName.ifBlank { "explorador" }
    val avatarInitial = userName.firstOrNull()?.uppercase() ?: "U"

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = "Hola, $displayName \uD83D\uDC4B",
                style = MaterialTheme.typography.titleLarge,
                color = MiraTextPrimary,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Tu ciudad, nuevas historias.",
                style = MaterialTheme.typography.bodyMedium,
                color = MiraTextSecondary
            )
        }

        Box(
            modifier = Modifier
                .size(46.dp)
                .clip(CircleShape)
                .background(MiraNightSurface)
                .clickable(
                    role = Role.Button,
                    onClick = onProfileClick
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = avatarInitial,
                color = MiraTextPrimary,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }

}