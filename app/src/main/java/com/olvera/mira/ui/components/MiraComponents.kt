package com.olvera.mira.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.olvera.mira.ui.theme.Amber
import com.olvera.mira.ui.theme.Charcoal
import com.olvera.mira.ui.theme.Cream
import com.olvera.mira.ui.theme.Gold
import com.olvera.mira.ui.theme.GoldDeep
import com.olvera.mira.ui.theme.Graphite
import com.olvera.mira.ui.theme.Ink
import com.olvera.mira.ui.theme.OnCream
import com.olvera.mira.ui.theme.Smoke
import com.olvera.mira.ui.theme.TextPrimary
import kotlin.math.cos
import kotlin.math.sin

/** Cream pill used for the main call to action on every screen. */
@Composable
fun MiraPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(
            containerColor = Cream,
            contentColor = OnCream,
            disabledContainerColor = Smoke,
            disabledContentColor = Color.Gray
        ),
        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 14.dp),
        modifier = modifier.fillMaxWidth().heightIn(min = 52.dp)
    ) {
        Text(text, fontWeight = FontWeight.SemiBold)
    }
}

/** Dark pill for secondary actions. */
@Composable
fun MiraSecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        onClick = onClick,
        shape = CircleShape,
        border = BorderStroke(1.dp, Smoke),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = Graphite,
            contentColor = TextPrimary
        ),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
        modifier = modifier
    ) {
        Text(text, fontWeight = FontWeight.Medium)
    }
}

/**
 * Warm gradient panel standing in for mission photography until real
 * imagery is added. Shows a large emoji as the visual anchor.
 */
@Composable
fun SunsetHeader(
    emoji: String,
    modifier: Modifier = Modifier,
    height: Dp = 220.dp,
    cornerRadius: Dp = 24.dp,
    content: @Composable BoxScope.() -> Unit = {}
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = height)
            .clip(RoundedCornerShape(cornerRadius))
            .background(
                Brush.verticalGradient(
                    0f to Color(0xFF3A2A1A),
                    0.55f to Color(0xFF7A4B1E),
                    1f to Ink
                )
            )
    ) {
        Text(
            text = emoji,
            fontSize = 72.sp,
            modifier = Modifier.align(Alignment.Center)
        )
        content()
    }
}

/** Gold label in small caps, e.g. "DÍA 1 · TÉCNICA". */
@Composable
fun Eyebrow(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text.uppercase(),
        style = MaterialTheme.typography.labelSmall,
        color = Gold,
        modifier = modifier
    )
}

/** Hexagonal gold badge awarded when a mission is completed. */
@Composable
fun HexBadge(emoji: String, modifier: Modifier = Modifier, size: Dp = 140.dp) {
    Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.size(size)) {
            val radius = this.size.minDimension / 2f
            val center = Offset(this.size.width / 2f, this.size.height / 2f)
            fun hexagon(r: Float) = Path().apply {
                for (i in 0 until 6) {
                    val angle = Math.toRadians(60.0 * i - 90.0)
                    val point = Offset(
                        center.x + r * cos(angle).toFloat(),
                        center.y + r * sin(angle).toFloat()
                    )
                    if (i == 0) moveTo(point.x, point.y) else lineTo(point.x, point.y)
                }
                close()
            }
            drawPath(
                hexagon(radius),
                Brush.verticalGradient(listOf(Gold, GoldDeep, Amber))
            )
            drawPath(
                hexagon(radius * 0.82f),
                Charcoal.copy(alpha = 0.35f)
            )
            drawPath(
                hexagon(radius * 0.82f),
                Gold,
                style = Stroke(width = 3.dp.toPx())
            )
        }
        Text(emoji, fontSize = (size.value * 0.35f).sp)
    }
}
