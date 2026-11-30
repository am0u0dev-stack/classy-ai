package com.example.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.core.AppLanguage
import com.example.core.ChatMessage
import com.example.core.CompletedExam
import com.example.core.ExamDifficulty
import com.example.core.ExamQuestion
import com.example.core.LayoutAlignment
import com.example.core.PersonalBook
import com.example.core.QuestionType
import com.example.core.StudyNote
import com.example.core.SubscriptionTier
import com.example.core.Textbook
import com.example.core.TextbookLesson
import com.example.core.ThemeMode
import com.example.core.UserProfile
import com.example.data.api.ClassyApiConfig
import java.util.UUID
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.classyPrefsDataStore by preferencesDataStore(name = "classy_preferences")

data class StoredAppSettings(
  val themeMode: ThemeMode = ThemeMode.DARK,
  val language: AppLanguage = AppLanguage.FA,
  val alignment: LayoutAlignment = LayoutAlignment.AUTO,
  val isLoggedIn: Boolean = false,
  val userName: String = "amzin",
  val userPhone: String = "09044744208",
  val gradeId: Int = 8,
  val fieldOfStudy: String = "عمومی",
  val planTier: SubscriptionTier = SubscriptionTier.FREE,
  val apiBaseUrl: String = ClassyApiConfig.DEFAULT_BASE_URL,
)

interface ClassyRepository {
  val settingsFlow: Flow<StoredAppSettings>

  suspend fun saveThemeMode(mode: ThemeMode)

  suspend fun saveLanguage(language: AppLanguage)

  suspend fun saveAlignment(alignment: LayoutAlignment)

  suspend fun saveApiBaseUrl(url: String)

  suspend fun loginWithPhone(
    phone: String,
    name: String,
    gradeId: Int,
    fieldOfStudy: String,
  ): UserProfile

  suspend fun logout()

  suspend fun updateProfile(name: String, gradeId: Int, fieldOfStudy: String)

  suspend fun updatePlan(tier: SubscriptionTier)

  fun getBooksForGrade(gradeId: Int): List<Textbook>

  suspend fun askTextbookAi(
    prompt: String,
    thinkingEnabled: Boolean,
    gradeId: Int,
    imageUri: String?,
    bookHint: Textbook? = null,
    language: AppLanguage = AppLanguage.FA,
  ): ChatMessage

  suspend fun generateExam(
    book: Textbook,
    selectedLessons: List<TextbookLesson>,
    mcqCount: Int,
    trueFalseCount: Int,
    fillBlankCount: Int,
    descriptiveCount: Int,
    difficulty: ExamDifficulty,
  ): List<ExamQuestion>

  fun gradeExam(
    book: Textbook,
    difficulty: ExamDifficulty,
    questions: List<ExamQuestion>,
    userAnswers: Map<String, String>,
  ): CompletedExam

  fun initialSampleNotes(): List<StudyNote>

  fun initialPersonalBooks(): List<PersonalBook>
}

class PrototypeClassyRepository(private val context: Context) : ClassyRepository {

  private object Keys {
    val THEME = stringPreferencesKey("theme_mode")
    val LANGUAGE = stringPreferencesKey("language")
    val ALIGNMENT = stringPreferencesKey("alignment")
    val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")
    val USER_NAME = stringPreferencesKey("user_name")
    val USER_PHONE = stringPreferencesKey("user_phone")
    val GRADE_ID = intPreferencesKey("grade_id")
    val FIELD_OF_STUDY = stringPreferencesKey("field_of_study")
    val PLAN_TIER = stringPreferencesKey("plan_tier")
    val API_BASE_URL = stringPreferencesKey("api_base_url")
  }

  override val settingsFlow: Flow<StoredAppSettings> =
    context.classyPrefsDataStore.data.map { prefs ->
      StoredAppSettings(
        themeMode =
          runCatching { ThemeMode.valueOf(prefs[Keys.THEME] ?: ThemeMode.DARK.name) }
            .getOrDefault(ThemeMode.DARK),
        language =
          runCatching { AppLanguage.valueOf(prefs[Keys.LANGUAGE] ?: AppLanguage.FA.name) }
            .getOrDefault(AppLanguage.FA),
        alignment =
          runCatching { LayoutAlignment.valueOf(prefs[Keys.ALIGNMENT] ?: LayoutAlignment.AUTO.name) }
            .getOrDefault(LayoutAlignment.AUTO),
        isLoggedIn = prefs[Keys.IS_LOGGED_IN] ?: false,
        userName = prefs[Keys.USER_NAME] ?: "amzin",
        userPhone = prefs[Keys.USER_PHONE] ?: "09044744208",
        gradeId = prefs[Keys.GRADE_ID] ?: 8,
        fieldOfStudy = prefs[Keys.FIELD_OF_STUDY] ?: "عمومی",
        planTier =
          runCatching { SubscriptionTier.valueOf(prefs[Keys.PLAN_TIER] ?: SubscriptionTier.FREE.name) }
            .getOrDefault(SubscriptionTier.FREE),
        apiBaseUrl = prefs[Keys.API_BASE_URL] ?: ClassyApiConfig.DEFAULT_BASE_URL,
      )
    }

