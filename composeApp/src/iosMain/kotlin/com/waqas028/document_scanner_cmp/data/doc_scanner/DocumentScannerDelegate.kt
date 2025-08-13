package com.waqas028.document_scanner_cmp.data.doc_scanner

import platform.Foundation.NSError
import platform.VisionKit.VNDocumentCameraScan
import platform.VisionKit.VNDocumentCameraViewController
import platform.VisionKit.VNDocumentCameraViewControllerDelegateProtocol
import platform.darwin.NSObject

class DocumentScannerDelegate(
    private val onError: (NSError) -> Unit,
    private val onCancel: () -> Unit,
    private val onResult: (VNDocumentCameraScan) -> Unit
): VNDocumentCameraViewControllerDelegateProtocol, NSObject() {
    override fun documentCameraViewControllerDidCancel(controller: VNDocumentCameraViewController) {
        println("onCancel")
        onCancel()
    }

    override fun documentCameraViewController(
        controller: VNDocumentCameraViewController,
        didFailWithError: NSError
    ) {
        println("onError")
        onError(didFailWithError)
    }

    override fun documentCameraViewController(
        controller: VNDocumentCameraViewController,
        didFinishWithScan: VNDocumentCameraScan
    ) {
        println("onResult")
        onResult(didFinishWithScan)
    }
}