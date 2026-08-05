package com.qrshop.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.qrshop.app.ui.home.HomeScreen
import com.qrshop.app.ui.home.HomeViewModel
import com.qrshop.app.ui.scanner.ScannerScreen
import com.qrshop.app.ui.scanner.ScannerViewModel

private object Routes {
    const val HOME = "home"
    const val SCANNER = "scanner"
}

/** Root navigation graph for QR-Shop. */
@Composable
fun QrShopNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.HOME) {
        composable(Routes.HOME) {
            val viewModel: HomeViewModel = hiltViewModel()
            HomeScreen(
                viewModel = viewModel,
                onOpenScanner = { navController.navigate(Routes.SCANNER) },
            )
        }
        composable(Routes.SCANNER) {
            val viewModel: ScannerViewModel = hiltViewModel()
            ScannerScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
            )
        }
    }
}
