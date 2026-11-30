package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AssignmentTurnedIn
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.LibraryBooks
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.core.AppLanguage
import com.example.core.AppStrings
import com.example.core.Textbook
import com.example.core.gradeLabel
import com.example.core.toLocalizedDigits
import com.example.core.toLocalizedString
import com.example.ui.MainUiState
import com.example.ui.components.ClassyPrimaryPillButton
import com.example.ui.theme.ClassyIndigoPrimary
import com.example.ui.theme.ClassyThemeTokens

@Composable
fun LibraryScreen(
  uiState: MainUiState,
  onSelectTab: (Int) -> Unit,
  onSearchChange: (String) -> Unit,
  onStudyBook: (Textbook) -> Unit,
  onCloseBookReader: () -> Unit,
  onAskAboutBook: (Textbook) -> Unit,
  onExamFromBook: (Textbook) -> Unit,
  onShowAddPersonalBook: (Boolean) -> Unit,
  onAddPersonalBook: (title: String, subject: String, pages: Int) -> Unit,
  onRemovePersonalBook: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val strings = uiState.strings
  val lang = uiState.language
  val extended = ClassyThemeTokens.extended

  val filteredBooks =
    remember(uiState.books, uiState.librarySearchQuery) {
      val q = uiState.librarySearchQuery.trim()
      if (q.isEmpty()) uiState.books
      else {
        uiState.books.filter {
          it.title.contains(q, ignoreCase = true) ||
            it.titleEn.contains(q, ignoreCase = true) ||
            it.code.contains(q, ignoreCase = true) ||
            it.lessons.any { l -> l.title.contains(q, ignoreCase = true) }
        }
      }
    }

  Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    LazyColumn(
      modifier = Modifier.widthIn(max = 600.dp).fillMaxSize().navigationBarsPadding(),
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      item {
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
          Text(
            text = strings.libraryTitle,
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onBackground,
          )
          Text(
            text = strings.librarySubtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }

      // Segmented Tabs (Official Textbooks | Personal Library)
      item {
        Surface(
          shape = RoundedCornerShape(22.dp),
          color = MaterialTheme.colorScheme.surface.copy(alpha = 0.75f),
          border = BorderStroke(1.dp, extended.cardBorder),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Row(
            modifier = Modifier.padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            listOf(
                0 to strings.officialTextbooksTab,
                1 to strings.personalLibraryTab,
              )
              .forEach { (idx, label) ->
                val selected = uiState.libraryTabIndex == idx
                Surface(
                  shape = RoundedCornerShape(18.dp),
                  color = if (selected) extended.activeNavPill else Color.Transparent,
                  modifier =
                    Modifier
                      .weight(1f)
                      .clip(RoundedCornerShape(18.dp))
                      .clickable { onSelectTab(idx) }
                      .testTag("library_tab_$idx"),
                ) {
                  Box(
                    modifier = Modifier.padding(vertical = 11.dp),
                    contentAlignment = Alignment.Center,
                  ) {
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
          }
        }
      }

      if (uiState.libraryTabIndex == 0) {
        // Search Bar
        item {
          OutlinedTextField(
            value = uiState.librarySearchQuery,
            onValueChange = onSearchChange,
            placeholder = {
              Text(
                text = strings.searchBooksPlaceholder,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
              )
            },
            leadingIcon = {
              Icon(
                imageVector = Icons.Rounded.Search,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            },
            trailingIcon = {
              if (uiState.librarySearchQuery.isNotEmpty()) {
                IconButton(onClick = { onSearchChange("") }) {
                  Icon(Icons.Rounded.Close, contentDescription = strings.close)
                }
              }
            },
            singleLine = true,
            shape = RoundedCornerShape(24.dp),
            colors =
              OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = extended.cardBorder,
                focusedContainerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f),
                unfocusedContainerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f),
              ),
            modifier = Modifier.fillMaxWidth().testTag("library_search_input"),
          )
        }

        // Count Header
        item {
          Text(
            text = "${filteredBooks.size.toLocalizedString(lang)}${strings.booksCountSuffix}",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.fillMaxWidth(),
          )
        }

        // Books List (matches photo_4 & photo_5)
        items(filteredBooks, key = { it.id }) { book ->
          Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
              text = if (lang == AppLanguage.FA) book.categoryLabel else book.titleEn,
              style = MaterialTheme.typography.labelLarge,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            Surface(
              shape = RoundedCornerShape(22.dp),
              color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
              border = BorderStroke(1.dp, extended.cardBorder),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
              ) {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                  Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.size(46.dp),
                  ) {
                    Box(contentAlignment = Alignment.Center) {
                      Icon(
                        imageVector = Icons.Outlined.AutoStories,
                        contentDescription = null,
                        tint = ClassyIndigoPrimary,
                        modifier = Modifier.size(22.dp),
                      )
                    }
                  }

                  Column(modifier = Modifier.weight(1f)) {
                    Text(
                      text = if (lang == AppLanguage.FA) book.title else book.titleEn,
                      style =
                        MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                      color = MaterialTheme.colorScheme.onSurface,
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                      text =
                        "${strings.bookCodePrefix}${book.code.toLocalizedDigits(lang)} · ${gradeLabel(book.gradeId, lang)}",
                      style = MaterialTheme.typography.bodySmall,
                      color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                  }
                }

                Row(
                  horizontalArrangement = Arrangement.spacedBy(10.dp),
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Button(
                    onClick = { onStudyBook(book) },
                    shape = RoundedCornerShape(50),
                    colors =
                      ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = Color.White,
                      ),
                    contentPadding = PaddingValues(horizontal = 18.dp, vertical = 10.dp),
                    modifier = Modifier.testTag("study_book_${book.code}"),
                  ) {
                    Text(
                      text = strings.studyBook,
                      style =
                        MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    )
                  }

                  OutlinedButton(
                    onClick = { onExamFromBook(book) },
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.dp, extended.cardBorder),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                    modifier = Modifier.testTag("exam_book_${book.code}"),
                  ) {
                    Icon(
                      imageVector = Icons.Outlined.AssignmentTurnedIn,
                      contentDescription = null,
                      modifier = Modifier.size(17.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                      text = strings.examFromBook,
                      style = MaterialTheme.typography.labelLarge,
                      color = MaterialTheme.colorScheme.onSurface,
                    )
                  }
                }
              }
            }
          }
        }
      } else {
        // Personal Library Tab
        item {
          ClassyPrimaryPillButton(
            text = strings.addPersonalBook,
            onClick = { onShowAddPersonalBook(true) },
            leadingIcon = {
              Icon(Icons.Rounded.Add, contentDescription = null, tint = Color.White)
            },
            modifier = Modifier.fillMaxWidth().testTag("add_personal_book_button"),
          )
        }

        if (uiState.personalBooks.isEmpty()) {
          item {
            Column(
              modifier = Modifier.fillMaxWidth().padding(vertical = 36.dp),
              horizontalAlignment = Alignment.CenterHorizontally,
              verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier.size(64.dp),
              ) {
                Box(contentAlignment = Alignment.Center) {
                  Icon(
                    imageVector = Icons.Outlined.LibraryBooks,
                    contentDescription = null,
                    tint = ClassyIndigoPrimary,
                    modifier = Modifier.size(30.dp),
                  )
                }
              }
              Text(
                text = strings.personalBookEmptyTitle,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
              )
              Text(
                text = strings.personalBookEmptyDesc,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
              )
            }
          }
        } else {
          items(uiState.personalBooks, key = { it.id }) { item ->
            Surface(
              shape = RoundedCornerShape(20.dp),
              color = MaterialTheme.colorScheme.surface,
              border = BorderStroke(1.dp, extended.cardBorder),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
              ) {
                Icon(
                  imageVector = Icons.Outlined.AutoStories,
                  contentDescription = null,
                  tint = ClassyIndigoPrimary,
                )
                Column(modifier = Modifier.weight(1f)) {
                  Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                  )
                  Text(
                    text =
                      "${item.subject} · ${item.pageCount.toLocalizedString(lang)} ${if (lang == AppLanguage.FA) "صفحه" else "pages"}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
                IconButton(onClick = { onRemovePersonalBook(item.id) }) {
                  Icon(
                    imageVector = Icons.Outlined.DeleteOutline,
                    contentDescription = strings.deleteNote,
                    tint = extended.dangerText,
                  )
                }
              }
            }
          }
        }
      }

      item { Spacer(modifier = Modifier.height(16.dp)) }
    }
  }

  // Book Reader Modal
  val readingBook = uiState.readingBook
  if (readingBook != null) {
    BookReaderModal(
      book = readingBook,
      strings = strings,
      language = lang,
      onDismiss = onCloseBookReader,
      onAskAboutBook = { onAskAboutBook(readingBook) },
      onExamFromBook = { onExamFromBook(readingBook) },
    )
  }

  // Add Personal Book Dialog
  if (uiState.showAddPersonalBookDialog) {
    AddPersonalBookDialog(
      strings = strings,
      isFa = lang == AppLanguage.FA,
      onDismiss = { onShowAddPersonalBook(false) },
      onAdd = onAddPersonalBook,
    )
  }
}

