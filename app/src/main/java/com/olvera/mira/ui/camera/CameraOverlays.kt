package com.olvera.mira.ui.camera

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.LocalContext
import com.olvera.mira.domain.model.CameraOverlay
import kotlin.math.abs
import kotlin.math.atan2

/** Degrees of tilt within which the horizon is considered level. */
const val LEVEL_TOLERANCE_DEGREES = 1.5f

private val GuideColor = Color.White.copy(alpha = 0.6f)
private val LevelOk = Color(0xFF4CAF50)
private val LevelOff = Color(0xFFFFC107)

@Composable
fun CompositionGuide(overlay: CameraOverlay, modifier: Modifier = Modifier) {
    if (overlay == CameraOverlay.NONE) return
    Canvas(modifier = modifier.fillMaxSize()) {
        val stroke = 1.5f * density
        when (overlay) {
            CameraOverlay.RULE_OF_THIRDS -> {
                for (i in 1..2) {
                    val x = size.width * i / 3f
                    val y = size.height * i / 3f
                    drawLine(GuideColor, Offset(x, 0f), Offset(x, size.height), stroke)
                    drawLine(GuideColor, Offset(0f, y), Offset(size.width, y), stroke)
                }
                for (i in 1..2) for (j in 1..2) {
                    drawCircle(
                        GuideColor,
                        radius = 4f * density,
                        center = Offset(size.width * i / 3f, size.height * j / 3f)
                    )
                }
            }

            CameraOverlay.SYMMETRY -> {
                val cx = size.width / 2f
                val cy = size.height / 2f
                drawLine(GuideColor, Offset(cx, 0f), Offset(cx, size.height), stroke)
                drawLine(GuideColor, Offset(0f, cy), Offset(size.width, cy), stroke)
            }

            CameraOverlay.NONE -> Unit
        }
    }
}

/** Horizon line that rotates with the phone and turns green when level. */
@Composable
fun LevelIndicator(tiltDegrees: Float, modifier: Modifier = Modifier) {
    val isLevel = abs(tiltDegrees) <= LEVEL_TOLERANCE_DEGREES
    Canvas(modifier = modifier.fillMaxSize()) {
        val center = Offset(size.width / 2f, size.height / 2f)
        val halfLength = size.width * 0.25f
        val color = if (isLevel) LevelOk else LevelOff
        rotate(degrees = -tiltDegrees, pivot = center) {
            drawLine(
                color,
                Offset(center.x - halfLength, center.y),
                Offset(center.x + halfLength, center.y),
                strokeWidth = 3f * density
            )
        }
        drawCircle(color, radius = 5f * density, center = center)
    }
}

/**
 * Roll of the phone in degrees relative to gravity, for portrait or landscape holds.
 * 0 means level; positive means rotated clockwise.
 */
fun tiltFromGravity(x: Float, y: Float): Float {
    val angle = Math.toDegrees(atan2(x.toDouble(), y.toDouble())).toFloat()
    // Snap to the closest orientation (portrait or either landscape) and report deviation.
    val snapped = Math.round(angle / 90f) * 90f
    return angle - snapped
}

@Composable
fun rememberDeviceTilt(): Float {
    val context = LocalContext.current
    var tilt by remember { mutableFloatStateOf(0f) }
    DisposableEffect(context) {
        val manager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
        val sensor = manager.getDefaultSensor(Sensor.TYPE_GRAVITY)
            ?: manager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent) {
                val raw = tiltFromGravity(event.values[0], event.values[1])
                tilt = tilt + 0.2f * (raw - tilt) // light smoothing
            }

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit
        }
        if (sensor != null) {
            manager.registerListener(listener, sensor, SensorManager.SENSOR_DELAY_UI)
        }
        onDispose { manager.unregisterListener(listener) }
    }
    return tilt
}
