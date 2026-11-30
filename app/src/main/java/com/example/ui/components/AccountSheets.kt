package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.core.AppLanguage
import com.example.core.DrawerSheet
import com.example.core.SubscriptionTier
import com.example.core.gradeLabel
import com.example.core.toLocalizedDigits
import com.example.core.toLocalizedString
import com.example.ui.MainUiState
import com.example.ui.theme.ClassyThemeTokens

@Composable
fun DrawerAccountSheetHost(
  uiState: MainUiState,
  onDismiss: () -> Unit,
  onUpdateProfile: (name: String, gradeId: Int, fieldOfStudy: String) -> Unit,
  onActivatePlan: (SubscriptionTier) -> Unit,
  onTopUpWallet: (Int) -> Unit,
  onSaveApiUrl: (String) -> Unit,
) {
  val sheet = uiState.activeDrawerSheet
  if (sheet == DrawerSheet.NONE) return

  val isFa = uiState.language == AppLanguage.FA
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
          .widthIn(max = 500.dp)
          .fillMaxWidth(),
    ) {
      Column(
        modifier = Modifier.padding(20.dp).verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        val title =
          when (sheet) {
            DrawerSheet.USAGE -> uiState.strings.myUsage
            DrawerSheet.SUBSCRIPTION -> uiState.strings.buySubscription
            DrawerSheet.WALLET -> uiState.strings.walletAndInvite
            DrawerSheet.PROFILE_SETTINGS -> uiState.strings.settingsAndAcademicProfile
            DrawerSheet.SERVER_CONFIG -> uiState.strings.appAndApiConfig
            DrawerSheet.TERMS_PRIVACY ->
              if (isFa) "قوانین استفاده و حریم خصوصی" else "Terms & Privacy Policy"
            DrawerSheet.NONE -> ""
          }

        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Text(
            text = title,
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface,
          )
          IconButton(onClick = onDismiss) {
            Icon(Icons.Rounded.Close, contentDescription = uiState.strings.close)
          }
        }

        when (sheet) {
          DrawerSheet.USAGE -> UsageSheetContent(uiState, isFa)
          DrawerSheet.SUBSCRIPTION -> SubscriptionSheetContent(uiState, isFa, onActivatePlan)
          DrawerSheet.WALLET -> WalletSheetContent(uiState, isFa, onTopUpWallet)
          DrawerSheet.PROFILE_SETTINGS ->
            ProfileSettingsContent(uiState, isFa, onUpdateProfile)
          DrawerSheet.SERVER_CONFIG -> ServerConfigContent(uiState, isFa, onSaveApiUrl)
          DrawerSheet.TERMS_PRIVACY -> TermsPrivacyContent(isFa)
          DrawerSheet.NONE -> Unit
        }
      }
    }
  }
}

@Composable
private fun UsageSheetContent(uiState: MainUiState, isFa: Boolean) {
  val lang = uiState.language
  val u = uiState.user
  val extended = ClassyThemeTokens.extended

  Surface(
    shape = RoundedCornerShape(18.dp),
    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
    border = BorderStroke(1.dp, extended.cardBorder),
  ) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
      Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(
          text = if (isFa) "سهمیهٔ پرسش و گفت‌وگو امروز" else "Daily Chat Questions",
          style = MaterialTheme.typography.titleSmall,
        )
        Text(
          text = "${u.dailyMessagesUsed.toLocalizedString(lang)} / ${u.dailyMessagesLimit.toLocalizedString(lang)}",
          style = MaterialTheme.typography.labelLarge,
          color = MaterialTheme.colorScheme.primary,
        )
      }
      LinearProgressIndicator(
        progress = { (u.dailyMessagesUsed.toFloat() / u.dailyMessagesLimit.coerceAtLeast(1)).coerceIn(0f, 1f) },
        modifier = Modifier.fillMaxWidth().height(8.dp),
      )

      Spacer(modifier = Modifier.height(6.dp))

      Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(
          text = if (isFa) "آزمون‌های ساخته‌شده امروز" else "Daily Exam Builds",
          style = MaterialTheme.typography.titleSmall,
        )
        Text(
          text = "${u.dailyExamsUsed.toLocalizedString(lang)} / ${u.dailyExamsLimit.toLocalizedString(lang)}",
          style = MaterialTheme.typography.labelLarge,
          color = MaterialTheme.colorScheme.primary,
        )
      }
      LinearProgressIndicator(
        progress = { (u.dailyExamsUsed.toFloat() / u.dailyExamsLimit.coerceAtLeast(1)).coerceIn(0f, 1f) },
        modifier = Modifier.fillMaxWidth().height(8.dp),
      )
    }
  }
}

