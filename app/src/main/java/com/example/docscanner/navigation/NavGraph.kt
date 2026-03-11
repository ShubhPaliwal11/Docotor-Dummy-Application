package com.example.docscanner.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.docscanner.ui.screens.LoginScreen
import com.example.docscanner.ui.screens.QRScannerScreen
import com.example.docscanner.ui.screens.PDFViewerScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") {
            LoginScreen(onLoginSuccess = {
                navController.navigate("qr_scanner")
            })
        }
        
        composable("qr_scanner") {
            QRScannerScreen(
                onQRCodeScanned = { qrContent ->
                    // Navigate to PDF viewer with the scanned content
                    navController.navigate("pdf_viewer")
                },
                onBackPressed = {
                    navController.popBackStack()
                }
            )
        }
        
        composable("pdf_viewer") {
            PDFViewerScreen(
                onBackPressed = {
                    navController.popBackStack()
                }
            )
        }
    }
}