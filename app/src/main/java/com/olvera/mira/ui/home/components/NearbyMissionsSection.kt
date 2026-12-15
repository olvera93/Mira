package com.olvera.mira.ui.home.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.olvera.mira.ui.home.NearbyMissionUiModel
import com.olvera.mira.ui.theme.MiraLime
import com.olvera.mira.ui.theme.MiraNightSurface
import com.olvera.mira.ui.theme.MiraTextPrimary

@Composable
fun NearbyMissionsSection(
    mission: List<NearbyMissionUiModel>,
    onMissionClick: (String) -> Unit,
    onSeeAllClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Misiones cerca de ti",
                color = MiraTextPrimary,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleMedium
            )

            TextButton(onClick = onSeeAllClick) {
                Text(
                    text = "Ver todas",
                    color = MiraLime
                )
            }
        }

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(end = 4.dp)
        ) {

            items(
                items = mission,
                key = { it.id }
            ) { mission ->

                Card(
                    onClick = {
                        onMissionClick(mission.id)
                    },
                    modifier = Modifier.width(190.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        contentColor = MiraNightSurface
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(9.dp)
                    ) {

                        Image(
                            painter = painterResource(mission.imageRes),
                            contentDescription = mission.title,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(112.dp)
                                .clip(RoundedCornerShape(12.dp))
                        )

                        Text(
                            text = mission.title,
                            color = MiraTextPrimary,
                            fontWeight = FontWeight.SemiBold,
                            style = MaterialTheme.typography.titleSmall
                        )

                        Text(
                            text = "${mission.distance} · ${mission.difficulty}",
                            color = MiraTextPrimary,
                            style = MaterialTheme.typography.bodySmall
                        )

                        Text(
                            text = mission.category.uppercase(),
                            color = MiraLime,
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                }
            }
        }
    }
}