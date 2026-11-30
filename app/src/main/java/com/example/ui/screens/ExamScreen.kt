package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AssignmentTurnedIn
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.core.AppLanguage
import com.example.core.AppStrings
import com.example.core.CompletedExam
import com.example.core.ExamDifficulty
import com.example.core.ExamQuestion
import com.example.core.QuestionType
import com.example.core.Textbook
import com.example.core.toLocalizedDigits
import com.example.core.toLocalizedString
import com.example.ui.ExamBuilderState
import com.example.ui.MainUiState
import com.example.ui.components.ClassyPrimaryPillButton
import com.example.ui.theme.ClassyIndigoPrimary
import com.example.ui.theme.ClassyThemeTokens

@Composable
fun ExamScreen(
  uiState: MainUiState,
  onSelectBook: (String) -> Unit,
  onToggleLesson: (String) -> Unit,
  onToggleSelectAll: () -> Unit,
  onToggleCustomPageRange: () -> Unit,
  onCustomPageRangeChange: (String, String) -> Unit,
  onAdjustQuestionCount: (mcq: Int, tf: Int, fill: Int, desc: Int) -> Unit,
  onSelectDifficulty: (ExamDifficulty) -> Unit,
  onBuildExam: () -> Unit,
  onAnswerQuestion: (questionId: String, answer: String) -> Unit,
  onSelectQuestionIndex: (Int) -> Unit,
  onSubmitExam: () -> Unit,
  onCloseActiveExam: () -> Unit,
  onOpenHistoryExam: (CompletedExam) -> Unit,
  modifier: Modifier = Modifier,
) {
  val eb = uiState.examBuilder

  // If user is currently taking or reviewing an exam, show the interactive Exam Session view
  if (eb.activeExamQuestions.isNotEmpty()) {
    BackHandler { onCloseActiveExam() }
    ExamSessionView(
      uiState = uiState,
      eb = eb,
      onAnswerQuestion = onAnswerQuestion,
      onSelectQuestionIndex = onSelectQuestionIndex,
      onSubmitExam = onSubmitExam,
      onClose = onCloseActiveExam,
      modifier = modifier,
    )
    return
  }

  val strings = uiState.strings
  val lang = uiState.language
  val extended = ClassyThemeTokens.extended
  val selectedBook =
    uiState.books.firstOrNull { it.id == eb.selectedBookId } ?: uiState.books.firstOrNull()

  Column(
    modifier =
      modifier
        .fillMaxSize()
        .verticalScroll(rememberScrollState())
        .navigationBarsPadding()
        .padding(horizontal = 16.dp, vertical = 8.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    Column(
      modifier = Modifier.widthIn(max = 600.dp).fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      // Header
      Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
          text = strings.examTitle,
          style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
          color = MaterialTheme.colorScheme.onBackground,
        )
        Text(
          text = strings.examSubtitle,
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }

      // Step 1: Book Selector
      StepCard(stepNumber = 1, title = strings.stepBook, language = lang) {
        if (selectedBook != null) {
          BookSelectorDropdown(
            books = uiState.books,
            selectedBook = selectedBook,
            language = lang,
            onSelect = onSelectBook,
          )
        }
      }

      // Step 2: Lessons Checklist or Custom Page Range
      StepCard(
        stepNumber = 2,
        title = strings.stepLessons,
        language = lang,
        headerAction = {
          if (!eb.useCustomPageRange && selectedBook != null) {
            val allSelected = eb.selectedLessonIds.size == selectedBook.lessons.size
            Text(
              text = if (allSelected) strings.deselectAll else strings.selectAll,
              style = MaterialTheme.typography.labelLarge,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier =
                Modifier
                  .clip(RoundedCornerShape(8.dp))
                  .clickable(onClick = onToggleSelectAll)
                  .padding(horizontal = 6.dp, vertical = 4.dp)
                  .testTag("exam_select_all_lessons"),
            )
          }
        },
      ) {
        if (!eb.useCustomPageRange && selectedBook != null) {
          Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            selectedBook.lessons.forEach { lesson ->
              val checked = lesson.id in eb.selectedLessonIds
              Surface(
                shape = RoundedCornerShape(16.dp),
                color =
                  if (checked) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.28f)
                  else MaterialTheme.colorScheme.surface.copy(alpha = 0.65f),
                border =
                  BorderStroke(
                    1.dp,
                    if (checked) MaterialTheme.colorScheme.primary else extended.cardBorder,
                  ),
                modifier =
                  Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .clickable { onToggleLesson(lesson.id) }
                    .testTag("exam_lesson_${lesson.id}"),
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                  Column(modifier = Modifier.weight(1f)) {
                    Text(
                      text = lesson.title,
                      style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                      color = MaterialTheme.colorScheme.onSurface,
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                      text =
                        if (lang == AppLanguage.FA)
                          "صفحهٔ ${lesson.pageStart.toLocalizedString(lang)} تا ${lesson.pageEnd.toLocalizedString(lang)}"
                        else "Pages ${lesson.pageStart} to ${lesson.pageEnd}",
                      style = MaterialTheme.typography.bodySmall,
                      color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                  }

                  Box(
                    modifier =
                      Modifier
                        .size(24.dp)
                        .clip(RoundedCornerShape(7.dp))
                        .background(
                          if (checked) MaterialTheme.colorScheme.primary else Color.Transparent
                        )
                        .then(
                          if (!checked)
                            Modifier.background(Color.Transparent)
                          else Modifier
                        ),
                    contentAlignment = Alignment.Center,
                  ) {
                    Surface(
                      shape = RoundedCornerShape(7.dp),
                      color = if (checked) MaterialTheme.colorScheme.primary else Color.Transparent,
                      border =
                        BorderStroke(
                          1.5.dp,
                          if (checked) MaterialTheme.colorScheme.primary
                          else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                        ),
                      modifier = Modifier.size(24.dp),
                    ) {
                      if (checked) {
                        Box(contentAlignment = Alignment.Center) {
                          Icon(
                            imageVector = Icons.Rounded.Check,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(16.dp),
                          )
                        }
                      }
                    }
                  }
                }
              }
            }
          }
        } else {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            OutlinedTextField(
              value = eb.customPageStart,
              onValueChange = { onCustomPageRangeChange(it, eb.customPageEnd) },
              label = { Text(strings.fromPage) },
              singleLine = true,
              keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
              shape = RoundedCornerShape(14.dp),
              modifier = Modifier.weight(1f),
            )
            OutlinedTextField(
              value = eb.customPageEnd,
              onValueChange = { onCustomPageRangeChange(eb.customPageStart, it) },
              label = { Text(strings.toPage) },
              singleLine = true,
              keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
              shape = RoundedCornerShape(14.dp),
              modifier = Modifier.weight(1f),
            )
          }
        }

        Spacer(modifier = Modifier.height(6.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
          Text(
            text =
              if (eb.useCustomPageRange) strings.useLessonSelection
              else strings.writeCustomPageRange,
            style =
              MaterialTheme.typography.bodySmall.copy(textDecoration = TextDecoration.Underline),
            color = ClassyThemeTokens.extended.subtitleViolet,
            modifier =
              Modifier
                .clip(RoundedCornerShape(8.dp))
                .clickable(onClick = onToggleCustomPageRange)
                .padding(4.dp),
          )
        }
      }

      // Step 3: Question Types & Counts
      StepCard(stepNumber = 3, title = strings.stepQuestionTypesAndCount, language = lang) {
        QuestionStepperRow(
          title = strings.mcqTitle,
          subtitle = strings.mcqDesc,
          count = eb.mcqCount,
          language = lang,
          onIncrement = { onAdjustQuestionCount(1, 0, 0, 0) },
          onDecrement = { onAdjustQuestionCount(-1, 0, 0, 0) },
          testTagPrefix = "mcq",
        )
        HorizontalDivider(color = extended.subtleDivider, modifier = Modifier.padding(vertical = 8.dp))

        QuestionStepperRow(
          title = strings.trueFalseTitle,
          subtitle = strings.trueFalseDesc,
          count = eb.trueFalseCount,
          language = lang,
          onIncrement = { onAdjustQuestionCount(0, 1, 0, 0) },
          onDecrement = { onAdjustQuestionCount(0, -1, 0, 0) },
          testTagPrefix = "tf",
        )
        HorizontalDivider(color = extended.subtleDivider, modifier = Modifier.padding(vertical = 8.dp))

        QuestionStepperRow(
          title = strings.fillBlankTitle,
          subtitle = strings.fillBlankDesc,
          count = eb.fillBlankCount,
          language = lang,
          onIncrement = { onAdjustQuestionCount(0, 0, 1, 0) },
          onDecrement = { onAdjustQuestionCount(0, 0, -1, 0) },
          testTagPrefix = "fill",
        )
        HorizontalDivider(color = extended.subtleDivider, modifier = Modifier.padding(vertical = 8.dp))

        QuestionStepperRow(
          title = strings.descriptiveTitle,
          subtitle = strings.descriptiveDesc,
          count = eb.descriptiveCount,
          language = lang,
          onIncrement = { onAdjustQuestionCount(0, 0, 0, 1) },
          onDecrement = { onAdjustQuestionCount(0, 0, 0, -1) },
          testTagPrefix = "desc",
        )

        Spacer(modifier = Modifier.height(10.dp))
        Text(
          text =
            "${strings.totalQuestionsPrefix}${eb.totalSelectedQuestions.toLocalizedString(lang)}${strings.maxQuestionsSuffix}",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          modifier = Modifier.fillMaxWidth(),
        )
      }

      // Step 4: Difficulty
      StepCard(stepNumber = 4, title = strings.stepDifficulty, language = lang) {
        Surface(
          shape = RoundedCornerShape(50),
          color = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f),
          border = BorderStroke(1.dp, extended.cardBorder),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Row(
            modifier = Modifier.padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            listOf(
                ExamDifficulty.EASY to strings.difficultyEasy,
                ExamDifficulty.MEDIUM to strings.difficultyMedium,
                ExamDifficulty.HARD to strings.difficultyHard,
              )
              .forEach { (diff, label) ->
                val selected = eb.difficulty == diff
                Surface(
                  shape = RoundedCornerShape(50),
                  color =
                    if (selected) extended.activeNavPill else Color.Transparent,
                  modifier =
                    Modifier
                      .weight(1f)
                      .clip(RoundedCornerShape(50))
                      .clickable { onSelectDifficulty(diff) }
                      .testTag("exam_diff_${diff.name.lowercase()}"),
                ) {
                  Box(
                    modifier = Modifier.padding(vertical = 10.dp),
                    contentAlignment = Alignment.Center,
                  ) {
                    Text(
                      text = label,
                      style =
                        MaterialTheme.typography.labelLarge.copy(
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

      if (eb.validationError != null) {
        Text(
          text = eb.validationError,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.error,
        )
      }

      // CTA Button + Quota Note (matches photo_3_..._487a3ea9)
      Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        ClassyPrimaryPillButton(
          text = strings.buildExamCta,
          onClick = onBuildExam,
          enabled = !eb.isGenerating,
          leadingIcon = {
            if (eb.isGenerating) {
              CircularProgressIndicator(
                modifier = Modifier.size(18.dp),
                strokeWidth = 2.dp,
                color = Color.White,
              )
            } else {
              Icon(
                imageVector = Icons.Rounded.Add,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(20.dp),
              )
            }
          },
          modifier = Modifier.testTag("exam_build_button"),
        )
        Text(
          text = strings.quotaConsumptionHint,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }

      Spacer(modifier = Modifier.height(6.dp))

      // Previous Exams Section
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Icon(
          imageVector = Icons.Outlined.AssignmentTurnedIn,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.onSurfaceVariant,
          modifier = Modifier.size(20.dp),
        )
        Text(
          text = strings.previousExamsTitle,
          style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
          color = MaterialTheme.colorScheme.onBackground,
        )
      }

      if (uiState.examHistory.isEmpty()) {
        Column(
          modifier = Modifier.fillMaxWidth().padding(vertical = 28.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Surface(
            shape = RoundedCornerShape(18.dp),
            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
            modifier = Modifier.size(64.dp),
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.Outlined.AssignmentTurnedIn,
                contentDescription = null,
                tint = ClassyIndigoPrimary,
                modifier = Modifier.size(30.dp),
              )
            }
          }
          Text(
            text = strings.noExamsTitle,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onBackground,
          )
          Text(
            text = strings.noExamsSubtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 16.dp),
          )
        }
      } else {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          uiState.examHistory.forEach { exam ->
            Surface(
              shape = RoundedCornerShape(18.dp),
              color = MaterialTheme.colorScheme.surface,
              border = BorderStroke(1.dp, extended.cardBorder),
              modifier =
                Modifier
                  .fillMaxWidth()
                  .clip(RoundedCornerShape(18.dp))
                  .clickable { onOpenHistoryExam(exam) },
            ) {
              Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                Column(modifier = Modifier.weight(1f)) {
                  Text(
                    text = exam.bookTitle,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                  )
                  Text(
                    text =
                      "${exam.dateLabel} · ${exam.correctCount.toLocalizedString(lang)} / ${exam.totalQuestions.toLocalizedString(lang)} ${strings.correctAnswersLabel}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
                Surface(
                  shape = RoundedCornerShape(50),
                  color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                ) {
                  val scoreStr = String.format("%.1f", exam.scoreOutOf20).toLocalizedDigits(lang)
                  Text(
                    text = "$scoreStr / ${20.toLocalizedString(lang)}",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                  )
                }
              }
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(24.dp))
    }
  }
}

@Composable
private fun StepCard(
  stepNumber: Int,
  title: String,
  language: AppLanguage,
  headerAction: (@Composable () -> Unit)? = null,
  content: @Composable () -> Unit,
) {
  val extended = ClassyThemeTokens.extended
  Surface(
    shape = RoundedCornerShape(22.dp),
    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
    border = BorderStroke(1.dp, extended.cardBorder),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column(
      modifier = Modifier.padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Box(
            modifier =
              Modifier
                .size(26.dp)
                .background(
                  MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                  shape = CircleShape,
                ),
            contentAlignment = Alignment.Center,
          ) {
            Text(
              text = stepNumber.toLocalizedString(language),
              style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
              color = MaterialTheme.colorScheme.primary,
            )
          }
          Text(
            text = title,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface,
          )
        }
        if (headerAction != null) headerAction()
      }
      content()
    }
  }
}

@Composable
private fun BookSelectorDropdown(
  books: List<Textbook>,
  selectedBook: Textbook,
  language: AppLanguage,
  onSelect: (String) -> Unit,
) {
  var expanded by remember { mutableStateOf(false) }
  val extended = ClassyThemeTokens.extended

  Box(modifier = Modifier.fillMaxWidth()) {
    Surface(
      shape = RoundedCornerShape(16.dp),
      color = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f),
      border = BorderStroke(1.dp, extended.cardBorder),
      modifier =
        Modifier
          .fillMaxWidth()
          .clip(RoundedCornerShape(16.dp))
          .clickable { expanded = true }
          .testTag("exam_book_dropdown"),
    ) {
      Row(
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Text(
          text = if (language == AppLanguage.FA) selectedBook.title else selectedBook.titleEn,
          style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
          color = MaterialTheme.colorScheme.onSurface,
          modifier = Modifier.weight(1f),
        )
        Icon(
          imageVector = Icons.Rounded.KeyboardArrowDown,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }

    DropdownMenu(
      expanded = expanded,
      onDismissRequest = { expanded = false },
      modifier = Modifier.widthIn(max = 340.dp),
    ) {
      books.forEach { book ->
        DropdownMenuItem(
          text = {
            Text(
              text = if (language == AppLanguage.FA) book.title else book.titleEn,
              style = MaterialTheme.typography.bodyMedium,
            )
          },
          onClick = {
            onSelect(book.id)
            expanded = false
          },
        )
      }
    }
  }
}

@Composable
private fun QuestionStepperRow(
  title: String,
  subtitle: String,
  count: Int,
  language: AppLanguage,
  onIncrement: () -> Unit,
  onDecrement: () -> Unit,
  testTagPrefix: String,
) {
  val extended = ClassyThemeTokens.extended
  Row(
    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(10.dp),
  ) {
    Column(modifier = Modifier.weight(1f)) {
      Text(
        text = title,
        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
        color = MaterialTheme.colorScheme.onSurface,
      )
      Text(
        text = subtitle,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }

    // Pill stepper: [-] count [+]
    Surface(
      shape = RoundedCornerShape(50),
      color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
      border = BorderStroke(1.dp, extended.cardBorder),
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp),
      ) {
        IconButton(
          onClick = onDecrement,
          enabled = count > 0,
          modifier = Modifier.size(36.dp).testTag("${testTagPrefix}_dec"),
        ) {
          Icon(
            imageVector = Icons.Rounded.Remove,
            contentDescription = "Decrease",
            modifier = Modifier.size(18.dp),
          )
        }
        Text(
          text = count.toLocalizedString(language),
          style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
          color = MaterialTheme.colorScheme.primary,
          modifier = Modifier.padding(horizontal = 8.dp),
        )
        IconButton(
          onClick = onIncrement,
          modifier = Modifier.size(36.dp).testTag("${testTagPrefix}_inc"),
        ) {
          Icon(
            imageVector = Icons.Rounded.Add,
            contentDescription = "Increase",
            modifier = Modifier.size(18.dp),
          )
        }
      }
    }
  }
}

@Composable
private fun ExamSessionView(
  uiState: MainUiState,
  eb: ExamBuilderState,
  onAnswerQuestion: (String, String) -> Unit,
  onSelectQuestionIndex: (Int) -> Unit,
  onSubmitExam: () -> Unit,
  onClose: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val strings = uiState.strings
  val lang = uiState.language
  val extended = ClassyThemeTokens.extended
  val result = eb.activeResult

  if (result != null) {
    // Exam Graded Result & Review
    Column(
      modifier =
        modifier
          .fillMaxSize()
          .verticalScroll(rememberScrollState())
          .navigationBarsPadding()
          .padding(16.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Column(
        modifier = Modifier.widthIn(max = 600.dp).fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        Surface(
          shape = RoundedCornerShape(22.dp),
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(1.dp, extended.cardBorder),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Text(
              text = strings.examResultTitle,
              style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
            )
            Text(
              text = result.bookTitle,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            val scoreText = String.format("%.1f", result.scoreOutOf20).toLocalizedDigits(lang)
            Text(
              text = "$scoreText / ${20.toLocalizedString(lang)}",
              style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.Bold),
              color = MaterialTheme.colorScheme.primary,
            )
            Text(
              text =
                "${result.correctCount.toLocalizedString(lang)} / ${result.totalQuestions.toLocalizedString(lang)} ${strings.correctAnswersLabel}",
              style = MaterialTheme.typography.titleSmall,
              color = extended.successText,
            )
          }
        }

        result.questions.forEachIndexed { idx, q ->
          val userAns = result.userAnswers[q.id].orEmpty()
          val isRight =
            when (q.type) {
              QuestionType.MULTIPLE_CHOICE,
              QuestionType.TRUE_FALSE -> userAns == q.correctAnswer
              QuestionType.FILL_BLANK ->
                userAns.equals(q.correctAnswer, ignoreCase = true) ||
                  (userAns.isNotBlank() && q.correctAnswer.contains(userAns, ignoreCase = true))
              QuestionType.DESCRIPTIVE -> userAns.trim().length >= 8
            }

          Surface(
            shape = RoundedCornerShape(18.dp),
            color = MaterialTheme.colorScheme.surface,
            border =
              BorderStroke(
                1.dp,
                if (isRight) extended.successText.copy(alpha = 0.6f)
                else extended.dangerText.copy(alpha = 0.6f),
              ),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(
              modifier = Modifier.padding(14.dp),
              verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Text(
                text = "${(idx + 1).toLocalizedString(lang)}. ${q.prompt}",
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
              )
              Text(
                text = "${strings.yourAnswerLabel}: ${userAns.ifBlank { "-" }}",
                style = MaterialTheme.typography.bodySmall,
                color = if (isRight) extended.successText else extended.dangerText,
              )
              Text(
                text = "${strings.correctAnswerLabel}: ${q.correctAnswer}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary,
              )
              Text(
                text = "${strings.answerExplanationLabel}: ${q.explanation}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        }

        ClassyPrimaryPillButton(
          text = strings.closeExam,
          onClick = onClose,
          modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(16.dp))
      }
    }
    return
  }

  // Active Quiz Runner
  val currentQ = eb.activeExamQuestions[eb.activeQuestionIndex]
  val currentAns = eb.activeUserAnswers[currentQ.id].orEmpty()
  val total = eb.activeExamQuestions.size

  Column(
    modifier =
      modifier
        .fillMaxSize()
        .navigationBarsPadding()
        .padding(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    Column(
      modifier = Modifier.widthIn(max = 600.dp).fillMaxSize(),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Text(
          text =
            "${strings.questionCounterLabel} ${(eb.activeQuestionIndex + 1).toLocalizedString(lang)} / ${total.toLocalizedString(lang)}",
          style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
        )
        IconButton(onClick = onClose, modifier = Modifier.minimumInteractiveComponentSize()) {
          Icon(Icons.Rounded.Close, contentDescription = strings.close)
        }
      }

      LinearProgressIndicator(
        progress = { (eb.activeQuestionIndex + 1).toFloat() / total.coerceAtLeast(1) },
        modifier = Modifier.fillMaxWidth().height(7.dp),
      )

      Surface(
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, extended.cardBorder),
        modifier = Modifier.weight(1f).fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier.padding(18.dp).verticalScroll(rememberScrollState()),
          verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
          Surface(
            shape = RoundedCornerShape(50),
            color = MaterialTheme.colorScheme.surfaceVariant,
          ) {
            Text(
              text = "${currentQ.lessonTitle} · ${currentQ.pageRef}",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            )
          }

          Text(
            text = currentQ.prompt,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
            color = MaterialTheme.colorScheme.onSurface,
          )

          when (currentQ.type) {
            QuestionType.MULTIPLE_CHOICE,
            QuestionType.TRUE_FALSE -> {
              currentQ.options.forEach { option ->
                val selected = currentAns == option
                Surface(
                  shape = RoundedCornerShape(16.dp),
                  color =
                    if (selected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                    else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                  border =
                    BorderStroke(
                      1.2.dp,
                      if (selected) MaterialTheme.colorScheme.primary else extended.cardBorder,
                    ),
                  modifier =
                    Modifier
                      .fillMaxWidth()
                      .clip(RoundedCornerShape(16.dp))
                      .clickable { onAnswerQuestion(currentQ.id, option) },
                ) {
                  Text(
                    text = option,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(14.dp),
                  )
                }
              }
            }
            QuestionType.FILL_BLANK,
            QuestionType.DESCRIPTIVE -> {
              OutlinedTextField(
                value = currentAns,
                onValueChange = { onAnswerQuestion(currentQ.id, it) },
                placeholder = { Text(strings.writeYourAnswer) },
                minLines = if (currentQ.type == QuestionType.DESCRIPTIVE) 4 else 1,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth(),
              )
            }
          }
        }
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        if (eb.activeQuestionIndex > 0) {
          OutlinedButton(
            onClick = { onSelectQuestionIndex(eb.activeQuestionIndex - 1) },
            shape = RoundedCornerShape(24.dp),
            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 14.dp),
            modifier = Modifier.weight(1f),
          ) {
            Text(strings.previousQuestion)
          }
        }

        if (eb.activeQuestionIndex < total - 1) {
          Button(
            onClick = { onSelectQuestionIndex(eb.activeQuestionIndex + 1) },
            shape = RoundedCornerShape(24.dp),
            colors =
              ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = Color.White,
              ),
            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 14.dp),
            modifier = Modifier.weight(1f),
          ) {
            Text(strings.nextQuestion)
          }
        } else {
          Button(
            onClick = onSubmitExam,
            shape = RoundedCornerShape(24.dp),
            colors =
              ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = Color.White,
              ),
            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 14.dp),
            modifier = Modifier.weight(1f).testTag("exam_submit_button"),
          ) {
            Text(strings.finishAndGrade)
          }
        }
      }
    }
  }
}
