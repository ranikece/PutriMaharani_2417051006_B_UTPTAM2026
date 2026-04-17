package com.esqee.putrimaharani_2417051006_b_utptam2026.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val AwaColorScheme = darkColorScheme(
    primary = AccentPurple,
    background = DarkBg,
    surface = DarkCard,
    onPrimary = TextWhite,
    onBackground = TextWhite,
    onSurface = TextWhite,
)

@Composable
fun AwaAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AwaColorScheme,
        typography = Typography,
        content = content
    )
}