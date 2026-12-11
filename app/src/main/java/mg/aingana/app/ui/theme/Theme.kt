package mg.aingana.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val AinganaBg = Color(0xFF111B0D)
val AinganaPanel = Color(0xFF1D2B15)
val AinganaPanel2 = Color(0xFF29391E)
val AinganaLime = Color(0xFFB8F52B)
val AinganaMuted = Color(0xFFB5C0A9)
val AinganaWhite = Color(0xFFF7FAEF)
val AinganaDarkText = Color(0xFF17240F)

private val AinganaColors = darkColorScheme(
    primary = AinganaLime,
    onPrimary = AinganaDarkText,
    background = AinganaBg,
    onBackground = AinganaWhite,
    surface = AinganaPanel,
    onSurface = AinganaWhite,
    secondary = AinganaPanel2,
    onSecondary = AinganaWhite
)

@Composable
fun AinganaTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = AinganaColors, content = content)
}
