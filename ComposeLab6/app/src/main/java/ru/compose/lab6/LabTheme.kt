package ru.compose.lab6

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val LightColors = lightColorScheme(
    primary = Color(0xFF006B5C),
    onPrimary = Color.White,
    secondary = Color(0xFF485889),
    tertiary = Color(0xFF8A4B27),
    background = Color(0xFFF0F6F3),
    onBackground = Color(0xFF182B27),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF182B27),
    surfaceVariant = Color(0xFFDFEBE6),
    onSurfaceVariant = Color(0xFF334B43),
    secondaryContainer = Color(0xFFDEE4FF),
    onSecondaryContainer = Color(0xFF172650),
    outline = Color(0xFF70867D),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF9AE1CE),
    onPrimary = Color(0xFF123931),
    secondary = Color(0xFFC5CFFF),
    tertiary = Color(0xFFF4BE8D),
    background = Color(0xFF101D1A),
    onBackground = Color(0xFFE0F0E9),
    surface = Color(0xFF1C302B),
    onSurface = Color(0xFFE0F0E9),
    surfaceVariant = Color(0xFF2C453E),
    onSurfaceVariant = Color(0xFFCBDED6),
    secondaryContainer = Color(0xFF37466F),
    onSecondaryContainer = Color(0xFFE4E8FF),
    outline = Color(0xFF8BA39A),
)

private val LabTypography = Typography(
    headlineMedium = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.Bold,
        fontSize = 30.sp,
        lineHeight = 34.sp,
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.Bold,
        fontSize = 21.sp,
        lineHeight = 26.sp,
    ),
    displaySmall = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp,
        lineHeight = 38.sp,
    ),
    bodyLarge = TextStyle(fontFamily = FontFamily.SansSerif, fontSize = 16.sp, lineHeight = 24.sp),
    bodyMedium = TextStyle(fontFamily = FontFamily.SansSerif, fontSize = 14.sp, lineHeight = 21.sp),
    labelLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 20.sp,
    ),
)

@Composable
fun LabTheme(darkTheme: Boolean, content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = LabTypography,
        content = content,
    )
}