package com.waqas028.document_scanner_cmp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.waqas028.document_scanner_cmp.presentation.navigation.MainAppNavigation
import com.waqas028.document_scanner_cmp.ui.DocumentScannerAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            DocumentScannerAppTheme {
                MainAppNavigation()
            }
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    DocumentScannerAppTheme {
        MainAppNavigation()
    }
}