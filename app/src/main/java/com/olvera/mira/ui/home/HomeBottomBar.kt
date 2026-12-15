package com.olvera.mira.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.olvera.mira.ui.theme.MiraInk
import com.olvera.mira.ui.theme.MiraLime
import com.olvera.mira.ui.theme.MiraNightBackground
import com.olvera.mira.ui.theme.MiraTextSecondary

@Composable
fun HomeBottomBar(
    selectedDestination: HomeDestination,
    onDestinationSelected: (HomeDestination) -> Unit,
    onCameraClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(MiraNightBackground)
            .padding(horizontal = 8.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {

        NavigationItem(
            icon = Icons.Outlined.Home,
            label = "Inicio",
            selected = selectedDestination == HomeDestination.HOME,
            onClick = {
                onDestinationSelected(HomeDestination.HOME)
            },
            modifier = Modifier.weight(1f)
        )

        NavigationItem(
            icon = Icons.Outlined.Explore,
            label = "Explorar",
            selected = selectedDestination == HomeDestination.EXPLORE,
            onClick = {
                onDestinationSelected(HomeDestination.EXPLORE)
            },
            modifier = Modifier.weight(1f)
        )

        Box(
            modifier = Modifier.weight(1f),
            contentAlignment = Alignment.Center
        ) {

            IconButton(
                onClick = onCameraClick,
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
                    .background(MiraLime)
            ) {
                Icon(
                    imageVector = Icons.Filled.PhotoCamera,
                    contentDescription = "Abrir cámara",
                    tint = MiraInk,
                    modifier = Modifier.size(25.dp)
                )
            }
        }

        NavigationItem(
            icon = Icons.Outlined.FavoriteBorder,
            label = "Retos",
            selected = selectedDestination == HomeDestination.CHALLENGES,
            onClick = {
                onDestinationSelected(HomeDestination.CHALLENGES)
            },
            modifier = Modifier.weight(1f)
        )

        NavigationItem(
            icon = Icons.Outlined.PersonOutline,
            label = "Perfil",
            selected = selectedDestination == HomeDestination.PROFILE,
            onClick = {
                onDestinationSelected(HomeDestination.PROFILE)
            },
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun NavigationItem(
    icon: ImageVector,
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    val contentColor = if (selected) {
        MiraLime
    } else {
        MiraTextSecondary
    }

    Column(
        modifier = modifier
            .clip(CircleShape)
            .clickable(onClick = onClick)
            .padding(vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {

        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = contentColor,
            modifier = Modifier.size(22.dp)
        )

        Text(
            text = label,
            color = contentColor,
            fontSize = 10.sp,
            fontWeight = if (selected) {
                FontWeight.SemiBold
            } else {
                FontWeight.Normal
            }
        )
    }
}