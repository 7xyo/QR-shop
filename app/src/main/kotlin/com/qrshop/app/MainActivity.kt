package com.qrshop.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import dagger.hilt.android.AndroidEntryPoint
import com.qrshop.app.ui.navigation.QrShopNavHost
import com.qrshop.app.ui.theme.QrShopTheme

/** Hosts the Compose UI for the application. */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            QrShopTheme {
                QrShopNavHost()
            }
        }
    }
}
