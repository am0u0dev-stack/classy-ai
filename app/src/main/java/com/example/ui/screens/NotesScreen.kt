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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.PushPin
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.PushPin
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.core.AppStrings
import com.example.core.StudyNote
import com.example.ui.MainUiState
import com.example.ui.components.ClassyPrimaryPillButton
import com.example.ui.theme.ClassyIndigoPrimary
import com.example.ui.theme.ClassyThemeTokens

@Composable
fun NotesScreen(
  uiState: MainUiState,
  onSearchChange: (String) -> Unit,
  onOpenNoteEditor: (StudyNote?) -> Unit,
  onCloseNoteEditor: () -> Unit,
  onSaveNote: (title: String, content: String, bookTitle: String) -> Unit,
  onTogglePin: (String) -> Unit,
  onDeleteNote: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val strings = uiState.strings
  val extended = ClassyThemeTokens.extended

  val filteredNotes =
    remember(uiState.notes, uiState.notesSearchQuery) {
      val q = uiState.notesSearchQuery.trim()
      if (q.isEmpty()) uiState.notes
      else {
        uiState.notes.filter {
          it.title.contains(q, ignoreCase = true) ||
            it.content.contains(q, ignoreCase = true) ||
            it.bookTitle.contains(q, ignoreCase = true)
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
            text = strings.notesTitle,
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onBackground,
          )
          Text(
            text = strings.notesSubtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }

      item {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          OutlinedTextField(
            value = uiState.notesSearchQuery,
            onValueChange = onSearchChange,
            placeholder = {
              Text(
                text = strings.searchNotesPlaceholder,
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
            singleLine = true,
            shape = RoundedCornerShape(24.dp),
            colors =
              OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = extended.cardBorder,
                focusedContainerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f),
                unfocusedContainerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f),
              ),
            modifier = Modifier.weight(1f).testTag("notes_search_input"),
          )

          ClassyPrimaryPillButton(
            text = strings.newNoteCta,
            onClick = { onOpenNoteEditor(null) },
            leadingIcon = {
              Icon(
                imageVector = Icons.Rounded.Add,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(18.dp),
              )
            },
            modifier = Modifier.testTag("notes_new_button"),
          )
        }
      }

      if (filteredNotes.isEmpty()) {
        item {
          Column(
            modifier = Modifier.fillMaxWidth().padding(vertical = 40.dp),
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
                  imageVector = Icons.Outlined.Description,
                  contentDescription = null,
                  tint = ClassyIndigoPrimary,
                  modifier = Modifier.size(30.dp),
                )
              }
            }
            Text(
              text = strings.noNotesTitle,
              style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            )
            Text(
              text = strings.noNotesSubtitle,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              textAlign = TextAlign.Center,
            )
          }
        }
      } else {
        items(filteredNotes, key = { it.id }) { note ->
          Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
            border =
              BorderStroke(
                1.dp,
                if (note.isPinned) MaterialTheme.colorScheme.primary.copy(alpha = 0.7f)
                else extended.cardBorder,
              ),
            modifier =
              Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .clickable { onOpenNoteEditor(note) }
                .testTag("note_card_${note.id}"),
          ) {
            Column(
              modifier = Modifier.padding(16.dp),
              verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                Text(
                  text = note.title,
                  style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                  color = MaterialTheme.colorScheme.onSurface,
                  modifier = Modifier.weight(1f),
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis,
                )
                Row {
                  IconButton(
                    onClick = { onTogglePin(note.id) },
                    modifier = Modifier.size(34.dp),
                  ) {
                    Icon(
                      imageVector =
                        if (note.isPinned) Icons.Rounded.PushPin else Icons.Outlined.PushPin,
                      contentDescription = "Pin",
                      tint =
                        if (note.isPinned) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.onSurfaceVariant,
                      modifier = Modifier.size(18.dp),
                    )
                  }
                  IconButton(
                    onClick = { onDeleteNote(note.id) },
                    modifier = Modifier.size(34.dp),
                  ) {
                    Icon(
                      imageVector = Icons.Outlined.DeleteOutline,
                      contentDescription = strings.deleteNote,
                      tint = extended.dangerText,
                      modifier = Modifier.size(18.dp),
                    )
                  }
                }
              }

              Text(
                text = note.content,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 4,
                overflow = TextOverflow.Ellipsis,
              )

              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                if (note.bookTitle.isNotBlank()) {
                  Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                  ) {
                    Text(
                      text = note.bookTitle,
                      style = MaterialTheme.typography.labelSmall,
                      color = MaterialTheme.colorScheme.primary,
                      modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    )
                  }
                } else {
                  Spacer(modifier = Modifier.size(1.dp))
                }
                Text(
                  text = note.updatedAtLabel,
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }
          }
        }
      }

      item { Spacer(modifier = Modifier.height(16.dp)) }
    }
  }

  if (uiState.showNoteEditor) {
    NoteEditorDialog(
      editingNote = uiState.editingNote,
      strings = strings,
      onDismiss = onCloseNoteEditor,
      onSave = onSaveNote,
    )
  }
}

@Composable
private fun NoteEditorDialog(
  editingNote: StudyNote?,
  strings: AppStrings,
  onDismiss: () -> Unit,
  onSave: (title: String, content: String, bookTitle: String) -> Unit,
) {
  var title by remember(editingNote) { mutableStateOf(editingNote?.title.orEmpty()) }
  var content by remember(editingNote) { mutableStateOf(editingNote?.content.orEmpty()) }
  var bookTitle by remember(editingNote) { mutableStateOf(editingNote?.bookTitle.orEmpty()) }
  val extended = ClassyThemeTokens.extended

  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false),
  ) {
    Surface(
      shape = RoundedCornerShape(24.dp),
      color = MaterialTheme.colorScheme.surface,
      border = BorderStroke(1.dp, extended.cardBorder),
      modifier = Modifier.padding(horizontal = 16.dp).widthIn(max = 500.dp).fillMaxWidth(),
    ) {
      Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = strings.newNoteCta,
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
          )
          IconButton(onClick = onDismiss) {
            Icon(Icons.Rounded.Close, contentDescription = strings.close)
          }
        }

        OutlinedTextField(
          value = title,
          onValueChange = { title = it },
          placeholder = { Text(strings.noteTitleHint) },
          singleLine = true,
          shape = RoundedCornerShape(14.dp),
          modifier = Modifier.fillMaxWidth().testTag("note_editor_title"),
        )

        OutlinedTextField(
          value = bookTitle,
          onValueChange = { bookTitle = it },
          label = { Text(strings.relatedBookLabel) },
          singleLine = true,
          shape = RoundedCornerShape(14.dp),
          modifier = Modifier.fillMaxWidth(),
        )

        OutlinedTextField(
          value = content,
          onValueChange = { content = it },
          placeholder = { Text(strings.noteContentHint) },
          minLines = 5,
          shape = RoundedCornerShape(14.dp),
          modifier = Modifier.fillMaxWidth().testTag("note_editor_content"),
        )

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          OutlinedButton(onClick = onDismiss, modifier = Modifier.weight(1f)) {
            Text(strings.cancel)
          }
          Button(
            onClick = { onSave(title, content, bookTitle) },
            enabled = title.isNotBlank() || content.isNotBlank(),
            modifier = Modifier.weight(1f).testTag("note_editor_save"),
          ) {
            Text(strings.saveNote)
          }
        }
      }
    }
  }
}
