package com.waqas028.document_scanner_cmp.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val DarkColorScheme = darkColorScheme(
    primary = Blue,
    secondary = Eerie_Black,
    tertiary = Eerie_Black.copy(alpha = 0.6f),
    outline = Eerie_Black.copy(alpha = 0.1f),
    surfaceDim = Philippine_Gray,
    surfaceBright = Rajah,
    background = Color.White,
    onBackground = Color.Black,
    errorContainer = Red
)

val LightColorScheme = lightColorScheme(
    primary = Blue,
    secondary = Eerie_Black,
    tertiary = Eerie_Black.copy(alpha = 0.6f),
    outline = Eerie_Black.copy(alpha = 0.1f),
    surfaceDim = Philippine_Gray,
    surfaceBright = Rajah,
    background = Color.White,
    onBackground = Color.Black,
    errorContainer = Red
)

@Composable
fun DocumentScannerAppTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}