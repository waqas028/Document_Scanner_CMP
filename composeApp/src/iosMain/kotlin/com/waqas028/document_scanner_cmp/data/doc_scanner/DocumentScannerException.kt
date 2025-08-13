package com.waqas028.document_scanner_cmp.data.doc_scanner

sealed class DocumentScannerException(message: String): Exception(message) {
    data class NotAuthorized(override val message: String): DocumentScannerException(message = message)
    data class Unknown(override val message: String): DocumentScannerException(message = message)
}