@Composable
private fun BookReaderModal(
  book: Textbook,
  strings: AppStrings,
  language: AppLanguage,
  onDismiss: () -> Unit,
  onAskAboutBook: () -> Unit,
  onExamFromBook: () -> Unit,
) {
  val extended = ClassyThemeTokens.extended
  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false),
  ) {
    Surface(
      shape = RoundedCornerShape(26.dp),
      color = MaterialTheme.colorScheme.surface,
      border = BorderStroke(1.dp, extended.cardBorder),
      modifier =
        Modifier
          .padding(horizontal = 16.dp, vertical = 24.dp)
          .widthIn(max = 540.dp)
          .fillMaxWidth(),
    ) {
      Column(
        modifier = Modifier.padding(20.dp).verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = if (language == AppLanguage.FA) book.title else book.titleEn,
              style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
            )
            Text(
              text =
                "${strings.bookCodePrefix}${book.code.toLocalizedDigits(language)} · ${gradeLabel(book.gradeId, language)}",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
          IconButton(onClick = onDismiss) {
            Icon(Icons.Rounded.Close, contentDescription = strings.close)
          }
        }

        HorizontalDivider(color = extended.subtleDivider)

        Text(
          text = strings.chaptersLabel,
          style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
          color = MaterialTheme.colorScheme.primary,
        )

        book.lessons.forEach { lesson ->
          Surface(
            shape = RoundedCornerShape(18.dp),
            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
            border = BorderStroke(1.dp, extended.cardBorder),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(
              modifier = Modifier.padding(14.dp),
              verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Text(
                  text = lesson.title,
                  style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                  modifier = Modifier.weight(1f),
                )
                Text(
                  text =
                    if (language == AppLanguage.FA)
                      "ص ${lesson.pageStart.toLocalizedString(language)}-${lesson.pageEnd.toLocalizedString(language)}"
                    else "p.${lesson.pageStart}-${lesson.pageEnd}",
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.primary,
                )
              }
              Text(
                text = lesson.summary,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface,
              )
              if (lesson.keyPoints.isNotEmpty()) {
                Text(
                  text = strings.keyPointsLabel,
                  style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                lesson.keyPoints.forEach { kp ->
                  Text(
                    text = "• $kp",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
              }
            }
          }
        }

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Button(
            onClick = onAskAboutBook,
            shape = RoundedCornerShape(50),
            modifier = Modifier.weight(1f),
          ) {
            Icon(
              Icons.Outlined.ChatBubbleOutline,
              contentDescription = null,
              modifier = Modifier.size(17.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(strings.askAboutThisBook, style = MaterialTheme.typography.labelLarge)
          }
          OutlinedButton(
            onClick = onExamFromBook,
            shape = RoundedCornerShape(50),
            modifier = Modifier.weight(1f),
          ) {
            Icon(
              Icons.Outlined.AssignmentTurnedIn,
              contentDescription = null,
              modifier = Modifier.size(17.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(strings.examFromBook, style = MaterialTheme.typography.labelLarge)
          }
        }
      }
    }
  }
}

@Composable
private fun AddPersonalBookDialog(
  strings: AppStrings,
  isFa: Boolean,
  onDismiss: () -> Unit,
  onAdd: (title: String, subject: String, pages: Int) -> Unit,
) {
  var title by remember { mutableStateOf("") }
  var subject by remember { mutableStateOf("") }
  var pages by remember { mutableStateOf("24") }
  val extended = ClassyThemeTokens.extended

  Dialog(onDismissRequest = onDismiss) {
    Surface(
      shape = RoundedCornerShape(24.dp),
      color = MaterialTheme.colorScheme.surface,
      border = BorderStroke(1.dp, extended.cardBorder),
    ) {
      Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
          text = strings.addPersonalBook,
          style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
        )
        OutlinedTextField(
          value = title,
          onValueChange = { title = it },
          label = { Text(if (isFa) "نام جزوه یا کتاب" else "Booklet Title") },
          singleLine = true,
          shape = RoundedCornerShape(14.dp),
          modifier = Modifier.fillMaxWidth(),
        )
        OutlinedTextField(
          value = subject,
          onValueChange = { subject = it },
          label = { Text(if (isFa) "درس مرتبط" else "Subject") },
          singleLine = true,
          shape = RoundedCornerShape(14.dp),
          modifier = Modifier.fillMaxWidth(),
        )
        OutlinedTextField(
          value = pages,
          onValueChange = { pages = it.filter { ch -> ch.isDigit() }.take(4) },
          label = { Text(if (isFa) "تعداد صفحات" else "Page Count") },
          singleLine = true,
          shape = RoundedCornerShape(14.dp),
          modifier = Modifier.fillMaxWidth(),
        )
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          OutlinedButton(onClick = onDismiss, modifier = Modifier.weight(1f)) {
            Text(strings.cancel)
          }
          Button(
            onClick = { onAdd(title, subject, pages.toIntOrNull() ?: 24) },
            enabled = title.isNotBlank(),
            modifier = Modifier.weight(1f),
          ) {
            Text(strings.saveNote)
          }
        }
      }
    }
  }
}
