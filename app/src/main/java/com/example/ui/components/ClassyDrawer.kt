package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.AssignmentTurnedIn
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Computer
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.InstallMobile
import androidx.compose.material.icons.outlined.LibraryBooks
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.outlined.Speed
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.KeyboardArrowUp
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.core.AppLanguage
import com.example.core.AppScreen
import com.example.core.AppStrings
import com.example.core.DrawerSheet
import com.example.core.LayoutAlignment
import com.example.core.SubscriptionTier
import com.example.core.ThemeMode
import com.example.core.gradeLabel
import com.example.ui.MainUiState
import com.example.ui.theme.ClassyIndigoPrimary
import com.example.ui.theme.ClassyThemeTokens

@Composable
fun ClassyDrawerSheet(
  uiState: MainUiState,
  onNavigate: (AppScreen) -> Unit,
  onSelectConversation: (String) -> Unit,
  onDeleteConversation: (String) -> Unit,
  onToggleAccountMenu: () -> Unit,
  onOpenSheet: (DrawerSheet) -> Unit,
  onThemeChange: (ThemeMode) -> Unit,
  onLanguageChange: (AppLanguage) -> Unit,
  onAlignmentChange: (LayoutAlignment) -> Unit,
  onLoginClick: () -> Unit,
  onLogoutClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val strings = uiState.strings
  val extended = ClassyThemeTokens.extended

  ModalDrawerSheet(
    drawerContainerColor = MaterialTheme.colorScheme.surface,
    drawerContentColor = MaterialTheme.colorScheme.onSurface,
    modifier = modifier.width(316.dp).fillMaxHeight(),
  ) {
    Column(
      modifier =
        Modifier
          .fillMaxHeight()
          .statusBarsPadding()
          .navigationBarsPadding()
          .padding(horizontal = 14.dp, vertical = 12.dp)
    ) {
      // Top Brand Header
      Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        ClassyBrandWordmark()
      }

      Spacer(modifier = Modifier.height(10.dp))

      // Scrollable Middle Section: either main nav+conversations or expanded account menu
      Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
        AnimatedContent(
          targetState = uiState.isAccountMenuExpanded,
          label = "drawer_content_switch",
        ) { expanded ->
          if (!expanded) {
            Column(modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState())) {
              DrawerNavItem(
                icon = Icons.Outlined.Home,
                label = strings.chatNav,
                selected = uiState.currentScreen == AppScreen.CHAT,
                onClick = { onNavigate(AppScreen.CHAT) },
                testTag = "drawer_nav_chat",
              )
              DrawerNavItem(
                icon = Icons.Outlined.AssignmentTurnedIn,
                label = strings.examNav,
                selected = uiState.currentScreen == AppScreen.EXAM,
                onClick = { onNavigate(AppScreen.EXAM) },
                testTag = "drawer_nav_exam",
              )
              DrawerNavItem(
                icon = Icons.Outlined.LibraryBooks,
                label = strings.textbookLibraryNav,
                selected = uiState.currentScreen == AppScreen.LIBRARY,
                onClick = { onNavigate(AppScreen.LIBRARY) },
                testTag = "drawer_nav_library",
              )
              DrawerNavItem(
                icon = Icons.Outlined.Description,
                label = strings.notesNav,
                selected = uiState.currentScreen == AppScreen.NOTES,
                onClick = { onNavigate(AppScreen.NOTES) },
                testTag = "drawer_nav_notes",
              )

              Spacer(modifier = Modifier.height(22.dp))

              Text(
                text = strings.conversationsSection,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
              )

              if (uiState.conversations.isEmpty()) {
                Text(
                  text = strings.noConversationsYet,
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.72f),
                  modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                )
              } else {
                uiState.conversations.forEach { conv ->
                  val isCurrent =
                    uiState.currentScreen == AppScreen.CHAT &&
                      uiState.activeConversationId == conv.id
                  Row(
                    modifier =
                      Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(
                          if (isCurrent) extended.activeNavPill.copy(alpha = 0.65f)
                          else Color.Transparent
                        )
                        .clickable { onSelectConversation(conv.id) }
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                  ) {
                    Icon(
                      imageVector = Icons.Outlined.ChatBubbleOutline,
                      contentDescription = null,
                      tint = MaterialTheme.colorScheme.onSurfaceVariant,
                      modifier = Modifier.size(18.dp),
                    )
                    Text(
                      text = conv.title,
                      style = MaterialTheme.typography.bodyMedium,
                      color = MaterialTheme.colorScheme.onSurface,
                      maxLines = 1,
                      overflow = TextOverflow.Ellipsis,
                      modifier = Modifier.weight(1f),
                    )
                    IconButton(
                      onClick = { onDeleteConversation(conv.id) },
                      modifier = Modifier.size(28.dp),
                    ) {
                      Icon(
                        imageVector = Icons.Outlined.DeleteOutline,
                        contentDescription = strings.deleteNote,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                        modifier = Modifier.size(16.dp),
                      )
                    }
                  }
                }
              }
            }
          } else {
            // Expanded Account & Settings Menu Card (matches photo_5)
            Surface(
              shape = RoundedCornerShape(22.dp),
              color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
              border = BorderStroke(1.dp, extended.cardBorder),
              modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()),
            ) {
              Column(modifier = Modifier.padding(12.dp)) {
                AccountMenuRow(
                  icon = Icons.Outlined.Speed,
                  label = strings.myUsage,
                  onClick = { onOpenSheet(DrawerSheet.USAGE) },
                  testTag = "drawer_usage_row",
                )
                AccountMenuRow(
                  icon = Icons.Outlined.AutoAwesome,
                  label = strings.buySubscription,
                  trailingBadge = strings.upgradeBadge,
                  onClick = { onOpenSheet(DrawerSheet.SUBSCRIPTION) },
                  testTag = "drawer_subscription_row",
                )
                AccountMenuRow(
                  icon = Icons.Outlined.AccountBalanceWallet,
                  label = strings.walletAndInvite,
                  onClick = { onOpenSheet(DrawerSheet.WALLET) },
                  testTag = "drawer_wallet_row",
                )
                AccountMenuRow(
                  icon = Icons.Outlined.Tune,
                  label = strings.settingsAndAcademicProfile,
                  onClick = { onOpenSheet(DrawerSheet.PROFILE_SETTINGS) },
                  testTag = "drawer_profile_row",
                )
                AccountMenuRow(
                  icon = Icons.Outlined.LibraryBooks,
                  label = strings.textbookLibraryNav,
                  onClick = { onNavigate(AppScreen.LIBRARY) },
                  testTag = "drawer_library_shortcut",
                )

                HorizontalDivider(
                  color = extended.subtleDivider,
                  modifier = Modifier.padding(vertical = 8.dp),
                )

                // Theme Segmented Switch
                DrawerSegmentedRow(
                  options =
                    listOf(
                      Triple(ThemeMode.LIGHT, strings.themeLight, Icons.Outlined.LightMode),
                      Triple(ThemeMode.DARK, strings.themeDark, Icons.Outlined.DarkMode),
                      Triple(ThemeMode.AUTO, strings.themeAuto, Icons.Outlined.Computer),
                    ),
                  selected = uiState.themeMode,
                  onSelect = onThemeChange,
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Language Segmented Switch
                DrawerSegmentedRow(
                  options =
                    listOf(
                      Triple(AppLanguage.FA, strings.langPersian, null),
                      Triple(AppLanguage.EN, strings.langEnglish, null),
                    ),
                  selected = uiState.language,
                  onSelect = onLanguageChange,
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Layout Alignment Segmented Switch
                DrawerSegmentedRow(
                  options =
                    listOf(
                      Triple(LayoutAlignment.AUTO, strings.alignAuto, null),
                      Triple(LayoutAlignment.RTL, strings.alignRtl, null),
                      Triple(LayoutAlignment.LTR, strings.alignLtr, null),
                    ),
                  selected = uiState.alignment,
                  onSelect = onAlignmentChange,
                )

                HorizontalDivider(
                  color = extended.subtleDivider,
                  modifier = Modifier.padding(vertical = 8.dp),
                )

                AccountMenuRow(
                  icon = Icons.Outlined.InstallMobile,
                  label = strings.appAndApiConfig,
                  onClick = { onOpenSheet(DrawerSheet.SERVER_CONFIG) },
                  testTag = "drawer_server_config_row",
                )

                if (uiState.isLoggedIn) {
                  AccountMenuRow(
                    icon = Icons.AutoMirrored.Rounded.Logout,
                    label = strings.logout,
                    tint = extended.dangerText,
                    onClick = onLogoutClick,
                    testTag = "drawer_logout_row",
                  )
                } else {
                  AccountMenuRow(
                    icon = Icons.AutoMirrored.Rounded.Logout,
                    label = strings.loginOrSignup,
                    tint = MaterialTheme.colorScheme.primary,
                    onClick = onLoginClick,
                    testTag = "drawer_login_row",
                  )
                }
              }
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(10.dp))

      // Bottom Sticky Upgrade Card
      Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
        border = BorderStroke(1.dp, extended.cardBorder),
        modifier =
          Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable { onOpenSheet(DrawerSheet.SUBSCRIPTION) }
            .testTag("drawer_upgrade_card"),
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Icon(
            imageVector = Icons.Outlined.StarOutline,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = strings.upgradeToPlus,
              style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
              color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
              text = strings.moreFeatures,
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
          Icon(
            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }

      Spacer(modifier = Modifier.height(8.dp))

      // User Profile Toggle Card
      val planText =
        when (uiState.user.planTier) {
          SubscriptionTier.FREE -> strings.freePlanBadge
          SubscriptionTier.PLUS -> strings.plusPlanBadge
          SubscriptionTier.PRO -> strings.proPlanBadge
        }

      Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
        border = BorderStroke(1.dp, extended.cardBorder),
        modifier =
          Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onToggleAccountMenu)
            .testTag("drawer_profile_toggle_card"),
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Box(
            modifier =
              Modifier.size(40.dp).background(ClassyIndigoPrimary, shape = CircleShape),
            contentAlignment = Alignment.Center,
          ) {
            val initial =
              if (uiState.isLoggedIn) uiState.user.name.firstOrNull()?.uppercaseChar()?.toString() ?: "C"
              else "G"
            Text(
              text = initial,
              style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
              color = Color.White,
            )
          }

          Column(modifier = Modifier.weight(1f)) {
            Text(
              text =
                if (uiState.isLoggedIn) uiState.user.name
                else if (uiState.language == AppLanguage.FA) "کاربر مهمان" else "Guest",
              style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
              color = MaterialTheme.colorScheme.onSurface,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
            Text(
              text = gradeLabel(uiState.user.gradeId, uiState.language),
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }

          Surface(
            shape = RoundedCornerShape(50),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, extended.cardBorder),
          ) {
            Text(
              text = planText,
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            )
          }

          Icon(
            imageVector =
              if (uiState.isAccountMenuExpanded) Icons.Rounded.KeyboardArrowDown
              else Icons.Rounded.KeyboardArrowUp,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }
    }
  }
}

@Composable
private fun DrawerNavItem(
  icon: ImageVector,
  label: String,
  selected: Boolean,
  onClick: () -> Unit,
  testTag: String,
) {
  val extended = ClassyThemeTokens.extended
  Surface(
    shape = RoundedCornerShape(24.dp),
    color = if (selected) extended.activeNavPill else Color.Transparent,
    modifier =
      Modifier
        .fillMaxWidth()
        .padding(vertical = 2.dp)
        .clip(RoundedCornerShape(24.dp))
        .clickable(onClick = onClick)
        .testTag(testTag),
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint =
          if (selected) MaterialTheme.colorScheme.onSurface
          else MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.size(21.dp),
      )
      Text(
        text = label,
        style =
          MaterialTheme.typography.titleSmall.copy(
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
          ),
        color =
          if (selected) MaterialTheme.colorScheme.onSurface
          else MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
  }
}

@Composable
private fun AccountMenuRow(
  icon: ImageVector,
  label: String,
  onClick: () -> Unit,
  testTag: String,
  trailingBadge: String? = null,
  tint: Color = MaterialTheme.colorScheme.onSurface,
) {
  Row(
    modifier =
      Modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(12.dp))
        .clickable(onClick = onClick)
        .padding(horizontal = 10.dp, vertical = 10.dp)
        .testTag(testTag),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(12.dp),
  ) {
    Icon(
      imageVector = icon,
      contentDescription = null,
      tint = if (tint == MaterialTheme.colorScheme.onSurface) MaterialTheme.colorScheme.onSurfaceVariant else tint,
      modifier = Modifier.size(20.dp),
    )
    Text(
      text = label,
      style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
      color = tint,
      modifier = Modifier.weight(1f),
    )
    if (trailingBadge != null) {
      ClassyGradientBadge(text = trailingBadge)
    }
  }
}

