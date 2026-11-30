package com.example.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.outlined.AssignmentTurnedIn
import androidx.compose.material.icons.outlined.BookmarkAdd
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.LibraryBooks
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Psychology
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material.icons.rounded.AttachFile
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.core.AppLanguage
import com.example.core.AppScreen
import com.example.core.AppStrings
import com.example.core.ChatMessage
import com.example.ui.MainUiState
import com.example.ui.components.ClassyCapEmblem
import com.example.ui.theme.ClassyIndigoPrimary
import com.example.ui.theme.ClassyThemeTokens
import java.util.Calendar

@Composable
fun ChatScreen(
  uiState: MainUiState,
  onInputChanged: (String) -> Unit,
  onToggleThinking: () -> Unit,
  onAttachImage: (String?) -> Unit,
  onSend: () -> Unit,
  onNavigateScreen: (AppScreen) -> Unit,
  onSaveToNotes: (ChatMessage) -> Unit,
  onClearBookHint: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val strings = uiState.strings
  val activeConversation = uiState.activeConversation
  val photoPickerLauncher =
    rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
      if (uri != null) {
        onAttachImage(uri.toString())
      }
    }

  val listState = rememberLazyListState()
  LaunchedEffect(activeConversation?.messages?.size, uiState.isAiResponding) {
    val count = activeConversation?.messages?.size ?: 0
    if (count > 0) {
      listState.animateScrollToItem(count - 1)
    }
  }

  Column(
    modifier = modifier.fillMaxSize().navigationBarsPadding().imePadding(),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    if (activeConversation == null || activeConversation.messages.isEmpty()) {
      // Hero Welcome View (matches photo_2_..._568b7697 & photo_1_..._44e2c4d6)
      Box(
        modifier = Modifier.weight(1f).fillMaxWidth().padding(horizontal = 20.dp),
        contentAlignment = Alignment.Center,
      ) {
        Column(
          horizontalAlignment = Alignment.CenterHorizontally,
          modifier = Modifier.widthIn(max = 560.dp).fillMaxWidth(),
        ) {
          ClassyCapEmblem(size = 84.dp, showGlow = true)
          Spacer(modifier = Modifier.height(6.dp))

          val greeting =
            if (!uiState.isLoggedIn) {
              strings.guestGreeting
            } else {
              val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
              val prefix =
                when {
                  hour < 12 -> strings.morningGreetingPrefix
                  hour < 17 -> strings.noonGreetingPrefix
                  else -> strings.eveningGreetingPrefix
                }
              "$prefix${uiState.user.name}"
            }

          Text(
            text = greeting,
            style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center,
          )

          Spacer(modifier = Modifier.height(8.dp))

          Text(
            text = strings.askAnyTextbookQuestion,
            style = MaterialTheme.typography.titleMedium,
            color = ClassyThemeTokens.extended.subtitleViolet,
            textAlign = TextAlign.Center,
          )

          if (uiState.chatBookHint != null) {
            Spacer(modifier = Modifier.height(12.dp))
            Surface(
              shape = RoundedCornerShape(50),
              color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
              border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)),
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Icon(
                  imageVector = Icons.Outlined.MenuBook,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.size(16.dp),
                )
                Text(
                  text =
                    if (uiState.language == AppLanguage.FA) uiState.chatBookHint.title
                    else uiState.chatBookHint.titleEn,
                  style = MaterialTheme.typography.labelMedium,
                  color = MaterialTheme.colorScheme.onSurface,
                )
                Icon(
                  imageVector = Icons.Rounded.Close,
                  contentDescription = strings.close,
                  tint = MaterialTheme.colorScheme.onSurfaceVariant,
                  modifier = Modifier.size(16.dp).clickable(onClick = onClearBookHint),
                )
              }
            }
          }

          Spacer(modifier = Modifier.height(26.dp))

          ChatComposerPill(
            text = uiState.chatInput,
            isThinkingMode = uiState.isThinkingMode,
            attachedImageUri = uiState.attachedImageUri,
            isSending = uiState.isAiResponding,
            showThinkChip = uiState.isLoggedIn,
            showAttachButton = uiState.isLoggedIn,
            strings = strings,
            onTextChange = onInputChanged,
            onToggleThinking = onToggleThinking,
            onPickImage = {
              photoPickerLauncher.launch(
                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
              )
            },
            onRemoveImage = { onAttachImage(null) },
            onSend = onSend,
          )

          Spacer(modifier = Modifier.height(22.dp))

          // Quick Action Row (matches photo_2_..._568b7697)
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            HeroQuickAction(
              icon = Icons.Outlined.AssignmentTurnedIn,
              label = strings.examNav,
              onClick = { onNavigateScreen(AppScreen.EXAM) },
              testTag = "hero_quick_exam",
            )
            HeroQuickAction(
              icon = Icons.Outlined.LibraryBooks,
              label = strings.textbookLibraryNav,
              onClick = { onNavigateScreen(AppScreen.LIBRARY) },
              testTag = "hero_quick_library",
            )
            HeroQuickAction(
              icon = Icons.Outlined.Description,
              label = strings.notesNav,
              onClick = { onNavigateScreen(AppScreen.NOTES) },
              testTag = "hero_quick_notes",
            )
          }
        }
      }

      // Bottom Trust Footer
      TrustFooter(text = strings.answersFromOfficialTextbooks)
    } else {
      // Active Conversation Messages + Sticky Bottom Composer
      LazyColumn(
        state = listState,
        modifier = Modifier.weight(1f).fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        items(activeConversation.messages, key = { it.id }) { msg ->
          ChatMessageItem(
            message = msg,
            strings = strings,
            onSaveToNotes = { onSaveToNotes(msg) },
          )
        }

        if (uiState.isAiResponding) {
          item(key = "ai_loading") {
            ThinkingOrLoadingRow(
              isThinking = uiState.isThinkingMode,
              strings = strings,
            )
          }
        }
      }

      Box(
        modifier =
          Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        contentAlignment = Alignment.Center,
      ) {
        ChatComposerPill(
          text = uiState.chatInput,
          isThinkingMode = uiState.isThinkingMode,
          attachedImageUri = uiState.attachedImageUri,
          isSending = uiState.isAiResponding,
          showThinkChip = true,
          showAttachButton = true,
          strings = strings,
          onTextChange = onInputChanged,
          onToggleThinking = onToggleThinking,
          onPickImage = {
            photoPickerLauncher.launch(
              PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
            )
          },
          onRemoveImage = { onAttachImage(null) },
          onSend = onSend,
          modifier = Modifier.widthIn(max = 600.dp),
        )
      }
    }
  }
}

