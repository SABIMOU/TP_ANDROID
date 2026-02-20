package fr.mastersid.stackoverflow.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFF6821F),
    secondary = Color(0xFF0077CC),
    tertiary = Color(0xFF13915F)
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFFF6821F),
    secondary = Color(0xFF0077CC),
    tertiary = Color(0xFF13915F)
)

@Composable
fun StackOverflowTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
