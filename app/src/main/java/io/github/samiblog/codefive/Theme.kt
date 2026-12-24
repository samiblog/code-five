package io.github.samiblog.codefive

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
class CodeColors(
    val background: Color,
    val text: Color,
    val keyword: Color,
    val string: Color,
    val number: Color,
    val keyLine: Color,
    val cover: Color,
    val answer: Color,
    val wrong: Color,
    val lack: Color,
    val langs: Map<Lang, Color>,
)

private val LightCode = CodeColors(
    background = Color(0xFFFFFFFF),
    text = Color(0xFF1C2A33),
    keyword = Color(0xFF8A2A6B),
    string = Color(0xFF1B6B45),
    number = Color(0xFF9A4B00),
    keyLine = Color(0xFFFFF0C2),
    cover = Color(0xFF1F5F73),
    answer = Color(0xFFBFE6D2),
    wrong = Color(0xFFF6CFCB),
    lack = Color(0xFFFFE0B8),
    langs = mapOf(
        Lang.PYTHON to Color(0xFF2F6690), Lang.JAVASCRIPT to Color(0xFF8A6A00), Lang.KOTLIN to Color(0xFF7A3EB1),
        Lang.GO to Color(0xFF00788A), Lang.DART to Color(0xFFB23A48),
    ),
)

private val DarkCode = CodeColors(
    background = Color(0xFF172127),
    text = Color(0xFFDDE6EA),
    keyword = Color(0xFFF19BD0),
    string = Color(0xFF8FD8AE),
    number = Color(0xFFF2B277),
    keyLine = Color(0xFF3E3A1F),
    cover = Color(0xFF6FB9CF),
    answer = Color(0xFF23533F),
    wrong = Color(0xFF5E2B2B),
    lack = Color(0xFF5A4220),
    langs = mapOf(
        Lang.PYTHON to Color(0xFF8FC1E8), Lang.JAVASCRIPT to Color(0xFFE6C65C), Lang.KOTLIN to Color(0xFFC9A2F0),
        Lang.GO to Color(0xFF6FD3E3), Lang.DART to Color(0xFFF29AA5),
    ),
)

val LocalCodeColors = staticCompositionLocalOf { LightCode }

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    val dark = isSystemInDarkTheme()
    val scheme = if (dark) {
        darkColorScheme(
            primary = Color(0xFF8CCFE2), onPrimary = Color(0xFF00363F),
            secondaryContainer = Color(0xFF2B3B43), onSecondaryContainer = Color(0xFFDDE6EA),
            background = Color(0xFF0F171B), onBackground = Color(0xFFDDE6EA),
            surface = Color(0xFF0F171B), onSurface = Color(0xFFDDE6EA), onSurfaceVariant = Color(0xFFA9B8BF),
        )
    } else {
        lightColorScheme(
            primary = Color(0xFF1F5F73), onPrimary = Color.White,
            secondaryContainer = Color(0xFFDCE7EB), onSecondaryContainer = Color(0xFF1C2A33),
            background = Color(0xFFF1F5F6), onBackground = Color(0xFF1C2A33),
            surface = Color(0xFFF1F5F6), onSurface = Color(0xFF1C2A33), onSurfaceVariant = Color(0xFF52646D),
        )
    }
    CompositionLocalProvider(LocalCodeColors provides if (dark) DarkCode else LightCode) {
        MaterialTheme(colorScheme = scheme, content = content)
    }
}
