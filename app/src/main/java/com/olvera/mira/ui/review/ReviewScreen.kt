package com.olvera.mira.ui.review

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.olvera.mira.ui.components.MiraPrimaryButton
import com.olvera.mira.ui.components.UriImage
import com.olvera.mira.ui.theme.Charcoal
import com.olvera.mira.ui.theme.Gold
import com.olvera.mira.ui.theme.OnCream
import com.olvera.mira.ui.theme.TextMuted
import com.olvera.mira.ui.theme.TextPrimary

/** Screen 5 of the concept: "Entrega". */
@Composable
fun ReviewScreen(
    uiState: ReviewUiState,
    onToggleCheck: (Int) -> Unit,
    onSubmit: () -> Unit,
    onRetake: () -> Unit,
    onSubmitted: () -> Unit,
    modifier: Modifier = Modifier
) {
    LaunchedEffect(uiState.isSaved) {
        if (uiState.isSaved) onSubmitted()
    }

    Column(modifier = modifier.fillMaxSize()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = onRetake) {
                Text("‹", style = MaterialTheme.typography.headlineSmall, color = TextPrimary)
            }
            Text("Tu foto", style = MaterialTheme.typography.titleMedium)
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Charcoal)
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    UriImage(
                        uri = uiState.photoUri,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                    )
                    TextButton(onClick = onRetake) {
                        Text("↻  Volver a intentar", color = TextPrimary)
                    }
                }
            }

            val mission = uiState.mission
            if (mission != null) {
                Text("Revisa tu foto", style = MaterialTheme.typography.titleMedium)
                Text(
                    "¿Aplicaste ${mission.technique.lowercase()}? Marca lo que cumple tu foto.",
                    color = TextMuted
                )
                mission.selfCheck.forEachIndexed { index, item ->
                    val checked = index in uiState.checkedItems
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .toggleable(
                                value = checked,
                                onValueChange = { onToggleCheck(index) },
                                role = Role.Checkbox
                            ),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = checked,
                            onCheckedChange = null,
                            colors = CheckboxDefaults.colors(
                                checkedColor = Gold,
                                checkmarkColor = OnCream
                            )
                        )
                        Text(item, modifier = Modifier.padding(start = 12.dp))
                    }
                }
                if (!uiState.allChecked) {
                    Text(
                        "Si algo no se cumple, intenta otra toma. Así se aprende.",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextMuted
                    )
                }
            }
        }

        Box(modifier = Modifier.padding(20.dp)) {
            MiraPrimaryButton(
                text = if (uiState.isSaving) "Enviando..." else "Enviar mi foto",
                onClick = onSubmit,
                enabled = !uiState.isSaving
            )
        }
    }
}
