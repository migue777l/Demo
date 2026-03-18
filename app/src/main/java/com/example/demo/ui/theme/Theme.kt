package com.example.demo.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = AzulFondo,
    background = AzulFondo,
    onPrimary = BlancoTexto,
    onBackground = BlancoTexto
)

private val LightColorScheme = lightColorScheme(
    primary = AzulFondo,
    background = AzulFondo,
    onPrimary = BlancoTexto,
    onBackground = BlancoTexto
)

@Composable
fun DemoTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}