package com.olvera.mira.ui.review

import android.graphics.ImageDecoder
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import com.olvera.mira.domain.model.Mission
import com.olvera.mira.ui.theme.MiraInk
import com.olvera.mira.ui.theme.MiraLime
import com.olvera.mira.ui.theme.MiraNightBackground
import com.olvera.mira.ui.theme.MiraNightSurface
import com.olvera.mira.ui.theme.MiraTextPrimary
import com.olvera.mira.ui.theme.MiraTextSecondary
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/** Screen 5 of the concept: "Entrega". Shows the photo just taken before sending it. */
@Composable
fun ReviewScreen(
    photoUri: String,
    mission: Mission?,
    onRetake: () -> Unit,
    onSubmit: () -> Unit,
    modifier: Modifier = Modifier,
    isSubmitting: Boolean = false
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MiraNightBackground)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = onRetake) {
                Text("←", color = MiraTextPrimary, style = MaterialTheme.typography.titleLarge)
            }
            Text(
                text = "Tu foto",
                color = MiraTextPrimary,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MiraNightSurface)
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    PhotoFromUri(
                        uri = photoUri,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                    )
                    TextButton(onClick = onRetake) {
                        Text("↻  Volver a intentar", color = MiraTextPrimary)
                    }
                }
            }

            // Remind the user what the photo was supposed to achieve.
            mission?.let {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MiraLime.copy(alpha = 0.12f)
                    ),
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
                            text = it.photoObjective,
                            color = MiraTextPrimary,
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Text(
                            text = "¿Lo lograste? Si no, intenta otra toma. Así se aprende.",
                            color = MiraTextSecondary,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }

        Button(
            onClick = onSubmit,
            enabled = !isSubmitting,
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
            Text(if (isSubmitting) "Guardando..." else "Enviar mi foto", fontWeight = FontWeight.SemiBold)
        }
    }
}

/**
 * Loads a photo from a content Uri off the main thread, shrunk so its longest
 * side is at most 1600 px, which keeps big camera photos from using too much memory.
 */
@Composable
internal fun PhotoFromUri(uri: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val bitmap by produceState<ImageBitmap?>(initialValue = null, uri) {
        value = withContext(Dispatchers.IO) {
            runCatching {
                val source = ImageDecoder.createSource(context.contentResolver, uri.toUri())
                ImageDecoder.decodeBitmap(source) { decoder, info, _ ->
                    var sample = 1
                    while (maxOf(info.size.width, info.size.height) / sample > 1600) sample *= 2
                    decoder.setTargetSampleSize(sample)
                }.asImageBitmap()
            }.getOrNull()
        }
    }

    val image = bitmap
    if (image != null) {
        Image(
            bitmap = image,
            contentDescription = "Tu foto",
            contentScale = ContentScale.FillWidth,
            modifier = modifier
        )
    } else {
        Box(modifier = modifier.height(240.dp), contentAlignment = Alignment.Center) {
            Text("Cargando foto...", color = MiraTextSecondary)
        }
    }
}
