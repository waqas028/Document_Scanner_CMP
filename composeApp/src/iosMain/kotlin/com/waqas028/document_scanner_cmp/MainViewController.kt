package com.waqas028.document_scanner_cmp

import androidx.compose.ui.window.ComposeUIViewController
import com.waqas028.document_scanner_cmp.presentation.navigation.MainAppNavigation
import com.waqas028.document_scanner_cmp.ui.DocumentScannerAppTheme

fun MainViewController() = ComposeUIViewController {
    DocumentScannerAppTheme {
        MainAppNavigation()
    }
}