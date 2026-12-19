/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.ui.components

import android.Manifest
import android.content.pm.PackageManager
import android.util.Log
import android.view.ViewGroup
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.CameraControl
import androidx.camera.core.CameraInfo
import androidx.camera.core.CameraSelector
import androidx.camera.core.ExperimentalGetImage
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.Cameraswitch
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.FlashOff
import androidx.compose.material.icons.rounded.FlashOn
import androidx.compose.material.icons.rounded.QrCodeScanner
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.google.mlkit.vision.barcode.BarcodeScannerOptions
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.barcode.common.Barcode
import com.google.mlkit.vision.common.InputImage
import com.pobvol.mychecks.R
import com.pobvol.mychecks.ui.screens.EditableFieldHeaderLabel
import com.pobvol.mychecks.ui.screens.EditableFieldShape
import com.pobvol.mychecks.ui.screens.checklistEditableFieldColors
import com.pobvol.mychecks.ui.screens.checklistEditableFieldTextStyle
import com.pobvol.mychecks.ui.theme.darkGoldDialogBorder
import com.pobvol.mychecks.util.UrlUtil
import java.util.concurrent.Executors

private const val TAG = "QrCodeScanner"

@androidx.annotation.OptIn(markerClass = [ExperimentalGetImage::class])
@Composable
fun QrCodeScannerDialog(
    onDismiss: () -> Unit,
    onQrCodeScanned: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    var hasCameraPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        )
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        hasCameraPermission = isGranted
    }

    LaunchedEffect(Unit) {
        if (!hasCameraPermission) {
            permissionLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    var cameraProvider by remember { mutableStateOf<ProcessCameraProvider?>(null) }
    var cameraControl by remember { mutableStateOf<CameraControl?>(null) }
    var cameraInfo by remember { mutableStateOf<CameraInfo?>(null) }
    var hasTorch by remember { mutableStateOf(false) }
    var isTorchOn by remember { mutableStateOf(false) }
    var hasMultipleCameras by remember { mutableStateOf(false) }
    var lensFacing by remember { mutableIntStateOf(CameraSelector.LENS_FACING_BACK) }
    var isCameraLoading by remember { mutableStateOf(true) }
    var cameraError by remember { mutableStateOf<String?>(null) }
    var isScanned by remember { mutableStateOf(false) }
    var previewView by remember { mutableStateOf<PreviewView?>(null) }
    val cameraExecutor = remember { Executors.newSingleThreadExecutor() }

    val scanner = remember {
        try {
            val options = BarcodeScannerOptions.Builder()
                .setBarcodeFormats(Barcode.FORMAT_ALL_FORMATS)
                .build()
            BarcodeScanning.getClient(options)
        } catch (e: Exception) {
            Log.e(TAG, "Error initializing BarcodeScanner", e)
            null
        }
    }

    val cameraProviderRef = rememberUpdatedState(cameraProvider)
    DisposableEffect(lifecycleOwner) {
        onDispose {
            try {
                cameraProviderRef.value?.unbindAll()
            } catch (e: Exception) {
                Log.e(TAG, "Error unbinding camera on dispose", e)
            }
            try {
                cameraExecutor.shutdown()
            } catch (e: Exception) {
                Log.e(TAG, "Error shutting down camera executor", e)
            }
            try {
                scanner?.close()
            } catch (e: Exception) {
                Log.e(TAG, "Error closing scanner", e)
            }
        }
    }

    val cameraProviderFuture = remember { ProcessCameraProvider.getInstance(context) }
    LaunchedEffect(cameraProviderFuture) {
        cameraProviderFuture.addListener({
            try {
                val provider = cameraProviderFuture.get()
                cameraProvider = provider
                val hasBack = provider.hasCamera(CameraSelector.DEFAULT_BACK_CAMERA)
                val hasFront = provider.hasCamera(CameraSelector.DEFAULT_FRONT_CAMERA)
                hasMultipleCameras = hasBack && hasFront
                lensFacing = when {
                    hasBack -> CameraSelector.LENS_FACING_BACK
                    hasFront -> CameraSelector.LENS_FACING_FRONT
                    else -> CameraSelector.LENS_FACING_BACK
                }
            } catch (e: Exception) {
                Log.e(TAG, "Error retrieving CameraProvider", e)
                cameraError = e.localizedMessage ?: "Failed to initialize camera"
                isCameraLoading = false
            }
        }, ContextCompat.getMainExecutor(context))
    }

    LaunchedEffect(cameraProvider, lensFacing, previewView, hasCameraPermission) {
        val provider = cameraProvider ?: return@LaunchedEffect
        val pView = previewView ?: return@LaunchedEffect
        if (!hasCameraPermission) return@LaunchedEffect

        try {
            provider.unbindAll()

            val selector = CameraSelector.Builder()
                .requireLensFacing(lensFacing)
                .build()

            if (!provider.hasCamera(selector)) {
                cameraError = "Selected camera is not available"
                isCameraLoading = false
                return@LaunchedEffect
            }

            val preview = Preview.Builder().build().also {
                it.surfaceProvider = pView.surfaceProvider
            }

            val imageAnalysis = ImageAnalysis.Builder()
                .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                .build()

            imageAnalysis.setAnalyzer(cameraExecutor) { imageProxy ->
                val mediaImage = imageProxy.image
                val sc = scanner
                if (mediaImage != null && !isScanned && sc != null) {
                    try {
                        val image = InputImage.fromMediaImage(
                            mediaImage,
                            imageProxy.imageInfo.rotationDegrees,
                        )
                        sc.process(image)
                            .addOnSuccessListener { barcodes ->
                                if (!isScanned) {
                                    for (barcode in barcodes) {
                                        val rawValue = barcode.rawValue
                                        if (!rawValue.isNullOrBlank() && !isScanned) {
                                            isScanned = true
                                            try {
                                                onQrCodeScanned(rawValue)
                                            } catch (e: Exception) {
                                                Log.e(TAG, "Error in onQrCodeScanned callback", e)
                                            }
                                            break
                                        }
                                    }
                                }
                            }
                            .addOnFailureListener { exc ->
                                Log.e(TAG, "Barcode analysis failure", exc)
                            }
                            .addOnCompleteListener {
                                try {
                                    imageProxy.close()
                                } catch (_: Exception) {
                                }
                            }
                    } catch (e: Exception) {
                        Log.e(TAG, "Error processing image frame", e)
                        try {
                            imageProxy.close()
                        } catch (_: Exception) {
                        }
                    }
                } else {
                    try {
                        imageProxy.close()
                    } catch (_: Exception) {
                    }
                }
            }

            val camera = provider.bindToLifecycle(
                lifecycleOwner,
                selector,
                preview,
                imageAnalysis,
            )
            cameraControl = camera.cameraControl
            cameraInfo = camera.cameraInfo
            hasTorch = camera.cameraInfo.hasFlashUnit()
            isCameraLoading = false
            cameraError = null
        } catch (e: Exception) {
            Log.e(TAG, "Error binding camera to lifecycle", e)
            cameraError = e.localizedMessage ?: "Failed to start camera preview"
            isCameraLoading = false
        }
    }

    var manualQrText by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        modifier = modifier.darkGoldDialogBorder(RoundedCornerShape(20.dp)),
        shape = RoundedCornerShape(20.dp),
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.QrCodeScanner,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                )
                Text(stringResource(R.string.scan_qr_button), fontWeight = FontWeight.Bold)
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                if (hasCameraPermission) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(260.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color.Black),
                        contentAlignment = Alignment.Center,
                    ) {
                        AndroidView(
                            factory = { ctx ->
                                PreviewView(ctx).apply {
                                    layoutParams = ViewGroup.LayoutParams(
                                        ViewGroup.LayoutParams.MATCH_PARENT,
                                        ViewGroup.LayoutParams.MATCH_PARENT,
                                    )
                                    // Use COMPATIBLE mode (TextureView) so the camera preview
                                    // renders reliably within Compose AlertDialog and dialog windows.
                                    implementationMode = PreviewView.ImplementationMode.COMPATIBLE
                                    scaleType = PreviewView.ScaleType.FILL_CENTER
                                    previewView = this
                                }
                            },
                            update = { },
                            modifier = Modifier.fillMaxSize(),
                        )

                        // Visual viewfinder scanning frame overlay
                        if (cameraError == null) {
                            Box(
                                modifier = Modifier
                                    .size(180.dp)
                                    .border(
                                        width = 2.dp,
                                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.8f),
                                        shape = RoundedCornerShape(16.dp),
                                    ),
                            )
                        }

                        // Loading spinner
                        if (isCameraLoading && cameraError == null) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(36.dp),
                                color = MaterialTheme.colorScheme.primary,
                            )
                        }

                        // Error overlay
                        if (cameraError != null) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(MaterialTheme.colorScheme.surfaceVariant)
                                    .padding(16.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.ErrorOutline,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.error,
                                    modifier = Modifier.size(32.dp),
                                )
                                Text(
                                    text = cameraError ?: "Camera error",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.error,
                                )
                            }
                        }

                        // Camera controls overlay (Torch + Switch camera)
                        Row(
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(8.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            if (hasTorch && cameraControl != null) {
                                FilledIconButton(
                                    onClick = {
                                        val newState = !isTorchOn
                                        isTorchOn = newState
                                        cameraControl?.enableTorch(newState)
                                    },
                                    colors = IconButtonDefaults.filledIconButtonColors(
                                        containerColor = if (isTorchOn) MaterialTheme.colorScheme.primary else Color.Black.copy(
                                            alpha = 0.5f
                                        ),
                                        contentColor = Color.White,
                                    ),
                                    modifier = Modifier.size(36.dp),
                                ) {
                                    Icon(
                                        imageVector = if (isTorchOn) Icons.Rounded.FlashOn else Icons.Rounded.FlashOff,
                                        contentDescription = "Toggle Torch",
                                        modifier = Modifier.size(20.dp),
                                    )
                                }
                            }

                            if (hasMultipleCameras) {
                                FilledIconButton(
                                    onClick = {
                                        lensFacing =
                                            if (lensFacing == CameraSelector.LENS_FACING_BACK) {
                                                CameraSelector.LENS_FACING_FRONT
                                            } else {
                                                CameraSelector.LENS_FACING_BACK
                                            }
                                        isTorchOn = false
                                    },
                                    colors = IconButtonDefaults.filledIconButtonColors(
                                        containerColor = Color.Black.copy(alpha = 0.5f),
                                        contentColor = Color.White,
                                    ),
                                    modifier = Modifier.size(36.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Cameraswitch,
                                        contentDescription = "Switch Camera",
                                        modifier = Modifier.size(20.dp),
                                    )
                                }
                            }
                        }
                    }
                } else {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.padding(16.dp),
                    ) {
                        Text(
                            text = stringResource(R.string.camera_permission_required),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Button(
                            onClick = { permissionLauncher.launch(Manifest.permission.CAMERA) },
                            shape = RoundedCornerShape(12.dp),
                        ) {
                            Text(stringResource(R.string.grant_camera_permission))
                        }
                    }
                }

                val manualUrl = remember(manualQrText) { UrlUtil.extractUrl(manualQrText) }

                Column(modifier = Modifier.fillMaxWidth()) {
                    EditableFieldHeaderLabel(
                        text = stringResource(R.string.manual_qr_input),
                    )
                    OutlinedTextField(
                        value = manualQrText,
                        onValueChange = { manualQrText = it },
                        placeholder = { Text(stringResource(R.string.enter_simulate_qr)) },
                        singleLine = true,
                        trailingIcon = if (manualUrl != null) {
                            {
                                IconButton(onClick = {
                                    UrlUtil.openInBrowser(
                                        context,
                                        manualUrl
                                    )
                                }) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                                        contentDescription = stringResource(R.string.open_in_browser),
                                        tint = Color(0xFF1C1B1F),
                                    )
                                }
                            }
                        } else null,
                        textStyle = checklistEditableFieldTextStyle(),
                        colors = checklistEditableFieldColors(),
                        shape = EditableFieldShape,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }

                if (manualUrl != null) {
                    Button(
                        onClick = { UrlUtil.openInBrowser(context, manualUrl) },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                            contentDescription = null,
                            modifier = Modifier.padding(end = 8.dp),
                        )
                        Text(stringResource(R.string.open_in_browser))
                    }
                }

                Button(
                    onClick = {
                        val simulated = if ((0..1).random() == 0) {
                            "https://en.wikipedia.org/wiki/Free_software"
                        } else {
                            "QR-CODE-${(100000..999999).random()}"
                        }
                        onQrCodeScanned(simulated)
                    },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(stringResource(R.string.simulate_qr_scan))
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (manualQrText.isNotBlank()) {
                        onQrCodeScanned(manualQrText.trim())
                    }
                },
                enabled = manualQrText.isNotBlank(),
                shape = RoundedCornerShape(12.dp),
            ) {
                Text(stringResource(R.string.use_code))
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                shape = RoundedCornerShape(12.dp),
            ) {
                Text(stringResource(R.string.cancel))
            }
        },
    )
}
