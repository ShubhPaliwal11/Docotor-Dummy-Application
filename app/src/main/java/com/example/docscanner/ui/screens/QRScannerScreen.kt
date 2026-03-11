package com.example.docscanner.ui.screens

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.camera.core.*
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.core.content.ContextCompat
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QRScannerScreen(
    onQRCodeScanned: (String) -> Unit,
    onBackPressed: () -> Unit
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    
    var hasCameraPermission by remember { mutableStateOf(false) }
    var isScanning by remember { mutableStateOf(false) }
    var scanningProgress by remember { mutableStateOf(0f) }
    
    // Animation for the scanning line
    val infiniteTransition = rememberInfiniteTransition(label = "scanning")
    val scanLinePosition by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "scanLine"
    )
    
    // Request camera permission
    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        hasCameraPermission = isGranted
    }
    
    LaunchedEffect(Unit) {
        cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
    }
    
    // Fake scanning process
    LaunchedEffect(isScanning) {
        if (isScanning) {
            for (i in 0..100) {
                scanningProgress = i / 100f
                delay(30)
            }
            // Simulate successful scan
            onQRCodeScanned("sample_qr_content")
        }
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        // Top App Bar
        TopAppBar(
            title = {
                Text(
                    text = "Scan QR Code",
                    color = Color.White,
                    fontWeight = FontWeight.Medium
                )
            },
            navigationIcon = {
                IconButton(onClick = onBackPressed) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.White
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.Black
            )
        )
        
        if (hasCameraPermission) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                // Camera Preview
                AndroidView(
                    factory = { context ->
                        val previewView = PreviewView(context)
                        val cameraProviderFuture = ProcessCameraProvider.getInstance(context)
                        
                        cameraProviderFuture.addListener({
                            val cameraProvider = cameraProviderFuture.get()
                            
                            val preview = Preview.Builder().build().also {
                                it.setSurfaceProvider(previewView.surfaceProvider)
                            }
                            
                            val cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA
                            
                            try {
                                cameraProvider.unbindAll()
                                cameraProvider.bindToLifecycle(
                                    lifecycleOwner,
                                    cameraSelector,
                                    preview
                                )
                            } catch (exc: Exception) {
                                // Handle error
                            }
                            
                        }, ContextCompat.getMainExecutor(context))
                        
                        previewView
                    },
                    modifier = Modifier.fillMaxSize()
                )
                
                // QR Code Scanner Overlay
                Canvas(
                    modifier = Modifier.fillMaxSize()
                ) {
                    drawQRScannerOverlay(scanLinePosition, isScanning)
                }
                
                // Instruction Text
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (isScanning) {
                        Card(
                            shape = RoundedCornerShape(24.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White.copy(alpha = 0.9f)
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                CircularProgressIndicator(
                                    progress = scanningProgress,
                                    modifier = Modifier.size(48.dp),
                                    color = Color(0xFF4CAF50),
                                    strokeWidth = 4.dp
                                )
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    text = "Scanning... ${(scanningProgress * 100).toInt()}%",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = Color.Black
                                )
                            }
                        }
                    } else {
                        // Scan button
                        FloatingActionButton(
                            onClick = { isScanning = true },
                            modifier = Modifier.size(72.dp),
                            containerColor = Color(0xFF2196F3),
                            contentColor = Color.White
                        ) {
                            Icon(
                                imageVector = Icons.Default.QrCode2,
                                contentDescription = "Scan QR Code",
                                modifier = Modifier.size(32.dp)
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        Text(
                            text = "Position QR code within the frame\nand tap the scan button",
                            color = Color.White,
                            fontSize = 16.sp,
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        } else {
            // Permission denied state
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.QrCode2,
                    contentDescription = "Camera",
                    modifier = Modifier.size(72.dp),
                    tint = Color.White
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = "Camera Permission Required",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = "To scan QR codes, please grant camera permission",
                    fontSize = 14.sp,
                    color = Color.White.copy(alpha = 0.8f),
                    textAlign = TextAlign.Center
                )
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Button(
                    onClick = {
                        cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF2196F3)
                    )
                ) {
                    Text("Grant Permission")
                }
            }
        }
    }
}

private fun DrawScope.drawQRScannerOverlay(scanLinePosition: Float, isScanning: Boolean) {
    val canvasWidth = size.width
    val canvasHeight = size.height
    
    // Calculate scanner frame
    val frameSize = minOf(canvasWidth, canvasHeight) * 0.7f
    val frameLeft = (canvasWidth - frameSize) / 2
    val frameTop = (canvasHeight - frameSize) / 2 - 100.dp.toPx()
    
    // Draw semi-transparent overlay
    drawRect(
        color = Color.Black.copy(alpha = 0.6f),
        size = Size(canvasWidth, frameTop)
    )
    drawRect(
        color = Color.Black.copy(alpha = 0.6f),
        topLeft = Offset(0f, frameTop + frameSize),
        size = Size(canvasWidth, canvasHeight - frameTop - frameSize)
    )
    drawRect(
        color = Color.Black.copy(alpha = 0.6f),
        topLeft = Offset(0f, frameTop),
        size = Size(frameLeft, frameSize)
    )
    drawRect(
        color = Color.Black.copy(alpha = 0.6f),
        topLeft = Offset(frameLeft + frameSize, frameTop),
        size = Size(canvasWidth - frameLeft - frameSize, frameSize)
    )
    
    // Draw corner brackets
    val cornerLength = 30.dp.toPx()
    val cornerStroke = 4.dp.toPx()
    val corners = listOf(
        // Top-left
        listOf(
            Offset(frameLeft, frameTop),
            Offset(frameLeft + cornerLength, frameTop),
            Offset(frameLeft, frameTop),
            Offset(frameLeft, frameTop + cornerLength)
        ),
        // Top-right
        listOf(
            Offset(frameLeft + frameSize - cornerLength, frameTop),
            Offset(frameLeft + frameSize, frameTop),
            Offset(frameLeft + frameSize, frameTop),
            Offset(frameLeft + frameSize, frameTop + cornerLength)
        ),
        // Bottom-left
        listOf(
            Offset(frameLeft, frameTop + frameSize - cornerLength),
            Offset(frameLeft, frameTop + frameSize),
            Offset(frameLeft, frameTop + frameSize),
            Offset(frameLeft + cornerLength, frameTop + frameSize)
        ),
        // Bottom-right
        listOf(
            Offset(frameLeft + frameSize, frameTop + frameSize - cornerLength),
            Offset(frameLeft + frameSize, frameTop + frameSize),
            Offset(frameLeft + frameSize - cornerLength, frameTop + frameSize),
            Offset(frameLeft + frameSize, frameTop + frameSize)
        )
    )
    
    corners.forEach { corner ->
        drawLine(
            color = Color.White,
            start = corner[0],
            end = corner[1],
            strokeWidth = cornerStroke
        )
        drawLine(
            color = Color.White,
            start = corner[2],
            end = corner[3],
            strokeWidth = cornerStroke
        )
    }
    
    // Draw scanning line
    if (isScanning) {
        val scanY = frameTop + (scanLinePosition * frameSize)
        drawLine(
            color = Color(0xFF4CAF50),
            start = Offset(frameLeft, scanY),
            end = Offset(frameLeft + frameSize, scanY),
            strokeWidth = 3.dp.toPx()
        )
    }
}