@Composable
private fun SubscriptionSheetContent(
  uiState: MainUiState,
  isFa: Boolean,
  onActivatePlan: (SubscriptionTier) -> Unit,
) {
  val extended = ClassyThemeTokens.extended
  val plans =
    listOf(
      Triple(
        SubscriptionTier.FREE,
        if (isFa) "طرح رایگان" else "Free Plan",
        if (isFa) "۲۰ پرسش روزانه • ۵ آزمون در روز • دسترسی کامل کتابخانه"
        else "20 daily questions • 5 exams/day • Full textbook catalog",
      ),
      Triple(
        SubscriptionTier.PLUS,
        if (isFa) "اشتراک پلاس — ۹۹٬۰۰۰ تومان / ماه" else "Plus Plan — 99,000 Toman/mo",
        if (isFa) "۱۵۰ پرسش روزانه • حالت تفکر نامحدود • تصحیح تشریحی هوشمند"
        else "150 daily questions • Unlimited Think mode • AI descriptive grading",
      ),
      Triple(
        SubscriptionTier.PRO,
        if (isFa) "اشتراک حرفه‌ای — ۱۹۹٬۰۰۰ تومان / ماه" else "Pro Plan — 199,000 Toman/mo",
        if (isFa) "۵۰۰ پرسش روزانه • بارگذاری جزوهٔ شخصی نامحدود • اولویت پاسخ‌گویی"
        else "500 daily questions • Unlimited personal booklets • Priority speed",
      ),
    )

  plans.forEach { (tier, name, desc) ->
    val isCurrent = uiState.user.planTier == tier
    Surface(
      shape = RoundedCornerShape(18.dp),
      color =
        if (isCurrent) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.38f)
        else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
      border =
        BorderStroke(
          width = if (isCurrent) 1.5.dp else 1.dp,
          color = if (isCurrent) MaterialTheme.colorScheme.primary else extended.cardBorder,
        ),
      modifier = Modifier.fillMaxWidth().clickable { onActivatePlan(tier) },
    ) {
      Row(
        modifier = Modifier.padding(14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = name,
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface,
          )
          Spacer(modifier = Modifier.height(4.dp))
          Text(
            text = desc,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
        if (isCurrent) {
          Icon(
            imageVector = Icons.Rounded.CheckCircle,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
          )
        }
      }
    }
  }
}

@Composable
private fun WalletSheetContent(
  uiState: MainUiState,
  isFa: Boolean,
  onTopUpWallet: (Int) -> Unit,
) {
  val extended = ClassyThemeTokens.extended
  val clipboard = LocalClipboardManager.current
  val lang = uiState.language

  Surface(
    shape = RoundedCornerShape(18.dp),
    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
    border = BorderStroke(1.dp, extended.cardBorder),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
      Text(
        text = if (isFa) "موجودی کیف پول" else "Wallet Balance",
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
      Text(
        text =
          if (isFa) "${uiState.user.walletBalanceToman.toLocalizedString(lang)} تومان"
          else "${uiState.user.walletBalanceToman} Toman",
        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
        color = MaterialTheme.colorScheme.primary,
      )
      Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedButton(onClick = { onTopUpWallet(50000) }) {
          Text(if (isFa) "+ ۵۰٬۰۰۰ تومان" else "+50,000")
        }
        OutlinedButton(onClick = { onTopUpWallet(100000) }) {
          Text(if (isFa) "+ ۱۰۰٬۰۰۰ تومان" else "+100,000")
        }
      }
    }
  }

  Surface(
    shape = RoundedCornerShape(18.dp),
    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
    border = BorderStroke(1.dp, extended.cardBorder),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
      Text(
        text = if (isFa) "دعوت از دوستان" else "Invite Friends",
        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
      )
      Text(
        text =
          if (isFa)
            "کد دعوت تو را هر دوستی وارد کند، ۲۰٬۰۰۰ تومان اعتبار هدیه می‌گیری. (تعداد دعوت‌شده: ${uiState.user.invitedFriendsCount.toLocalizedString(lang)})"
          else
            "Share your code to earn 20,000 Toman credit per friend. (Invited: ${uiState.user.invitedFriendsCount})",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxWidth(),
      ) {
        Text(
          text = uiState.user.referralCode,
          style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
          color = MaterialTheme.colorScheme.primary,
        )
        OutlinedButton(onClick = { clipboard.setText(AnnotatedString(uiState.user.referralCode)) }) {
          Icon(Icons.Rounded.ContentCopy, contentDescription = null)
          Spacer(modifier = Modifier.padding(4.dp))
          Text(if (isFa) "کپی کد" else "Copy")
        }
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ProfileSettingsContent(
  uiState: MainUiState,
  isFa: Boolean,
  onUpdateProfile: (name: String, gradeId: Int, fieldOfStudy: String) -> Unit,
) {
  var name by remember(uiState.user.name) { mutableStateOf(uiState.user.name) }
  var selectedGrade by remember(uiState.user.gradeId) { mutableIntStateOf(uiState.user.gradeId) }
  var selectedField by remember(uiState.user.fieldOfStudy) { mutableStateOf(uiState.user.fieldOfStudy) }

  val fields =
    if (selectedGrade <= 9) listOf("عمومی", "استعدادهای درخشان (سمپاد)")
    else listOf("ریاضی و فیزیک", "علوم تجربی", "ادبیات و علوم انسانی")

  OutlinedTextField(
    value = name,
    onValueChange = { name = it },
    label = { Text(if (isFa) "نام نمایشی" else "Display Name") },
    singleLine = true,
    shape = RoundedCornerShape(14.dp),
    modifier = Modifier.fillMaxWidth().testTag("profile_name_input"),
  )

  Text(
    text = if (isFa) "پایهٔ تحصیلی (کتاب‌های کتابخانه بر اساس پایه تنظیم می‌شوند)" else "Grade Level",
    style = MaterialTheme.typography.labelLarge,
    color = MaterialTheme.colorScheme.onSurfaceVariant,
  )

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(6.dp),
  ) {
    listOf(7, 8, 9, 10, 11, 12).forEach { grade ->
      FilterChip(
        selected = selectedGrade == grade,
        onClick = {
          selectedGrade = grade
          if (grade <= 9 && selectedField !in listOf("عمومی", "استعدادهای درخشان (سمپاد)")) {
            selectedField = "عمومی"
          } else if (grade >= 10 && selectedField in listOf("عمومی", "استعدادهای درخشان (سمپاد)")) {
            selectedField = "علوم تجربی"
          }
        },
        label = { Text(gradeLabel(grade, uiState.language)) },
      )
    }
  }

  Text(
    text = if (isFa) "رشته / شاخه" else "Track / Field",
    style = MaterialTheme.typography.labelLarge,
    color = MaterialTheme.colorScheme.onSurfaceVariant,
  )

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(6.dp),
  ) {
    fields.forEach { field ->
      FilterChip(
        selected = selectedField == field,
        onClick = { selectedField = field },
        label = { Text(field) },
      )
    }
  }

  ClassyPrimaryPillButton(
    text = if (isFa) "ذخیره تغییرات" else "Save Changes",
    onClick = { onUpdateProfile(name, selectedGrade, selectedField) },
    modifier = Modifier.fillMaxWidth().testTag("save_profile_button"),
  )
}

