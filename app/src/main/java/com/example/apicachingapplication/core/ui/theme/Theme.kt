package com.example.apicachingapplication.core.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val NobleQuranColorScheme = lightColorScheme(
    primary = DeepGold,          // main accent (buttons, selected things)
    onPrimary = Cream,           // text/icons sitting on primary
    secondary = Gold,
    onSecondary = DeepBrown,
    background = Cream,
    onBackground = DeepBrown,
    surface = Cream,
    onSurface = DeepBrown,
    onSurfaceVariant = MutedBrown,
    outline = DividerSand
)

@Composable
fun APICachingApplicationTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = NobleQuranColorScheme,
        typography = Typography,
        content = content
    )
}