  override suspend fun saveThemeMode(mode: ThemeMode) {
    context.classyPrefsDataStore.edit { it[Keys.THEME] = mode.name }
  }

  override suspend fun saveLanguage(language: AppLanguage) {
    context.classyPrefsDataStore.edit { it[Keys.LANGUAGE] = language.name }
  }

  override suspend fun saveAlignment(alignment: LayoutAlignment) {
    context.classyPrefsDataStore.edit { it[Keys.ALIGNMENT] = alignment.name }
  }

  override suspend fun saveApiBaseUrl(url: String) {
    context.classyPrefsDataStore.edit { it[Keys.API_BASE_URL] = url.trim() }
  }

  override suspend fun loginWithPhone(
    phone: String,
    name: String,
    gradeId: Int,
    fieldOfStudy: String,
  ): UserProfile {
    delay(350)
    val cleanPhone = phone.trim()
    val cleanName = name.trim().ifBlank { "کاربر ${cleanPhone.takeLast(4)}" }
    context.classyPrefsDataStore.edit {
      it[Keys.IS_LOGGED_IN] = true
      it[Keys.USER_PHONE] = cleanPhone
      it[Keys.USER_NAME] = cleanName
      it[Keys.GRADE_ID] = gradeId
      it[Keys.FIELD_OF_STUDY] = fieldOfStudy
    }
    return UserProfile(
      name = cleanName,
      phoneNumber = cleanPhone,
      gradeId = gradeId,
      fieldOfStudy = fieldOfStudy,
    )
  }

  override suspend fun logout() {
    context.classyPrefsDataStore.edit { it[Keys.IS_LOGGED_IN] = false }
  }

  override suspend fun updateProfile(name: String, gradeId: Int, fieldOfStudy: String) {
    context.classyPrefsDataStore.edit {
      it[Keys.USER_NAME] = name.ifBlank { "amzin" }
      it[Keys.GRADE_ID] = gradeId
      it[Keys.FIELD_OF_STUDY] = fieldOfStudy
    }
  }

  override suspend fun updatePlan(tier: SubscriptionTier) {
    context.classyPrefsDataStore.edit { it[Keys.PLAN_TIER] = tier.name }
  }

  override fun getBooksForGrade(gradeId: Int): List<Textbook> =
    CurriculumCatalog.booksForGrade(gradeId)

  override suspend fun askTextbookAi(
    prompt: String,
    thinkingEnabled: Boolean,
    gradeId: Int,
    imageUri: String?,
    bookHint: Textbook?,
    language: AppLanguage,
  ): ChatMessage {
    delay(if (thinkingEnabled) 1100 else 650)

    val books = CurriculumCatalog.booksForGrade(gradeId)
    val matchedBook =
      bookHint
        ?: books.firstOrNull { book ->
          prompt.contains(book.title.substringBefore(" ("), ignoreCase = true) ||
            prompt.contains(book.code)
        }
        ?: inferBookFromKeywords(prompt, books)

    val matchedLesson =
      matchedBook.lessons.firstOrNull { lesson ->
        prompt.contains(lesson.title, ignoreCase = true) ||
          lesson.keyPoints.any { kp ->
            kp.split(" ").any { token -> token.length > 3 && prompt.contains(token, ignoreCase = true) }
          }
      } ?: matchedBook.lessons.first()

    val thinkingText =
      if (thinkingEnabled) {
        if (language == AppLanguage.FA) {
          "۱. شناسایی کتاب مرتبط: «${matchedBook.title}» (کد ${matchedBook.code})\n" +
            "۲. تطبیق پرسش با سرفصل «${matchedLesson.title}» (صفحات ${matchedLesson.pageStart} تا ${matchedLesson.pageEnd})\n" +
            "۳. استخراج نکات کلیدی رسمی کتاب درسی و تنظیم پاسخ گام‌به‌گام."
        } else {
          "1. Matched textbook: ${matchedBook.titleEn} (Code ${matchedBook.code})\n" +
            "2. Located section: ${matchedLesson.title} (Pages ${matchedLesson.pageStart}-${matchedLesson.pageEnd})\n" +
            "3. Synthesizing a concise textbook-grounded explanation."
        }
      } else {
        null
      }

    val imageNote =
      if (imageUri != null) {
        if (language == AppLanguage.FA) {
          "تصویر ارسالی شما بررسی شد.\n\n"
        } else {
          "Your attached question image was analyzed.\n\n"
        }
      } else {
        ""
      }

    val replyBody =
      if (language == AppLanguage.FA) {
        buildString {
          append(imageNote)
          append("بر اساس **${matchedBook.title}** (${matchedLesson.title}):\n\n")
          append(matchedLesson.summary)
          append("\n\nنکات کلیدی کتاب درسی:\n")
          matchedLesson.keyPoints.forEach { point -> append("• $point\n") }
          append("\n(نسخهٔ پوسته آزمایشی: پس از اتصال به API سرور classyai.ir، پاسخ کامل از موتور RAG کتاب‌های درسی دریافت می‌شود.)")
        }
      } else {
        buildString {
          append(imageNote)
          append("Based on **${matchedBook.titleEn}** (${matchedLesson.title}):\n\n")
          append(matchedLesson.summary)
          append("\n\nKey textbook points:\n")
          matchedLesson.keyPoints.forEach { point -> append("• $point\n") }
          append("\n(Prototype shell mode: once connected to the classyai.ir backend API, full RAG responses will stream live.)")
        }
      }

    return ChatMessage(
      id = UUID.randomUUID().toString(),
      isFromUser = false,
      text = replyBody.trim(),
      usedThinking = thinkingEnabled,
      thinkingSummary = thinkingText,
      citedBookTitle = matchedBook.title,
      citedPages = "صفحه ${matchedLesson.pageStart} تا ${matchedLesson.pageEnd}",
      timestampLabel = "اکنون",
    )
  }

