package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.AddComment
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.core.AppStrings
import com.example.core.ThemeMode
import com.example.ui.theme.ClassyIndigoDeep
import com.example.ui.theme.ClassyIndigoGlow
import com.example.ui.theme.ClassyIndigoPrimary
import com.example.ui.theme.ClassyThemeTokens

@Composable
fun ClassyBackdrop(
  modifier: Modifier = Modifier,
  content: @Composable BoxScope.() -> Unit,
) {
  val bg = MaterialTheme.colorScheme.background
  val glowColor = ClassyThemeTokens.extended.glowAmbient

  Box(
    modifier = modifier.fillMaxSize().background(bg)
  ) {
    Canvas(modifier = Modifier.fillMaxSize()) {
      // Top-end subtle organic curve glow (matches classyai.ir background)
      drawCircle(
        brush =
          Brush.radialGradient(
            colors = listOf(glowColor.copy(alpha = 0.85f), Color.Transparent),
            center = Offset(size.width * 0.92f, size.height * 0.04f),
            radius = size.width * 0.65f,
          ),
        radius = size.width * 0.65f,
        center = Offset(size.width * 0.92f, size.height * 0.04f),
      )

      // Bottom-start subtle organic curve glow
      drawCircle(
        brush =
          Brush.radialGradient(
            colors = listOf(glowColor.copy(alpha = 0.72f), Color.Transparent),
            center = Offset(size.width * 0.06f, size.height * 0.94f),
            radius = size.width * 0.72f,
          ),
        radius = size.width * 0.72f,
        center = Offset(size.width * 0.06f, size.height * 0.94f),
      )
    }
    content()
  }
}

@Composable
fun ClassyCapEmblem(
  modifier: Modifier = Modifier,
  size: Dp = 56.dp,
  showGlow: Boolean = true,
) {
  Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
    if (showGlow) {
      Canvas(modifier = Modifier.fillMaxSize()) {
        drawCircle(
          brush =
            Brush.radialGradient(
              colors =
                listOf(
                  ClassyIndigoPrimary.copy(alpha = 0.42f),
                  ClassyIndigoPrimary.copy(alpha = 0.10f),
                  Color.Transparent,
                )
            ),
          radius = this.size.minDimension * 0.75f,
        )
      }
    }
    Icon(
      imageVector = Icons.Rounded.School,
      contentDescription = "Classy",
      tint = ClassyIndigoPrimary,
      modifier = Modifier.size(size * 0.68f),
    )
  }
}

@Composable
fun ClassyBrandWordmark(modifier: Modifier = Modifier) {
  Row(
    modifier = modifier,
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(6.dp),
  ) {
    ClassyCapEmblem(size = 34.dp, showGlow = true)
    Text(
      text = "Classy",
      style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, fontSize = 20.sp),
      color = MaterialTheme.colorScheme.onBackground,
    )
  }
}

@Composable
fun ClassyTopBar(
  isLoggedIn: Boolean,
  screenTitle: String,
  themeMode: ThemeMode,
  strings: AppStrings,
  showNewChatAction: Boolean,
  showBackForGuest: Boolean,
  onLoginClick: () -> Unit,
  onToggleTheme: () -> Unit,
  onOpenDrawer: () -> Unit,
  onNewChatClick: () -> Unit,
  onGuestBack: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = ClassyThemeTokens.extended
  val isDark = themeMode != ThemeMode.LIGHT

  Row(
    modifier =
      modifier
        .fillMaxWidth()
        .statusBarsPadding()
        .padding(horizontal = 16.dp, vertical = 10.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.SpaceBetween,
  ) {
    if (isLoggedIn) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        IconButton(
          onClick = onOpenDrawer,
          modifier = Modifier.minimumInteractiveComponentSize().testTag("drawer_menu_button"),
        ) {
          TwoLineDrawerIcon(tint = MaterialTheme.colorScheme.onBackground)
        }
        Text(
          text = screenTitle,
          style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
          color = MaterialTheme.colorScheme.onBackground,
        )
      }

      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        if (showNewChatAction) {
          Surface(
            shape = CircleShape,
            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
            border = BorderStroke(1.dp, extended.cardBorder),
            modifier =
              Modifier
                .size(42.dp)
                .clip(CircleShape)
                .clickable(onClick = onNewChatClick)
                .testTag("new_chat_top_button"),
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.Outlined.AddComment,
                contentDescription = strings.newChat,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(19.dp),
              )
            }
          }
        }

        ThemeToggleCircle(isDark = isDark, onClick = onToggleTheme)
      }
    } else {
      // Guest Top Bar: No side drawer access until logged in
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        if (showBackForGuest) {
          IconButton(
            onClick = onGuestBack,
            modifier = Modifier.minimumInteractiveComponentSize().testTag("guest_back_button"),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
              contentDescription = strings.chatNav,
              tint = MaterialTheme.colorScheme.onBackground,
            )
          }
        }
        ClassyBrandWordmark()
      }

      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        ThemeToggleCircle(isDark = isDark, onClick = onToggleTheme)
        Button(
          onClick = onLoginClick,
          shape = RoundedCornerShape(24.dp),
          colors =
            ButtonDefaults.buttonColors(
              containerColor = MaterialTheme.colorScheme.primary,
              contentColor = Color.White,
            ),
          contentPadding = PaddingValues(horizontal = 18.dp, vertical = 10.dp),
          modifier = Modifier.minimumInteractiveComponentSize().testTag("login_top_button"),
        ) {
          Text(
            text = strings.loginOrSignup,
            style = MaterialTheme.typography.labelLarge,
          )
        }
      }
    }
  }
}

