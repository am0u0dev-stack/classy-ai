package com.example.core

import androidx.compose.runtime.Immutable

enum class ThemeMode {
  LIGHT,
  DARK,
  AUTO,
}

enum class AppLanguage {
  FA,
  EN,
}

enum class LayoutAlignment {
  AUTO,
  RTL,
  LTR,
}

enum class AppScreen {
  CHAT,
  EXAM,
  LIBRARY,
  NOTES,
}

enum class SubscriptionTier {
  FREE,
  PLUS,
  PRO,
}

@Immutable
data class UserProfile(
  val id: String = "usr_demo_01",
  val name: String = "amzin",
  val phoneNumber: String = "09044744208",
  val gradeId: Int = 8,
  val fieldOfStudy: String = "عمومی",
  val planTier: SubscriptionTier = SubscriptionTier.FREE,
  val dailyMessagesUsed: Int = 4,
  val dailyMessagesLimit: Int = 20,
  val dailyExamsUsed: Int = 1,
  val dailyExamsLimit: Int = 5,
  val walletBalanceToman: Int = 25000,
  val referralCode: String = "CLASSY-AMZ8",
  val invitedFriendsCount: Int = 2,
)

@Immutable
data class ChatMessage(
  val id: String,
  val isFromUser: Boolean,
  val text: String,
  val imageUri: String? = null,
  val usedThinking: Boolean = false,
  val thinkingSummary: String? = null,
  val citedBookTitle: String? = null,
  val citedPages: String? = null,
  val timestampLabel: String = "",
)

@Immutable
data class ChatConversation(
  val id: String,
  val title: String,
  val updatedAtLabel: String,
  val bookTag: String? = null,
  val messages: List<ChatMessage>,
)

@Immutable
data class TextbookLesson(
  val id: String,
  val title: String,
  val pageStart: Int,
  val pageEnd: Int,
  val summary: String,
  val keyPoints: List<String>,
)

@Immutable
data class Textbook(
  val id: String,
  val code: String,
  val title: String,
  val titleEn: String,
  val gradeId: Int,
  val categoryLabel: String,
  val isTalentedTrack: Boolean = false,
  val totalPages: Int = 140,
  val lessons: List<TextbookLesson>,
)

@Immutable
data class PersonalBook(
  val id: String,
  val title: String,
  val subject: String,
  val pageCount: Int,
  val addedAtLabel: String,
)

enum class QuestionType {
  MULTIPLE_CHOICE,
  TRUE_FALSE,
  FILL_BLANK,
  DESCRIPTIVE,
}

enum class ExamDifficulty {
  EASY,
  MEDIUM,
  HARD,
}

@Immutable
data class ExamQuestion(
  val id: String,
  val type: QuestionType,
  val prompt: String,
  val options: List<String> = emptyList(),
  val correctAnswer: String,
  val explanation: String,
  val lessonTitle: String,
  val pageRef: String,
)

@Immutable
data class CompletedExam(
  val id: String,
  val bookTitle: String,
  val bookCode: String,
  val difficulty: ExamDifficulty,
  val dateLabel: String,
  val totalQuestions: Int,
  val correctCount: Int,
  val scoreOutOf20: Float,
  val questions: List<ExamQuestion>,
  val userAnswers: Map<String, String>,
)

@Immutable
data class StudyNote(
  val id: String,
  val title: String,
  val content: String,
  val bookTitle: String,
  val updatedAtLabel: String,
  val isPinned: Boolean = false,
)

enum class DrawerSheet {
  NONE,
  USAGE,
  SUBSCRIPTION,
  WALLET,
  PROFILE_SETTINGS,
  SERVER_CONFIG,
  TERMS_PRIVACY,
}
