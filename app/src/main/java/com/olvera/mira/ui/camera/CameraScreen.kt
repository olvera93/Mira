package com.olvera.mira.ui.camera

import android.Manifest
import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.MediaStore
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.view.CameraController
import androidx.camera.view.LifecycleCameraController
import androidx.camera.view.PreviewView
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.material3.TextButton
import com.olvera.mira.ui.components.Eyebrow
import com.olvera.mira.ui.components.MiraPrimaryButton
import com.olvera.mira.ui.components.MiraSecondaryButton
import com.olvera.mira.ui.theme.Gold
import com.olvera.mira.ui.theme.Graphite
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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
import com.olvera.mira.domain.model.CameraOverlay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun CameraScreen(
    uiState: CameraUiState,
    onToggleGrid: () -> Unit,
    onToggleLevel: () -> Unit,
    onCaptureStarted: () -> Unit,
    onCaptureFailed: (String?) -> Unit,
    onPhotoSaved: (Uri) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var hasPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) ==
                PackageManager.PERMISSION_GRANTED
        )
    }
    var permissionAsked by remember { mutableStateOf(false) }
    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasPermission = granted
        permissionAsked = true
    }

    LaunchedEffect(Unit) {
        if (!hasPermission) launcher.launch(Manifest.permission.CAMERA)
    }

    if (!hasPermission) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
        ) {
            Text("Mira necesita la cámara", style = MaterialTheme.typography.headlineSmall)
            Text(
                "Usamos la cámara para mostrarte guías de composición mientras practicas. " +
                    "Tus fotos se guardan en tu galería, en la carpeta Mira."
            )
            if (permissionAsked) {
                MiraPrimaryButton(
                    text = "Permitir cámara",
                    onClick = { launcher.launch(Manifest.permission.CAMERA) }
                )
            }
            MiraSecondaryButton(text = "Volver", onClick = onBack)
        }
        return
    }

    CameraContent(
        uiState = uiState,
        onToggleGrid = onToggleGrid,
        onToggleLevel = onToggleLevel,
        onCaptureStarted = onCaptureStarted,
        onCaptureFailed = onCaptureFailed,
        onPhotoSaved = onPhotoSaved,
        onBack = onBack,
        modifier = modifier
    )
}

@Composable
private fun CameraContent(
    uiState: CameraUiState,
    onToggleGrid: () -> Unit,
    onToggleLevel: () -> Unit,
    onCaptureStarted: () -> Unit,
    onCaptureFailed: (String?) -> Unit,
    onPhotoSaved: (Uri) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val controller = remember {
        LifecycleCameraController(context).apply {
            setEnabledUseCases(CameraController.IMAGE_CAPTURE)
        }
    }
    LaunchedEffect(lifecycleOwner) { controller.bindToLifecycle(lifecycleOwner) }

    val galleryLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            // Keep access so the photo still shows on Home after a restart.
            runCatching {
                context.contentResolver.takePersistableUriPermission(
                    uri,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
            }
            onPhotoSaved(uri)
        }
    }

    val tilt = rememberDeviceTilt()
    val overlay = uiState.mission?.overlay ?: CameraOverlay.NONE

    Column(modifier = modifier.fillMaxSize().background(Color.Black)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBack) {
                Text("✕", style = MaterialTheme.typography.titleLarge, color = Color.White)
            }
            Spacer(modifier = Modifier.weight(1f))
            if (overlay != CameraOverlay.NONE) {
                GuideChip("Guía", uiState.showGrid, onToggleGrid)
                Spacer(modifier = Modifier.width(8.dp))
            }
            GuideChip("Nivel", uiState.showLevel, onToggleLevel)
        }

        Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
            AndroidView(
                factory = { ctx ->
                    PreviewView(ctx).apply {
                        scaleType = PreviewView.ScaleType.FILL_CENTER
                        this.controller = controller
                    }
                },
                modifier = Modifier.fillMaxSize()
            )

            if (uiState.showGrid) CompositionGuide(overlay = overlay)
            if (uiState.showLevel) LevelIndicator(tiltDegrees = tilt)

            Column(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .fillMaxWidth()
                    .background(Color.Black.copy(alpha = 0.45f))
                    .padding(horizontal = 16.dp, vertical = 10.dp)
            ) {
                uiState.mission?.let { mission ->
                    Eyebrow("Día ${mission.dayNumber} · ${mission.technique}")
                    Text(mission.hook, color = Color.White, style = MaterialTheme.typography.bodyMedium)
                }
                uiState.errorMessage?.let {
                    Text(it, color = MaterialTheme.colorScheme.error)
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                "Foto",
                color = Color.White,
                style = MaterialTheme.typography.labelLarge,
                modifier = Modifier
                    .border(1.dp, Gold, CircleShape)
                    .padding(horizontal = 14.dp, vertical = 4.dp)
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                RoundControl(label = "🖼", description = "Elegir de la galería") {
                    galleryLauncher.launch(
                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                    )
                }
                ShutterButton(enabled = !uiState.isCapturing) {
                    onCaptureStarted()
                    takePhoto(context, controller, onPhotoSaved, onCaptureFailed)
                }
                RoundControl(label = "↻", description = "Cambiar cámara") {
                    controller.cameraSelector =
                        if (controller.cameraSelector == CameraSelector.DEFAULT_BACK_CAMERA) {
                            CameraSelector.DEFAULT_FRONT_CAMERA
                        } else {
                            CameraSelector.DEFAULT_BACK_CAMERA
                        }
                }
            }
        }
    }
}

@Composable
private fun GuideChip(label: String, selected: Boolean, onClick: () -> Unit) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text(label) },
        shape = CircleShape
    )
}

@Composable
private fun ShutterButton(enabled: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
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

@Composable
private fun RoundControl(label: String, description: String, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(52.dp)
            .clip(CircleShape)
            .background(Graphite)
            .clickable(onClickLabel = description, role = Role.Button, onClick = onClick)
            .semantics { contentDescription = description },
        contentAlignment = Alignment.Center
    ) {
        Text(label, color = Color.White, style = MaterialTheme.typography.titleLarge)
    }
}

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
