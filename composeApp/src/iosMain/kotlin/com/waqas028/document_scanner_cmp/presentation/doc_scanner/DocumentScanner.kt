package com.waqas028.document_scanner_cmp.presentation.doc_scanner

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.toComposeImageBitmap
import androidx.compose.ui.interop.LocalUIViewController
import com.waqas028.document_scanner_cmp.data.doc_scanner.DocumentScannerDelegate
import com.waqas028.document_scanner_cmp.data.doc_scanner.DocumentScannerException
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.addressOf
import kotlinx.cinterop.usePinned
import org.jetbrains.skia.Image.Companion.makeFromEncoded
import platform.AVFoundation.AVErrorApplicationIsNotAuthorizedToUseDevice
import platform.Foundation.NSData
import platform.UIKit.UIImage
import platform.UIKit.UIImagePNGRepresentation
import platform.VisionKit.VNDocumentCameraViewController
import platform.posix.memcpy

@Composable
fun IosDocumentScanner(onResult: (Result<ImageBitmap>) -> Unit){
    var delegate by remember { mutableStateOf<DocumentScannerDelegate?>(null) }
    val controller = VNDocumentCameraViewController()
    val localViewController = LocalUIViewController.current
    controller.setDelegate(
        DocumentScannerDelegate(
            onError = {
                controller.dismissViewControllerAnimated(true) {}
                val exception = when (it.code) {
                    AVErrorApplicationIsNotAuthorizedToUseDevice -> DocumentScannerException.NotAuthorized(
                        it.localizedDescription
                    )

                    else -> DocumentScannerException.Unknown(it.localizedDescription)
                }
                onResult(Result.failure(exception))
            },
            onCancel = {
                println("onCancel")
                controller.dismissViewControllerAnimated(true) {}
            },
            onResult = { result ->
                println("success")
                controller.dismissViewControllerAnimated(true) {}
                val documents = (0..<result.pageCount.toInt()).map {
                    val image = result.imageOfPageAtIndex(it.toULong())
                    val bitmap = image.toImageBitmap()
                    bitmap
                }
                println(documents.first())
                if (documents.isNotEmpty()) {
                    val firstImage = documents.first()
                    onResult(Result.success(firstImage))
                } else {
                    onResult(Result.failure(DocumentScannerException.Unknown("No documents were scanned or converted.")))
                }
            }
        ).also {
            delegate = it // need to remember delegate else it is dereferenced
        }
    )
    localViewController.presentViewController(controller, animated = true){}
}

@OptIn(ExperimentalForeignApi::class)
fun NSData.toByteArray(): ByteArray {
    val length = this.length.toInt()
    if (length == 0) return ByteArray(0)
    val bytes = this.bytes ?: return ByteArray(0) // Pointer to the data

    return ByteArray(length).apply {
        usePinned { pinned ->
            memcpy(pinned.addressOf(0), bytes, this@toByteArray.length)
        }
    }
}

@OptIn(ExperimentalForeignApi::class)
fun UIImage.toImageBitmap(): ImageBitmap {
    val imageData = UIImagePNGRepresentation(this) ?: error("Could not get PNG representation of UIImage")
    val byteArray = imageData.toByteArray() // Use the new extension function
    val skiaImage = makeFromEncoded(byteArray)
    return skiaImage.toComposeImageBitmap()
}