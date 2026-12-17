package com.olvera.mira.ui.camera

import android.Manifest
import android.content.pm.PackageManager
import android.content.ContentValues
import android.content.Context
import android.net.Uri
import android.provider.MediaStore
import android.widget.Toast
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.semantics.Role
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.view.CameraController
import androidx.camera.view.LifecycleCameraController
import androidx.camera.view.PreviewView
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.olvera.mira.ui.theme.MiraInk
import com.olvera.mira.ui.theme.MiraLime
import com.olvera.mira.ui.theme.MiraNightBackground
import com.olvera.mira.ui.theme.MiraTextPrimary
import com.olvera.mira.ui.theme.MiraTextSecondary

@Composable
fun CameraScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    onPhotoTaken: (Uri) -> Unit = {}
) {

    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    var hasPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) ==
                    PackageManager.PERMISSION_GRANTED
        )
    }

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted -> hasPermission = granted }

    LaunchedEffect(Unit) {
        if (!hasPermission) launcher.launch(Manifest.permission.CAMERA)
    }

    // CameraX controller: handles binding, tap-to-focus and pinch-to-zoom.
    val controller = remember {
        LifecycleCameraController(context).apply {
            setEnabledUseCases(CameraController.IMAGE_CAPTURE)
        }
    }

    // True while a photo is being saved, so a double tap doesn't save two.
    var isCapturing by remember { mutableStateOf(false) }

    // Rule-of-thirds guide over the preview; the "Guía" chip turns it on and off.
    var showGuide by remember { mutableStateOf(true) }

    // Start the camera when the screen is visible and stop it when we leave.
    LaunchedEffect(lifecycleOwner, hasPermission) {
        if (hasPermission) controller.bindToLifecycle(lifecycleOwner)
    }

    if (hasPermission) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(Color.Black),
            contentAlignment = Alignment.Center
        ) {
            AndroidView(
                factory = { ctx ->
                    PreviewView(ctx).apply {
                        scaleType = PreviewView.ScaleType.FILL_CENTER
                        this.controller = controller
                    }
                },
                modifier = Modifier.fillMaxSize()
            )

            if (showGuide) RuleOfThirdsGuide()

            FilterChip(
                selected = showGuide,
                onClick = { showGuide = !showGuide },
                label = { Text("Guía") },
                colors = FilterChipDefaults.filterChipColors(
                    containerColor = Color.Black.copy(alpha = 0.4f),
                    labelColor = Color.White,
                    selectedContainerColor = MiraLime,
                    selectedLabelColor = MiraInk
                ),
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(12.dp)
            )

            TextButton(
                onClick = onBack,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(8.dp)
            ) {
                Text("✕", color = Color.White, style = MaterialTheme.typography.titleLarge)
            }

            ShutterButton(
                enabled = !isCapturing,
                onClick = {
                    isCapturing = true
                    takePhoto(
                        context = context,
                        controller = controller,
                        onSaved = { uri ->
                            isCapturing = false
                            Toast.makeText(context, "¡Foto guardada!", Toast.LENGTH_SHORT).show()
                            onPhotoTaken(uri)
                        },
                        onError = { message ->
                            isCapturing = false
                            Toast.makeText(
                                context,
                                message ?: "No se pudo tomar la foto.",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    )
                },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 32.dp)
            )
        }
    } else {
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(MiraNightBackground)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
        ) {
            Text(
                text = "Mira necesita la cámara",
                color = MiraTextPrimary,
                style = MaterialTheme.typography.headlineSmall
            )

            Text(
                text = "La usamos para que practiques cada misión con guías de composición.",
                color = MiraTextSecondary
            )

            Button(
                onClick = {
                    launcher.launch(Manifest.permission.CAMERA)
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MiraLime,
                    contentColor = MiraInk
                )
            ) {
                Text("Permitir cámara")
            }

            TextButton(onClick = onBack) {
                Text("Volver", color = MiraTextPrimary)
            }
        }
    }

}

/**
 * Two vertical and two horizontal lines that split the frame into thirds.
 * Placing the subject on a crossing point usually makes a stronger photo.
 */
@Composable
private fun RuleOfThirdsGuide(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.fillMaxSize()) {
        val color = Color.White.copy(alpha = 0.6f)
        val stroke = 1.5f * density
        for (i in 1..2) {
            val x = size.width * i / 3f
            val y = size.height * i / 3f
            drawLine(color, Offset(x, 0f), Offset(x, size.height), stroke)
            drawLine(color, Offset(0f, y), Offset(size.width, y), stroke)
        }
        // Small dots on the four "power points".
        for (i in 1..2) for (j in 1..2) {
            drawCircle(
                color = color,
                radius = 4f * density,
                center = Offset(size.width * i / 3f, size.height * j / 3f)
            )
        }
    }
}

/** Round white shutter, like concept screen 4. */
@Composable
private fun ShutterButton(
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(78.dp)
            .border(4.dp, Color.White, CircleShape)
            .padding(8.dp)
            .clip(CircleShape)
            .background(if (enabled) Color.White else Color.Gray)
            .clickable(
                enabled = enabled,
                onClickLabel = "Tomar foto",
                role = Role.Button,
                onClick = onClick
            )
    )
}

/**
 * Takes a photo and saves it to the gallery in Pictures/Mira.
 * No storage permission is needed on API 29+ (our minSdk).
 */
private fun takePhoto(
    context: Context,
    controller: LifecycleCameraController,
    onSaved: (Uri) -> Unit,
    onError: (String?) -> Unit
) {
    val name = "MIRA_" + SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(Date())
    val values = ContentValues().apply {
        put(MediaStore.MediaColumns.DISPLAY_NAME, name)
        put(MediaStore.MediaColumns.MIME_TYPE, "image/jpeg")
        put(MediaStore.MediaColumns.RELATIVE_PATH, "Pictures/Mira")
    }
    val options = ImageCapture.OutputFileOptions.Builder(
        context.contentResolver,
        MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
        values
    ).build()

    controller.takePicture(
        options,
        ContextCompat.getMainExecutor(context),
        object : ImageCapture.OnImageSavedCallback {
            override fun onImageSaved(output: ImageCapture.OutputFileResults) {
                val uri = output.savedUri
                if (uri != null) onSaved(uri) else onError("La foto no se guardó.")
            }

            override fun onError(exception: ImageCaptureException) {
                onError(exception.message)
            }
        }
    )
}
