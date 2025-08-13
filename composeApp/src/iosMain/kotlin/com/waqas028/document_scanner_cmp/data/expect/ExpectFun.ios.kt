package com.waqas028.document_scanner_cmp.data.expect

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.ImageBitmap
import com.waqas028.document_scanner_cmp.presentation.doc_scanner.IosDocumentScanner

@Composable
actual fun ScanDocument(onResult: (Result<ImageBitmap>) -> Unit) {
    IosDocumentScanner{
        onResult(it)
    }
}