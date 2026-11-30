package com.example.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// Classy Brand Tokens
val ClassyIndigoPrimary = Color(0xFF7C72FF)
val ClassyIndigoLightPrimary = Color(0xFF5D52E8)
val ClassyIndigoGlow = Color(0xFF8B84FF)
val ClassyIndigoDeep = Color(0xFF5449D6)
val ClassyVioletAccent = Color(0xFF9F7AEA)
val ClassyUpgradePink = Color(0xFFD946EF)

// Dark Theme Surface Tokens (matching classyai.ir screenshots)
val DarkBackground = Color(0xFF1C1B22)
val DarkSurface = Color(0xFF23222C)
val DarkSurfaceVariant = Color(0xFF2B2A37)
val DarkSurfaceHigh = Color(0xFF323041)
val DarkBorder = Color(0xFF39374B)
val DarkGlowSpot = Color(0xFF27253B)
val DarkTextPrimary = Color(0xFFF3F2F8)
val DarkTextSecondary = Color(0xFFA7A5BA)

// Light Theme Surface Tokens
val LightBackground = Color(0xFFF6F5FB)
val LightSurface = Color(0xFFFFFFFF)
val LightSurfaceVariant = Color(0xFFECEAF6)
val LightSurfaceHigh = Color(0xFFE3E0F2)
val LightBorder = Color(0xFFD7D3EA)
val LightGlowSpot = Color(0xFFE7E4FA)
val LightTextPrimary = Color(0xFF1A1826)
val LightTextSecondary = Color(0xFF615E78)

// Semantic Status Colors
val CoralRed = Color(0xFFE56B6F)
val EmeraldGreen = Color(0xFF34D399)
val AmberGold = Color(0xFFFBBF24)

@Immutable
data class ClassyExtendedColors(
  val cardBorder: Color,
  val subtleDivider: Color,
  val glowAmbient: Color,
  val subtitleViolet: Color,
  val pillBackground: Color,
  val activeNavPill: Color,
  val userChatBubble: Color,
  val aiChatBubble: Color,
  val dangerText: Color,
  val successText: Color,
  val upgradeStart: Color,
  val upgradeEnd: Color,
)

val DarkClassyExtendedColors =
  ClassyExtendedColors(
    cardBorder = DarkBorder,
    subtleDivider = Color(0xFF2F2D3E),
    glowAmbient = DarkGlowSpot,
    subtitleViolet = ClassyIndigoGlow,
    pillBackground = Color(0xFF2A2937),
    activeNavPill = Color(0xFF2F2D3F),
    userChatBubble = Color(0xFF423B7D),
    aiChatBubble = Color(0xFF252430),
    dangerText = CoralRed,
    successText = EmeraldGreen,
    upgradeStart = ClassyIndigoPrimary,
    upgradeEnd = ClassyUpgradePink,
  )

val LightClassyExtendedColors =
  ClassyExtendedColors(
    cardBorder = LightBorder,
    subtleDivider = Color(0xFFE4E1F2),
    glowAmbient = LightGlowSpot,
    subtitleViolet = ClassyIndigoLightPrimary,
    pillBackground = Color(0xFFEEEBF9),
    activeNavPill = Color(0xFFE4E0F8),
    userChatBubble = Color(0xFF5D52E8),
    aiChatBubble = Color(0xFFFFFFFF),
    dangerText = Color(0xFFD1434A),
    successText = Color(0xFF059669),
    upgradeStart = ClassyIndigoLightPrimary,
    upgradeEnd = ClassyUpgradePink,
  )

val LocalClassyColors = staticCompositionLocalOf { DarkClassyExtendedColors }
