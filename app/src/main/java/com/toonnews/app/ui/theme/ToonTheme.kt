package com.toonnews.app.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

val InkBlack = Color(0xFF18181b)
val PaperBackground = Color(0xFFFFFDF5)
val AccentYellow = Color(0xFFFACC15)
val AccentPink = Color(0xFFF472B6)
val AccentBlue = Color(0xFF38BDF8)
val AccentGreen = Color(0xFF4ADE80)

private val LightColors = lightColorScheme(
    primary = InkBlack,
    onPrimary = PaperBackground,
    background = PaperBackground,
    onBackground = InkBlack,
    surface = PaperBackground,
    onSurface = InkBlack
)

@Composable
fun ToonTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        content = content
    )
}

fun Modifier.comicCard(
    borderColor: Color = InkBlack,
    borderWidth: Dp = 3.dp,
    shadowColor: Color = InkBlack,
    shadowOffsetX: Dp = 4.dp,
    shadowOffsetY: Dp = 4.dp,
    backgroundColor: Color = PaperBackground
): Modifier = this.composed {
    this
        .background(backgroundColor)
        .drawBehind {
            val shadowX = shadowOffsetX.toPx()
            val shadowY = shadowOffsetY.toPx()
            val strokeW = borderWidth.toPx()

            // Draw hard offset comic shadow
            drawRect(
                color = shadowColor,
                topLeft = Offset(shadowX, shadowY),
                size = size
            )
            // Draw border box
            drawRect(
                color = borderColor,
                topLeft = Offset.Zero,
                size = size
            )
        }
        .border(borderWidth, borderColor)
}

fun Modifier.comicButton(
    backgroundColor: Color = AccentYellow,
    borderColor: Color = InkBlack,
    borderWidth: Dp = 2.dp,
    shadowOffsetX: Dp = 2.dp,
    shadowOffsetY: Dp = 2.dp
): Modifier = this.composed {
    this
        .drawBehind {
            val shadowX = shadowOffsetX.toPx()
            val shadowY = shadowOffsetY.toPx()
            drawRect(
                color = borderColor,
                topLeft = Offset(shadowX, shadowY),
                size = size
            )
        }
        .background(backgroundColor)
        .border(borderWidth, borderColor)
}
