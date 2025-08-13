package com.waqas028.document_scanner_cmp.data.expect

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.platform.LocalContext
import com.waqas028.document_scanner_cmp.data.extension.uriToImageBitmap
import com.waqas028.document_scanner_cmp.presentation.doc_scanner.ScanAndroidDocument

@Composable
actual fun ScanDocument(onResult: (Result<ImageBitmap>) -> Unit) {
    val context = LocalContext.current
    ScanAndroidDocument (
        onResult = {
            val imageBitmap = context.uriToImageBitmap(it)
            imageBitmap?.let {
                onResult(Result.success(imageBitmap))
            }
        }
    )
}