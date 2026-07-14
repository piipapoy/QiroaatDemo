package com.qiroaat.app.core.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val QiroaatLightColorScheme = lightColorScheme(
    primary = QiroaatColors.primaryYellow,
    onPrimary = QiroaatColors.ink,
    primaryContainer = QiroaatColors.primaryYellowAlt,
    secondary = QiroaatColors.secondaryBlue,
    onSecondary = QiroaatColors.ink,
    secondaryContainer = QiroaatColors.secondaryBlue.copy(alpha = 0.3f),
    background = QiroaatColors.background,
    onBackground = QiroaatColors.ink,
    surface = QiroaatColors.surface,
    onSurface = QiroaatColors.ink,
    surfaceVariant = QiroaatColors.surfaceAlt,
    error = QiroaatColors.errorRed,
    onError = QiroaatColors.surface,
    errorContainer = QiroaatColors.errorSoft,
    outline = QiroaatColors.outline
)

@Composable
fun QiroaatTheme(content: @Composable () -> Unit) {
    val colorScheme = QiroaatLightColorScheme
    val view = LocalView.current

    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = QiroaatColors.paper.toArgb()
            window.navigationBarColor = QiroaatColors.paper.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = true
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = QiroaatTypography,
        content = content
    )
}