  private fun inferBookFromKeywords(prompt: String, books: List<Textbook>): Textbook {
    val p = prompt.lowercase()
    val code =
      when {
        listOf("ریاضی", "معادله", "زاویه", "توان", "گویا", "کسر", "math").any { p.contains(it) } -> "805"
        listOf("علوم", "اتم", "نورون", "مغز", "الکتریسیته", "مخلوط", "science").any { p.contains(it) } -> "806"
        listOf("قرآن", "مد", "سوره", "تلاوت", "لقمان").any { p.contains(it) } -> "801"
        listOf("عربی", "مضارع", "ماضی", "فعل").any { p.contains(it) } -> "809"
        listOf("english", "انگلیسی", "nationality", "can").any { p.contains(it) } -> "810"
        listOf("فارسی", "تشبیه", "سعدی", "گلستان").any { p.contains(it) } -> "803"
        listOf("پیام", "نماز", "توکل", "پناهگاه").any { p.contains(it) } -> "802"
        else -> null
      }
    return books.firstOrNull { it.code.endsWith(code?.takeLast(2) ?: "") } ?: books.first()
  }

  override suspend fun generateExam(
    book: Textbook,
    selectedLessons: List<TextbookLesson>,
    mcqCount: Int,
    trueFalseCount: Int,
    fillBlankCount: Int,
    descriptiveCount: Int,
    difficulty: ExamDifficulty,
  ): List<ExamQuestion> {
    delay(550)
    return CurriculumCatalog.generateQuestionsForExam(
      book = book,
      selectedLessons = selectedLessons,
      mcqCount = mcqCount,
      trueFalseCount = trueFalseCount,
      fillBlankCount = fillBlankCount,
      descriptiveCount = descriptiveCount,
      difficulty = difficulty,
    )
  }

  override fun gradeExam(
    book: Textbook,
    difficulty: ExamDifficulty,
    questions: List<ExamQuestion>,
    userAnswers: Map<String, String>,
  ): CompletedExam {
    var correct = 0
    for (q in questions) {
      val ans = userAnswers[q.id]?.trim().orEmpty()
      val isRight =
        when (q.type) {
          QuestionType.MULTIPLE_CHOICE,
          QuestionType.TRUE_FALSE -> ans == q.correctAnswer
          QuestionType.FILL_BLANK ->
            ans.equals(q.correctAnswer, ignoreCase = true) ||
              (ans.isNotBlank() && q.correctAnswer.contains(ans, ignoreCase = true))
          QuestionType.DESCRIPTIVE -> ans.length >= 8
        }
      if (isRight) correct++
    }
    val score = if (questions.isEmpty()) 0f else (correct.toFloat() / questions.size.toFloat()) * 20f
    return CompletedExam(
      id = UUID.randomUUID().toString(),
      bookTitle = book.title,
      bookCode = book.code,
      difficulty = difficulty,
      dateLabel = "امروز",
      totalQuestions = questions.size,
      correctCount = correct,
      scoreOutOf20 = score,
      questions = questions,
      userAnswers = userAnswers,
    )
  }

  override fun initialSampleNotes(): List<StudyNote> =
    listOf(
      StudyNote(
        id = "note_1",
        title = "فرمول زاویه‌های چندضلعی‌ها",
        content = "مجموع زاویه‌های داخلی n-ضلعی محدب = (n - 2) × 180\nمجموع زاویه‌های خارجی همیشه ۳۶۰ درجه است.",
        bookTitle = "ریاضی (هشتم)",
        updatedAtLabel = "امروز",
        isPinned = true,
      ),
      StudyNote(
        id = "note_2",
        title = "بخش‌های دستگاه عصبی",
        content = "مخ: تفکر و اراده | مخچه: حفظ تعادل | ساقهٔ مغز: تنظیم تنفس و ضربان قلب.",
        bookTitle = "علوم تجربی (هشتم)",
        updatedAtLabel = "دیروز",
        isPinned = false,
      ),
    )

  override fun initialPersonalBooks(): List<PersonalBook> = emptyList()
}
