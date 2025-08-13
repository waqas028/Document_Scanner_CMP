package com.waqas028.document_scanner_cmp.presentation.component

import org.jetbrains.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Download
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.waqas028.document_scanner_cmp.ui.DocumentScannerAppTheme

@Composable
fun SimpleTextButton(
    modifier: Modifier = Modifier,
    buttonText: String,
    enabled: Boolean = true,
    colors: ButtonColors = ButtonDefaults.buttonColors(
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = Color.White
    ),
    onButtonClick: () -> Unit
) {
    Button(
        onClick = onButtonClick,
        colors = colors,
        enabled = enabled,
        shape = RoundedCornerShape(12.dp),
        modifier = modifier
            .fillMaxWidth()
            .widthIn(min = 300.dp, max = 600.dp)
    ) {
        Text(
            text = buttonText,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onPrimary
        )
    }
}

@Composable
fun SimpleButtonWithOption(
    modifier: Modifier = Modifier,
    buttonText: String,
    textStyle: TextStyle = MaterialTheme.typography.titleMedium,
    buttonTextColor: Color = MaterialTheme.colorScheme.tertiary,
    containerColor: Color = MaterialTheme.colorScheme.surfaceBright,
    shapeSize: Dp = 13.dp,
    enabled: Boolean = true,
    onButtonClick: () -> Unit,
){
    Button(
        modifier = modifier
            .widthIn(min = 300.dp, max = 600.dp)
            .wrapContentSize(),
        onClick = { onButtonClick() },
        contentPadding = PaddingValues(0.dp),
        enabled = enabled,
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor
        ),
        shape = RoundedCornerShape(shapeSize)
    ) {
        Text(
            text = buttonText,
            style = textStyle,
            color = buttonTextColor,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun SimpleOutlinedButton(
    modifier: Modifier = Modifier,
    shapeSize: Dp = 10.dp,
    buttonText: String,
    textStyle: TextStyle = MaterialTheme.typography.titleMedium.copy(
        shadow = Shadow(
            color = MaterialTheme.colorScheme.secondary,
            blurRadius = 4f,
            offset = Offset(0f, 2f)
        )
    ),
    onButtonClick: () -> Unit,
){
    OutlinedButton(
        onClick = onButtonClick,
        modifier = modifier.height(48.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
        shape = RoundedCornerShape(shapeSize)
    ) {
        Text(
            text = buttonText,
            style = textStyle,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

@Composable
fun ButtonWithIcon(
    modifier: Modifier = Modifier,
    buttonText: String = "Generate DXF",
    imageVector: ImageVector = Icons.Default.Download,
    onButtonClick: () -> Unit,
){
    Button(
        onClick = onButtonClick,
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Icon(
            imageVector = imageVector,
            contentDescription = null,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = buttonText,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Preview
@Composable
fun ButtonPreview(){
    DocumentScannerAppTheme {
        SimpleTextButton(
            buttonText = "Get Started",
            onButtonClick = {},
            enabled = false,
            modifier = Modifier.padding(15.dp)
        )
    }
}

@Preview
@Composable
fun MuftiSecondaryButtonPreview(){
    DocumentScannerAppTheme {
        SimpleOutlinedButton(
            buttonText = "Sign in",
            onButtonClick = {}
        )
    }
}