@Composable
private fun <T> DrawerSegmentedRow(
  options: List<Triple<T, String, ImageVector?>>,
  selected: T,
  onSelect: (T) -> Unit,
) {
  val extended = ClassyThemeTokens.extended
  Surface(
    shape = RoundedCornerShape(14.dp),
    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f),
    border = BorderStroke(1.dp, extended.cardBorder),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Row(
      modifier = Modifier.padding(3.dp),
      horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      options.forEach { (value, label, icon) ->
        val isSelected = value == selected
        Surface(
          shape = RoundedCornerShape(11.dp),
          color = if (isSelected) extended.activeNavPill else Color.Transparent,
          modifier =
            Modifier
              .weight(1f)
              .clip(RoundedCornerShape(11.dp))
              .clickable { onSelect(value) },
        ) {
          Row(
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            if (icon != null) {
              Icon(
                imageVector = icon,
                contentDescription = null,
                tint =
                  if (isSelected) MaterialTheme.colorScheme.onSurface
                  else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(14.dp),
              )
              Spacer(modifier = Modifier.width(4.dp))
            }
            Text(
              text = label,
              style =
                MaterialTheme.typography.labelSmall.copy(
                  fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                ),
              color =
                if (isSelected) MaterialTheme.colorScheme.onSurface
                else MaterialTheme.colorScheme.onSurfaceVariant,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
          }
        }
      }
    }
  }
}
