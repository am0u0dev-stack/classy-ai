package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.core.AppLanguage
import com.example.core.AppStrings
import com.example.core.gradeLabel
import com.example.core.toLocalizedDigits
import com.example.core.toLocalizedString
import com.example.ui.AuthModalState
import com.example.ui.theme.ClassyThemeTokens

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AuthOtpModal(
  state: AuthModalState,
  strings: AppStrings,
  language: AppLanguage,
  onDismiss: () -> Unit,
  onPhoneChange: (String) -> Unit,
  onSendOtp: () -> Unit,
  onOtpChange: (String) -> Unit,
  onVerifyOtp: () -> Unit,
  onResendOtp: () -> Unit,
  onChangeNumber: () -> Unit,
  onNameChange: (String) -> Unit,
  onGradeChange: (Int) -> Unit,
  onFieldChange: (String) -> Unit,
  onCompleteRegistration: () -> Unit,
  onOpenTerms: () -> Unit,
) {
  if (!state.isVisible) return
  val extended = ClassyThemeTokens.extended

  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false),
  ) {
    Surface(
      shape = RoundedCornerShape(26.dp),
      color = MaterialTheme.colorScheme.surface,
      border = BorderStroke(1.dp, extended.cardBorder),
      tonalElevation = 8.dp,
      modifier = Modifier.padding(horizontal = 18.dp).widthIn(max = 440.dp).fillMaxWidth(),
    ) {
      Column(
        modifier =
          Modifier
            .padding(horizontal = 22.dp, vertical = 20.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        // Close icon row
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
          IconButton(
            onClick = onDismiss,
            modifier = Modifier.size(40.dp).testTag("auth_close_button"),
          ) {
            Icon(
              imageVector = Icons.Rounded.Close,
              contentDescription = strings.close,
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }

        ClassyBrandWordmark()
        Spacer(modifier = Modifier.height(14.dp))

        Text(
          text = if (state.step == 3) strings.completeProfileTitle else strings.loginOrSignup,
          style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
          color = MaterialTheme.colorScheme.onSurface,
        )

        Spacer(modifier = Modifier.height(8.dp))

        when (state.step) {
          1 -> {
            Text(
              text = strings.authPhoneHelper,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              textAlign = TextAlign.Center,
            )
            Spacer(modifier = Modifier.height(22.dp))

            Text(
              text = strings.mobileNumberLabel,
              style = MaterialTheme.typography.labelLarge,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
            )

            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
              OutlinedTextField(
                value = state.phoneInput,
                onValueChange = onPhoneChange,
                placeholder = {
                  Text(
                    text = strings.mobileNumberPlaceholder,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.55f),
                  )
                },
                singleLine = true,
                keyboardOptions =
                  KeyboardOptions(keyboardType = KeyboardType.Phone, imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = { onSendOtp() }),
                shape = RoundedCornerShape(16.dp),
                colors =
                  OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.55f),
                    focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                    unfocusedContainerColor =
                      MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f),
                  ),
                modifier = Modifier.fillMaxWidth().testTag("auth_phone_input"),
              )
            }

            if (state.errorMessage != null) {
              Spacer(modifier = Modifier.height(8.dp))
              Text(
                text = state.errorMessage,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.fillMaxWidth(),
              )
            }

            Spacer(modifier = Modifier.height(18.dp))

            ClassyPrimaryPillButton(
              text = strings.sendVerificationCode,
              onClick = onSendOtp,
              modifier = Modifier.fillMaxWidth().testTag("auth_send_otp_button"),
            )
          }

          2 -> {
            val promptText =
              "${strings.otpPromptPrefix}${state.phoneInput.toLocalizedDigits(language)}${strings.otpPromptSuffix}"
            Text(
              text = promptText,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              textAlign = TextAlign.Center,
            )

            Spacer(modifier = Modifier.height(8.dp))

            Surface(
              shape = RoundedCornerShape(10.dp),
              color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
            ) {
              Text(
                text = strings.demoOtpHint,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                textAlign = TextAlign.Center,
              )
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
              text = strings.verificationCodeLabel,
              style = MaterialTheme.typography.labelLarge,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
            )

            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
              Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f),
                border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary),
                modifier = Modifier.fillMaxWidth().height(56.dp),
              ) {
                Box(
                  modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp),
                  contentAlignment = Alignment.CenterStart,
                ) {
                  BasicTextField(
                    value = state.otpInput,
                    onValueChange = onOtpChange,
                    singleLine = true,
                    cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                    textStyle = TextStyle(color = Color.Transparent, fontSize = 20.sp),
                    keyboardOptions =
                      KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Done),
                    keyboardActions = KeyboardActions(onDone = { onVerifyOtp() }),
                    modifier = Modifier.fillMaxWidth().testTag("auth_otp_input"),
                  )
                  Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                  ) {
                    repeat(6) { idx ->
                      val ch = state.otpInput.getOrNull(idx)
                      if (ch != null) {
                        Text(
                          text = ch.toString().toLocalizedDigits(language),
                          style =
                            MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                          color = MaterialTheme.colorScheme.onSurface,
                        )
                      } else {
                        Box(
                          modifier =
                            Modifier.size(7.dp)
                              .background(
                                MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.55f),
                                shape = RoundedCornerShape(50),
                              )
                        )
                      }
                    }
                  }
                }
              }
            }

            if (state.errorMessage != null) {
              Spacer(modifier = Modifier.height(8.dp))
              Text(
                text = state.errorMessage,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.fillMaxWidth(),
              )
            }

            Spacer(modifier = Modifier.height(18.dp))

            ClassyPrimaryPillButton(
              text = strings.continueAction,
              onClick = onVerifyOtp,
              modifier = Modifier.fillMaxWidth().testTag("auth_verify_button"),
            )

            Spacer(modifier = Modifier.height(14.dp))

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = strings.changeNumber,
                style =
                  MaterialTheme.typography.bodyMedium.copy(
                    textDecoration = TextDecoration.Underline
                  ),
                color = MaterialTheme.colorScheme.onSurface,
                modifier =
                  Modifier.clickable(onClick = onChangeNumber)
                    .padding(vertical = 6.dp)
                    .testTag("auth_change_number"),
              )

              if (state.resendSecondsLeft > 0) {
                Text(
                  text =
                    "${strings.resendInPrefix}${state.resendSecondsLeft.toLocalizedString(language)}${strings.secondsSuffix}",
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              } else {
                Text(
                  text = strings.resendNow,
                  style =
                    MaterialTheme.typography.bodySmall.copy(
                      fontWeight = FontWeight.SemiBold,
                      textDecoration = TextDecoration.Underline,
                    ),
                  color = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.clickable(onClick = onResendOtp).padding(vertical = 6.dp),
                )
              }
            }
          }

          else -> {
            // Step 3: Ask User's Name & Grade Level before completing login
            Text(
              text = strings.completeProfileHelper,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              textAlign = TextAlign.Center,
            )

            Spacer(modifier = Modifier.height(18.dp))

            Text(
              text = strings.fullNameLabel,
              style = MaterialTheme.typography.labelLarge,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
            )

            OutlinedTextField(
              value = state.nameInput,
              onValueChange = onNameChange,
              placeholder = {
                Text(
                  text = strings.fullNamePlaceholder,
                  color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.55f),
                )
              },
              singleLine = true,
              keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
              keyboardActions = KeyboardActions(onDone = { onCompleteRegistration() }),
              shape = RoundedCornerShape(16.dp),
              colors =
                OutlinedTextFieldDefaults.colors(
                  focusedBorderColor = MaterialTheme.colorScheme.primary,
                  unfocusedBorderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.55f),
                  focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                  unfocusedContainerColor =
                    MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f),
                ),
              modifier = Modifier.fillMaxWidth().testTag("auth_name_input"),
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
              text = strings.selectGradeLabel,
              style = MaterialTheme.typography.labelLarge,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.fillMaxWidth().padding(bottom = 6.dp),
            )

            FlowRow(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              listOf(7, 8, 9, 10, 11, 12).forEach { grade ->
                FilterChip(
                  selected = state.selectedGradeId == grade,
                  onClick = { onGradeChange(grade) },
                  label = { Text(gradeLabel(grade, language)) },
                  modifier = Modifier.testTag("auth_grade_$grade"),
                )
              }
            }

            if (state.selectedGradeId >= 10) {
              Spacer(modifier = Modifier.height(10.dp))
              val fields = listOf("ریاضی و فیزیک", "علوم تجربی", "ادبیات و علوم انسانی")
              FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
              ) {
                fields.forEach { field ->
                  FilterChip(
                    selected = state.selectedFieldOfStudy == field,
                    onClick = { onFieldChange(field) },
                    label = { Text(field) },
                  )
                }
              }
            }

            if (state.errorMessage != null) {
              Spacer(modifier = Modifier.height(8.dp))
              Text(
                text = state.errorMessage,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.fillMaxWidth(),
              )
            }

            Spacer(modifier = Modifier.height(18.dp))

            ClassyPrimaryPillButton(
              text = if (state.isLoading) "" else strings.completeRegistrationCta,
              onClick = onCompleteRegistration,
              enabled = !state.isLoading,
              leadingIcon =
                if (state.isLoading) {
                  {
                    CircularProgressIndicator(
                      modifier = Modifier.size(18.dp),
                      strokeWidth = 2.dp,
                      color = Color.White,
                    )
                  }
                } else null,
              modifier = Modifier.fillMaxWidth().testTag("auth_complete_button"),
            )
          }
        }

        Spacer(modifier = Modifier.height(20.dp))

        if (state.step != 3) {
          Text(
            text = strings.gradeChangeLaterHint,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
          )
          Spacer(modifier = Modifier.height(10.dp))
        }

        val termsAnnotated = buildAnnotatedString {
          append(strings.termsPrefix)
          withStyle(SpanStyle(textDecoration = TextDecoration.Underline)) {
            append(strings.termsLink)
          }
          append(strings.andWord)
          withStyle(SpanStyle(textDecoration = TextDecoration.Underline)) {
            append(strings.privacyLink)
          }
        }
        Text(
          text = termsAnnotated,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          textAlign = TextAlign.Center,
          modifier = Modifier.clickable(onClick = onOpenTerms).padding(vertical = 4.dp),
        )
      }
    }
  }
}
