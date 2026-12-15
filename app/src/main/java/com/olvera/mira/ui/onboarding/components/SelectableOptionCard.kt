package com.olvera.mira.ui.onboarding.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.border
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.olvera.mira.ui.theme.MiraCream
import com.olvera.mira.ui.theme.MiraHeroEnd
import com.olvera.mira.ui.theme.MiraInk
import com.olvera.mira.ui.theme.MiraLime
import com.olvera.mira.ui.theme.MiraMuted

@Composable
fun SelectableOptionCard(
    title: String,
    description: String,
    selected: Boolean,
    onClick: () -> Unit,
    imageRes: Int? = null,
    modifier: Modifier = Modifier
) {
    val backgroundColor =
        if (selected) MiraLime.copy(alpha = 0.20f)
        else MiraCream

    val borderColor =
        if (selected) MiraHeroEnd
        else MiraMuted.copy(alpha = 0.25f)

    val hasImage = imageRes != null

    Card(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(150.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = backgroundColor
        ),
        border = BorderStroke(
            width = if (selected) 2.dp else 1.dp,
            color = borderColor
        )
    ) {
        Box(modifier = Modifier.fillMaxSize()) {

            // 1. Fotografía de fondo
            if (imageRes != null) {
                Image(
                    painter = painterResource(imageRes),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.matchParentSize()
                )

                // 2. Degradado oscuro para mejorar la lectura
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color.Black.copy(alpha = 0.80f)
                                )
                            )
                        )
                )
            }

            // 3. Título y descripción
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = title,
                    color = if (hasImage) Color.White else MiraInk,
                    fontWeight = FontWeight.SemiBold,
                    style = MaterialTheme
                        .typography.titleSmall
                )

                Text(
                    text = description,
                    color = if (hasImage) {
                        Color.White.copy(alpha = 0.90f)
                    } else {
                        MiraMuted
                    },
                    style = MaterialTheme
                        .typography.bodySmall
                )
            }

            // 4. Indicador de selección
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(10.dp)
                    .size(26.dp)
                    .background(
                        color = if (selected) {
                            MiraLime
                        } else {
                            Color.Black.copy(alpha = 0.30f)
                        },
                        shape = CircleShape
                    )
                    .then(
                        if (selected) {
                            Modifier
                        } else {
                            Modifier.border(
                                width = 1.dp,
                                color = Color.White.copy(alpha = 0.90f),
                                shape = CircleShape
                            )
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (selected) {
                    Text(
                        text = "✓",
                        color = MiraInk,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}