package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import com.example.core.ThemeMode

private val ClassyDarkColorScheme =
  darkColorScheme(
    primary = ClassyIndigoPrimary,
    onPrimary = Color.White,
    primaryContainer = Color(0xFF332F5C),
    onPrimaryContainer = Color(0xFFE3E0FF),
    secondary = ClassyVioletAccent,
    onSecondary = Color.White,
    secondaryContainer = DarkSurfaceHigh,
    onSecondaryContainer = DarkTextPrimary,
    tertiary = ClassyUpgradePink,
    onTertiary = Color.White,
    background = DarkBackground,
    onBackground = DarkTextPrimary,
    surface = DarkSurface,
    onSurface = DarkTextPrimary,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkTextSecondary,
    outline = DarkBorder,
    outlineVariant = Color(0xFF2D2B3D),
    error = CoralRed,
    onError = Color.White,
  )

private val ClassyLightColorScheme =
  lightColorScheme(
    primary = ClassyIndigoLightPrimary,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE5E2FF),
    onPrimaryContainer = Color(0xFF1F1670),
    secondary = ClassyVioletAccent,
    onSecondary = Color.White,
    secondaryContainer = LightSurfaceHigh,
    onSecondaryContainer = LightTextPrimary,
    tertiary = ClassyUpgradePink,
    onTertiary = Color.White,
    background = LightBackground,
    onBackground = LightTextPrimary,
    surface = LightSurface,
    onSurface = LightTextPrimary,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightTextSecondary,
    outline = LightBorder,
    outlineVariant = Color(0xFFE7E4F3),
    error = Color(0xFFD1434A),
    onError = Color.White,
  )

val ClassyShapes =
  Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp),
  )

@Composable
fun ClassyTheme(
  themeMode: ThemeMode = ThemeMode.DARK,
  usePersianTypography: Boolean = true,
  content: @Composable () -> Unit,
) {
  val systemDark = isSystemInDarkTheme()
  val isDark =
    when (themeMode) {
      ThemeMode.DARK -> true
      ThemeMode.LIGHT -> false
      ThemeMode.AUTO -> systemDark
    }

  val colorScheme = if (isDark) ClassyDarkColorScheme else ClassyLightColorScheme
  val extendedColors = if (isDark) DarkClassyExtendedColors else LightClassyExtendedColors

  val view = LocalView.current
  if (!view.isInEditMode) {
    SideEffect {
      val window = (view.context as? Activity)?.window
      if (window != null) {
        WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !isDark
        WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = !isDark
      }
    }
  }

  CompositionLocalProvider(LocalClassyColors provides extendedColors) {
    MaterialTheme(
      colorScheme = colorScheme,
      typography = classyTypography(usePersianPrimary = usePersianTypography),
      shapes = ClassyShapes,
      content = content,
    )
  }
}

object ClassyThemeTokens {
  val extended: ClassyExtendedColors
    @Composable get() = LocalClassyColors.current
}