@Composable
private fun ServerConfigContent(
  uiState: MainUiState,
  isFa: Boolean,
  onSaveApiUrl: (String) -> Unit,
) {
  var baseUrl by remember(uiState.apiBaseUrl) { mutableStateOf(uiState.apiBaseUrl) }
  val extended = ClassyThemeTokens.extended

  Surface(
    shape = RoundedCornerShape(16.dp),
    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
    border = BorderStroke(1.dp, extended.cardBorder),
  ) {
    Text(
      text =
        if (isFa)
          "این نسخه به‌عنوان پوستهٔ آزمایشی اندروید (معادل classyai.ir) طراحی شده است. لایهٔ Retrofit و DTOهای اتصال به بک‌اند آماده هستند و با قرار دادن آدرس API نهایی، به سرور شما متصل می‌شود."
        else
          "This prototype shell mirrors classyai.ir with a ready Retrofit + Moshi API layer. Update the base URL once your backend endpoints are ready.",
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurface,
      modifier = Modifier.padding(14.dp),
    )
  }

  OutlinedTextField(
    value = baseUrl,
    onValueChange = { baseUrl = it },
    label = { Text(if (isFa) "آدرس پایهٔ API سرور" else "Backend API Base URL") },
    singleLine = true,
    shape = RoundedCornerShape(14.dp),
    modifier = Modifier.fillMaxWidth(),
  )

  Text(
    text =
      if (isFa) "نسخه اپلیکیشن: ۱.۰.۰ (پوسته آزمایشی)"
      else "App Version: 1.0.0 (Prototype Shell)",
    style = MaterialTheme.typography.bodySmall,
    color = MaterialTheme.colorScheme.onSurfaceVariant,
  )

  ClassyPrimaryPillButton(
    text = if (isFa) "ذخیره تنظیمات سرور" else "Save Endpoint",
    onClick = { onSaveApiUrl(baseUrl) },
    modifier = Modifier.fillMaxWidth(),
  )
}

@Composable
private fun TermsPrivacyContent(isFa: Boolean) {
  Text(
    text =
      if (isFa)
        "• پاسخ‌های هوش مصنوعی بر پایهٔ کتاب‌های درسی رسمی آموزش و پرورش تولید می‌شوند.\n" +
          "• تصاویر سؤالات ارسالی تنها برای تحلیل آموزشی و پاسخ‌گویی به پرسش شما استفاده می‌شوند.\n" +
          "• اطلاعات حساب کاربری (شماره موبایل، پایه و یادداشت‌ها) در سرور امن Classy نگهداری خواهد شد."
      else
        "• AI answers are grounded in official curriculum textbooks.\n" +
          "• Uploaded question images are processed solely to solve your study question.\n" +
          "• Your account details, grade profile, and notes remain private.",
    style = MaterialTheme.typography.bodyMedium,
    color = MaterialTheme.colorScheme.onSurfaceVariant,
  )
}
