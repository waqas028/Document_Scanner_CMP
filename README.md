# Document Scanner (CMP Kotlin Multiplatform)

A powerful, cross-platform **Document Scanner** built with **Compose Multiplatform (CMP)** to share UI and core logic between **Android** and **iOS**. This open-source project allows users to effortlessly scan documents using their device's camera, providing a seamless and high-quality experience on both platforms.

Provides fast, accurate, and offline-capable document capture while leveraging the best native scanning technologies on each platform.

---

## Features ✨
- **Cross-Platform UI**: A single codebase for a consistent, modern UI on both Android and iOS, powered by Compose Multiplatform.

- **High-Quality Scanning**: Leverages native platform APIs for sharp, high-quality document capture.

- **Automatic Edge Detection & Cropping**: Intelligent algorithms automatically detect the document's boundaries for a perfect crop every time.

- **Offline-First**: All scanning and processing are done on-device, ensuring the app works perfectly without an internet connection.

---

# Android
https://github.com/user-attachments/assets/424f0e09-58e2-4f45-81cf-987df01ab8c4

# IOS
https://github.com/user-attachments/assets/9465cf57-d5ae-40a5-aac6-246a90f47f1b

---

# Expect Fun in Comman Module
```kotlin
@Composable
expect fun ScanDocument(onResult: (Result<ImageBitmap>) -> Unit)
```
# android moduel 
```kotlin
@Composable
fun ScanAndroidDocument(onResult: (Uri) -> Unit){
    val context = LocalContext.current
    val activity = context.getActivity()
    val options = GmsDocumentScannerOptions.Builder()
        .setGalleryImportAllowed(false)
        .setPageLimit(1)
        .setResultFormats(GmsDocumentScannerOptions.RESULT_FORMAT_JPEG)
        .setScannerMode(GmsDocumentScannerOptions.SCANNER_MODE_FULL)
        .build()
    val scanner = GmsDocumentScanning.getClient(options)
    val scannerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartIntentSenderForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val scanningResult = GmsDocumentScanningResult.fromActivityResultIntent(result.data)
            scanningResult?.pages?.forEach {
                onResult(it.imageUri)
                Log.i("TAG", "BeneficiaryDetailsFormInfo: ML Kit Uri:${it.imageUri}")
            }
        }
    }
    if (activity != null) {
        scanner.getStartScanIntent(activity)
            .addOnSuccessListener { intentSender ->
                scannerLauncher.launch(IntentSenderRequest.Builder(intentSender).build())
            }
            .addOnFailureListener {
                context.showToast(it.message ?: "Ml Kit Error")
            }
    }
}
```
# ios main module
```kotlin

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
```
## Technology Stack 🛠️
This project showcases the power of Kotlin Multiplatform by sharing UI and logic, while using platform-specific integrations for the core document scanning functionality to achieve optimal performance.

### Shared
- **Kotlin Multiplatform (CMP)** – Shared business logic, data models, and utilities.

### Android
- **Language**: Kotlin
- **Scanning API**: [ML Kit Document Scanner](https://developers.google.com/ml-kit/vision/doc-scanner)
- **Minimum API**: 24 (Nougat)

### iOS
- **Language**: Swift (with Kotlin/Native integration)
- **Scanning API**: [VisionKit](https://developer.apple.com/documentation/visionkit)
- **Minimum iOS**: 13+


## Contributing

Contributions are welcome! Please follow these steps:

- Fork the repository.
- Create a new branch (git checkout -b feature-branch).
- Commit your changes (git commit -m 'Add some feature').
- Push to the branch (git push origin feature-branch).
- Open a pull request.

## 👤 Developed By

<table>
<tr>
<td width="130" valign="top">
<a href="https://x.com/waqas028?s=08" target="_blank">
  <img src="https://github.com/user-attachments/assets/99199ad1-a69d-4ceb-8599-e495a1ed937b" width="110" style="border-radius:12px;">
</a>
</td>
<td valign="middle">

**Muhammad Waqas**  

[![Email](https://img.shields.io/badge/Email-waqaswaseem679@gmail.com-D14836?style=flat&logo=gmail&logoColor=white)](mailto:waqaswaseem679@gmail.com)  
[![LinkedIn](https://img.shields.io/badge/LinkedIn-Profile-0A66C2?style=flat&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/muhammad-waqas-4399361a3)  
[![GitHub](https://img.shields.io/badge/GitHub-waqas028-181717?style=flat&logo=github&logoColor=white)](https://github.com/waqas028)  
[![Twitter](https://img.shields.io/badge/Twitter-@waqas028-000000?style=flat&logo=x&logoColor=white)](https://x.com/waqas028?s=08)  
[![Skype](https://img.shields.io/badge/Skype-live%3Awaqasyaqeen420-00AFF0?style=flat&logo=skype&logoColor=white)](https://join.skype.com/invite/p4ckdyAOrsCs)  
[![WhatsApp](https://img.shields.io/badge/WhatsApp-Chat-25D366?style=flat&logo=whatsapp&logoColor=white)](https://wa.me/+923045593294)  
[![Google Developer](https://img.shields.io/badge/Google%20Developer-Profile-4285F4?style=flat&logo=google&logoColor=white)](https://g.dev/MuhammadWaqasDev)  

</td>
</tr>
</table>