@Composable
private fun TwoLineDrawerIcon(tint: Color, modifier: Modifier = Modifier) {
  Canvas(modifier = modifier.size(22.dp)) {
    val stroke = 2.dp.toPx()
    val yTop = size.height * 0.36f
    val yBottom = size.height * 0.64f
    drawLine(
      color = tint,
      start = Offset(size.width * 0.12f, yTop),
      end = Offset(size.width * 0.88f, yTop),
      strokeWidth = stroke,
      cap = androidx.compose.ui.graphics.StrokeCap.Round,
    )
    drawLine(
      color = tint,
      start = Offset(size.width * 0.28f, yBottom),
      end = Offset(size.width * 0.88f, yBottom),
      strokeWidth = stroke,
      cap = androidx.compose.ui.graphics.StrokeCap.Round,
    )
  }
}

@Composable
fun ThemeToggleCircle(isDark: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
  val extended = ClassyThemeTokens.extended
  Surface(
    shape = CircleShape,
    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
    border = BorderStroke(1.dp, extended.cardBorder),
    modifier =
      modifier
        .size(44.dp)
        .clip(CircleShape)
        .clickable(onClick = onClick)
        .testTag("theme_toggle_button"),
  ) {
    Box(contentAlignment = Alignment.Center) {
      Icon(
        imageVector = if (isDark) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
        contentDescription = "Toggle theme",
        tint = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier.size(20.dp),
      )
    }
  }
}

@Composable
fun ClassyGradientBadge(text: String, modifier: Modifier = Modifier) {
  val extended = ClassyThemeTokens.extended
  Box(
    modifier =
      modifier
        .background(
          brush = Brush.horizontalGradient(listOf(extended.upgradeStart, extended.upgradeEnd)),
          shape = RoundedCornerShape(50),
        )
        .padding(horizontal = 10.dp, vertical = 3.dp),
    contentAlignment = Alignment.Center,
  ) {
    Text(
      text = text,
      style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
      color = Color.White,
    )
  }
}

@Composable
fun ClassyPrimaryPillButton(
  text: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  enabled: Boolean = true,
  leadingIcon: (@Composable () -> Unit)? = null,
) {
  Button(
    onClick = onClick,
    enabled = enabled,
    shape = RoundedCornerShape(26.dp),
    colors =
      ButtonDefaults.buttonColors(
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = Color.White,
        disabledContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
        disabledContentColor = Color.White.copy(alpha = 0.7f),
      ),
    contentPadding = PaddingValues(horizontal = 22.dp, vertical = 14.dp),
    modifier = modifier.minimumInteractiveComponentSize(),
  ) {
    if (leadingIcon != null) {
      leadingIcon()
      Spacer(modifier = Modifier.width(8.dp))
    }
    Text(text = text, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
  }
}

val ClassyGradientBrush: Brush
  get() = Brush.linearGradient(listOf(ClassyIndigoGlow, ClassyIndigoDeep))
