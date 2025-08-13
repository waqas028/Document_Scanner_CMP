package com.waqas028.document_scanner_cmp.data.expect

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.ImageBitmap

@Composable
expect fun ScanDocument(onResult: (Result<ImageBitmap>) -> Unit)