@Composable
private fun ChatComposerPill(
  text: String,
  isThinkingMode: Boolean,
  attachedImageUri: String?,
  isSending: Boolean,
  showThinkChip: Boolean,
  showAttachButton: Boolean,
  strings: AppStrings,
  onTextChange: (String) -> Unit,
  onToggleThinking: () -> Unit,
  onPickImage: () -> Unit,
  onRemoveImage: () -> Unit,
  onSend: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = ClassyThemeTokens.extended

  Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
    if (attachedImageUri != null) {
      Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceVariant,
        border = BorderStroke(1.dp, extended.cardBorder),
      ) {
        Row(
          modifier = Modifier.padding(8.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          AsyncImage(
            model = attachedImageUri,
            contentDescription = strings.attachedImageLabel,
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(44.dp).clip(RoundedCornerShape(10.dp)),
          )
          Text(
            text = strings.attachedImageLabel,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f),
          )
          IconButton(onClick = onRemoveImage, modifier = Modifier.size(32.dp)) {
            Icon(
              imageVector = Icons.Rounded.Close,
              contentDescription = strings.removeAttachment,
              modifier = Modifier.size(18.dp),
            )
          }
        }
      }
    }

    Surface(
      shape = RoundedCornerShape(30.dp),
      color = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
      border = BorderStroke(1.2.dp, extended.cardBorder),
      tonalElevation = 4.dp,
      modifier = Modifier.fillMaxWidth(),
    ) {
      Row(
        modifier = Modifier.padding(horizontal = 8.dp, vertical = 7.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        if (showAttachButton) {
          IconButton(
            onClick = onPickImage,
            modifier = Modifier.size(40.dp).testTag("chat_attach_image_button"),
          ) {
            Icon(
              imageVector = Icons.Rounded.AttachFile,
              contentDescription = strings.attachedImageLabel,
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.size(20.dp),
            )
          }
        } else {
          Spacer(modifier = Modifier.width(10.dp))
        }

        Box(
          modifier = Modifier.weight(1f).padding(vertical = 6.dp),
          contentAlignment = Alignment.CenterStart,
        ) {
          if (text.isEmpty()) {
            Text(
              text = strings.inputPlaceholder,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.72f),
              maxLines = 1,
            )
          }
          BasicTextField(
            value = text,
            onValueChange = onTextChange,
            textStyle =
              MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSurface),
            cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
            maxLines = 4,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
            keyboardActions = KeyboardActions(onSend = { onSend() }),
            modifier = Modifier.fillMaxWidth().testTag("chat_text_input"),
          )
        }

        if (showThinkChip) {
          Surface(
            shape = RoundedCornerShape(50),
            color =
              if (isThinkingMode) MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
              else Color.Transparent,
            border =
              BorderStroke(
                1.dp,
                if (isThinkingMode) MaterialTheme.colorScheme.primary else extended.cardBorder,
              ),
            modifier =
              Modifier
                .clip(RoundedCornerShape(50))
                .clickable(onClick = onToggleThinking)
                .testTag("chat_thinking_toggle"),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              if (isThinkingMode) {
                Icon(
                  imageVector = Icons.Outlined.Psychology,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.size(15.dp),
                )
              }
              Text(
                text = strings.thinkingLabel,
                style = MaterialTheme.typography.labelMedium,
                color =
                  if (isThinkingMode) MaterialTheme.colorScheme.primary
                  else MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        }

        val canSend = (text.isNotBlank() || attachedImageUri != null) && !isSending
        Surface(
          shape = CircleShape,
          color =
            if (canSend) ClassyIndigoPrimary else ClassyIndigoPrimary.copy(alpha = 0.5f),
          modifier =
            Modifier
              .size(44.dp)
              .clip(CircleShape)
              .clickable(enabled = canSend, onClick = onSend)
              .testTag("chat_send_button"),
        ) {
          Box(contentAlignment = Alignment.Center) {
            if (isSending) {
              CircularProgressIndicator(
                modifier = Modifier.size(18.dp),
                strokeWidth = 2.dp,
                color = Color.White,
              )
            } else {
              Icon(
                imageVector = Icons.AutoMirrored.Rounded.Send,
                contentDescription = "Send",
                tint = Color.White,
                modifier = Modifier.size(19.dp),
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun HeroQuickAction(
  icon: ImageVector,
  label: String,
  onClick: () -> Unit,
  testTag: String,
) {
  Row(
    modifier =
      Modifier
        .clip(RoundedCornerShape(14.dp))
        .clickable(onClick = onClick)
        .padding(horizontal = 10.dp, vertical = 8.dp)
        .testTag(testTag),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(6.dp),
  ) {
    Icon(
      imageVector = icon,
      contentDescription = null,
      tint = MaterialTheme.colorScheme.onSurfaceVariant,
      modifier = Modifier.size(18.dp),
    )
    Text(
      text = label,
      style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
  }
}

@Composable
private fun TrustFooter(text: String) {
  val extended = ClassyThemeTokens.extended
  Row(
    modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 18.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(10.dp),
  ) {
    HorizontalDivider(color = extended.subtleDivider, modifier = Modifier.weight(1f))
    Icon(
      imageVector = Icons.Outlined.VerifiedUser,
      contentDescription = null,
      tint = MaterialTheme.colorScheme.primary,
      modifier = Modifier.size(17.dp),
    )
    Text(
      text = text,
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
    HorizontalDivider(color = extended.subtleDivider, modifier = Modifier.weight(1f))
  }
}

@Composable
private fun ChatMessageItem(
  message: ChatMessage,
  strings: AppStrings,
  onSaveToNotes: () -> Unit,
) {
  val extended = ClassyThemeTokens.extended
  var showThinkingDetails by remember { mutableStateOf(false) }

  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = if (message.isFromUser) Arrangement.End else Arrangement.Start,
  ) {
    Surface(
      shape =
        RoundedCornerShape(
          topStart = 20.dp,
          topEnd = 20.dp,
          bottomStart = if (message.isFromUser) 20.dp else 6.dp,
          bottomEnd = if (message.isFromUser) 6.dp else 20.dp,
        ),
      color = if (message.isFromUser) extended.userChatBubble else extended.aiChatBubble,
      border = if (message.isFromUser) null else BorderStroke(1.dp, extended.cardBorder),
      modifier = Modifier.widthIn(max = 340.dp),
    ) {
      Column(
        modifier = Modifier.padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        if (message.imageUri != null) {
          AsyncImage(
            model = message.imageUri,
            contentDescription = strings.attachedImageLabel,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxWidth().height(150.dp).clip(RoundedCornerShape(12.dp)),
          )
        }

        if (!message.isFromUser && message.usedThinking && !message.thinkingSummary.isNullOrBlank()) {
          Surface(
            shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
            modifier =
              Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .clickable { showThinkingDetails = !showThinkingDetails },
          ) {
            Column(modifier = Modifier.padding(10.dp)) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Icon(
                  imageVector = Icons.Outlined.Psychology,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.size(16.dp),
                )
                Text(
                  text = strings.thinkingProcessTitle,
                  style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                  color = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.weight(1f),
                )
                Icon(
                  imageVector =
                    if (showThinkingDetails) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.size(18.dp),
                )
              }
              AnimatedVisibility(visible = showThinkingDetails) {
                Text(
                  text = message.thinkingSummary,
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                  modifier = Modifier.padding(top = 6.dp),
                )
              }
            }
          }
        }

        Text(
          text = message.text,
          style = MaterialTheme.typography.bodyMedium,
          color = if (message.isFromUser) Color.White else MaterialTheme.colorScheme.onSurface,
        )

        if (!message.isFromUser) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            if (message.citedBookTitle != null) {
              Surface(
                shape = RoundedCornerShape(50),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
              ) {
                Text(
                  text = "${message.citedBookTitle} · ${message.citedPages.orEmpty()}",
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                )
              }
            } else {
              Spacer(modifier = Modifier.width(1.dp))
            }

            TextButton(
              onClick = onSaveToNotes,
              contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
            ) {
              Icon(
                imageVector = Icons.Outlined.BookmarkAdd,
                contentDescription = null,
                modifier = Modifier.size(16.dp),
              )
              Spacer(modifier = Modifier.width(4.dp))
              Text(text = strings.saveToNotes, style = MaterialTheme.typography.labelSmall)
            }
          }
        }
      }
    }
  }
}

@Composable
private fun ThinkingOrLoadingRow(isThinking: Boolean, strings: AppStrings) {
  val extended = ClassyThemeTokens.extended
  Surface(
    shape = RoundedCornerShape(18.dp),
    color = extended.aiChatBubble,
    border = BorderStroke(1.dp, extended.cardBorder),
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
      Text(
        text = if (isThinking) strings.thinkingInProgress else "...",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
  }
}
