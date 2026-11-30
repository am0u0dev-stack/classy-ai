package com.example.ui

import android.app.Application
import androidx.compose.runtime.Immutable
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.AppLanguage
import com.example.core.AppScreen
import com.example.core.AppStrings
import com.example.core.ChatConversation
import com.example.core.ChatMessage
import com.example.core.CompletedExam
import com.example.core.DrawerSheet
import com.example.core.ExamDifficulty
import com.example.core.ExamQuestion
import com.example.core.LayoutAlignment
import com.example.core.PersonalBook
import com.example.core.StudyNote
import com.example.core.SubscriptionTier
import com.example.core.Textbook
import com.example.core.ThemeMode
import com.example.core.UserProfile
import com.example.data.ClassyRepository
import com.example.data.PrototypeClassyRepository
import com.example.data.api.ClassyApiConfig
import java.util.UUID
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@Immutable
data class AuthModalState(
  val isVisible: Boolean = false,
  val step: Int = 1, // 1 = phone input, 2 = 6-digit OTP, 3 = name & grade
  val phoneInput: String = "",
  val otpInput: String = "",
  val nameInput: String = "",
  val selectedGradeId: Int = 8,
  val selectedFieldOfStudy: String = "عمومی",
  val resendSecondsLeft: Int = 59,
  val isLoading: Boolean = false,
  val errorMessage: String? = null,
)

@Immutable
data class ExamBuilderState(
  val selectedBookId: String = "book_801",
  val selectedLessonIds: Set<String> = emptySet(),
  val useCustomPageRange: Boolean = false,
  val customPageStart: String = "",
  val customPageEnd: String = "",
  val mcqCount: Int = 5,
  val trueFalseCount: Int = 0,
  val fillBlankCount: Int = 0,
  val descriptiveCount: Int = 0,
  val difficulty: ExamDifficulty = ExamDifficulty.MEDIUM,
  val isGenerating: Boolean = false,
  val validationError: String? = null,
  val activeExamBook: Textbook? = null,
  val activeExamQuestions: List<ExamQuestion> = emptyList(),
  val activeUserAnswers: Map<String, String> = emptyMap(),
  val activeQuestionIndex: Int = 0,
  val activeResult: CompletedExam? = null,
  val isReviewingHistory: Boolean = false,
) {
  val totalSelectedQuestions: Int
    get() = mcqCount + trueFalseCount + fillBlankCount + descriptiveCount
}

@Immutable
data class MainUiState(
  val currentScreen: AppScreen = AppScreen.CHAT,
  val themeMode: ThemeMode = ThemeMode.DARK,
  val language: AppLanguage = AppLanguage.FA,
  val alignment: LayoutAlignment = LayoutAlignment.AUTO,
  val isLoggedIn: Boolean = false,
  val user: UserProfile = UserProfile(),
  val apiBaseUrl: String = ClassyApiConfig.DEFAULT_BASE_URL,
  val authModal: AuthModalState = AuthModalState(),
  val activeDrawerSheet: DrawerSheet = DrawerSheet.NONE,
  val isAccountMenuExpanded: Boolean = false,
  // Chat
  val conversations: List<ChatConversation> = emptyList(),
  val activeConversationId: String? = null,
  val chatInput: String = "",
  val isThinkingMode: Boolean = false,
  val attachedImageUri: String? = null,
  val isAiResponding: Boolean = false,
  val chatBookHint: Textbook? = null,
  // Library
  val books: List<Textbook> = emptyList(),
  val personalBooks: List<PersonalBook> = emptyList(),
  val libraryTabIndex: Int = 0,
  val librarySearchQuery: String = "",
  val readingBook: Textbook? = null,
  val showAddPersonalBookDialog: Boolean = false,
  // Exam
  val examBuilder: ExamBuilderState = ExamBuilderState(),
  val examHistory: List<CompletedExam> = emptyList(),
  // Notes
  val notes: List<StudyNote> = emptyList(),
  val notesSearchQuery: String = "",
  val editingNote: StudyNote? = null,
  val showNoteEditor: Boolean = false,
  // Feedback
  val snackbarMessage: String? = null,
) {
  val strings: AppStrings
    get() = AppStrings.forLanguage(language)

  val activeConversation: ChatConversation?
    get() = conversations.firstOrNull { it.id == activeConversationId }
}

class MainViewModel(application: Application) : AndroidViewModel(application) {

  private val repository: ClassyRepository = PrototypeClassyRepository(application.applicationContext)

  private val _uiState =
    MutableStateFlow(
      MainUiState(
        books = repository.getBooksForGrade(8),
        notes = repository.initialSampleNotes(),
        personalBooks = repository.initialPersonalBooks(),
      )
    )
  val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

  private var otpTimerJob: Job? = null

  init {
    viewModelScope.launch {
      repository.settingsFlow.collect { prefs ->
        val gradeBooks = repository.getBooksForGrade(prefs.gradeId)
        _uiState.update { current ->
          val currentBookValid = gradeBooks.any { it.id == current.examBuilder.selectedBookId }
          current.copy(
            themeMode = prefs.themeMode,
            language = prefs.language,
            alignment = prefs.alignment,
            isLoggedIn = prefs.isLoggedIn,
            apiBaseUrl = prefs.apiBaseUrl,
            user =
              current.user.copy(
                name = prefs.userName,
                phoneNumber = prefs.userPhone,
                gradeId = prefs.gradeId,
                fieldOfStudy = prefs.fieldOfStudy,
                planTier = prefs.planTier,
              ),
            books = gradeBooks,
            examBuilder =
              if (currentBookValid) current.examBuilder
              else
                current.examBuilder.copy(
                  selectedBookId = gradeBooks.firstOrNull()?.id ?: "book_801",
                  selectedLessonIds = emptySet(),
                ),
          )
        }
      }
    }
  }

  fun navigateTo(screen: AppScreen) {
    _uiState.update { it.copy(currentScreen = screen) }
  }

  fun cycleThemeMode() {
    val next =
      when (_uiState.value.themeMode) {
        ThemeMode.DARK -> ThemeMode.LIGHT
        ThemeMode.LIGHT -> ThemeMode.DARK
        ThemeMode.AUTO -> ThemeMode.LIGHT
      }
    setThemeMode(next)
  }

  fun setThemeMode(mode: ThemeMode) {
    viewModelScope.launch { repository.saveThemeMode(mode) }
  }

  fun setLanguage(language: AppLanguage) {
    viewModelScope.launch { repository.saveLanguage(language) }
  }

  fun setAlignment(alignment: LayoutAlignment) {
    viewModelScope.launch { repository.saveAlignment(alignment) }
  }

  fun toggleAccountMenuExpanded() {
    _uiState.update { it.copy(isAccountMenuExpanded = !it.isAccountMenuExpanded) }
  }

  fun openSheet(sheet: DrawerSheet) {
    _uiState.update { it.copy(activeDrawerSheet = sheet) }
  }

  fun closeSheet() {
    _uiState.update { it.copy(activeDrawerSheet = DrawerSheet.NONE) }
  }

  fun consumeSnackbar() {
    _uiState.update { it.copy(snackbarMessage = null) }
  }

  // --- Auth Flow ---

  fun openAuthModal() {
    _uiState.update {
      it.copy(
        authModal = AuthModalState(isVisible = true, step = 1, phoneInput = "", otpInput = "")
      )
    }
  }

  fun closeAuthModal() {
    otpTimerJob?.cancel()
    _uiState.update { it.copy(authModal = AuthModalState(isVisible = false)) }
  }

  fun onAuthPhoneChanged(phone: String) {
    val filtered = phone.filter { it.isDigit() }.take(11)
    _uiState.update {
      it.copy(authModal = it.authModal.copy(phoneInput = filtered, errorMessage = null))
    }
  }

  fun sendOtpCode() {
    val phone = _uiState.value.authModal.phoneInput.trim()
    val strings = _uiState.value.strings
    if (phone.length != 11 || !phone.startsWith("09")) {
      _uiState.update {
        it.copy(authModal = it.authModal.copy(errorMessage = strings.invalidPhoneError))
      }
      return
    }
    _uiState.update {
      it.copy(
        authModal =
          it.authModal.copy(
            step = 2,
            otpInput = "",
            resendSecondsLeft = 59,
            errorMessage = null,
          )
      )
    }
    startOtpCountdown()
  }

  fun backToPhoneStep() {
    otpTimerJob?.cancel()
    _uiState.update {
      it.copy(authModal = it.authModal.copy(step = 1, otpInput = "", errorMessage = null))
    }
  }

  fun resendOtp() {
    if (_uiState.value.authModal.resendSecondsLeft > 0) return
    _uiState.update {
      it.copy(authModal = it.authModal.copy(resendSecondsLeft = 59, errorMessage = null))
    }
    startOtpCountdown()
  }

  private fun startOtpCountdown() {
    otpTimerJob?.cancel()
    otpTimerJob =
      viewModelScope.launch {
        while (_uiState.value.authModal.resendSecondsLeft > 0) {
          delay(1000)
          _uiState.update { state ->
            val current = state.authModal.resendSecondsLeft
            if (current > 0) {
              state.copy(authModal = state.authModal.copy(resendSecondsLeft = current - 1))
            } else {
              state
            }
          }
        }
      }
  }

  fun onOtpChanged(otp: String) {
    val filtered = otp.filter { it.isDigit() }.take(6)
    _uiState.update {
      it.copy(authModal = it.authModal.copy(otpInput = filtered, errorMessage = null))
    }
  }

  fun verifyOtpAndLogin() {
    val modal = _uiState.value.authModal
    val strings = _uiState.value.strings
    if (modal.otpInput.length < 6) {
      _uiState.update { it.copy(authModal = it.authModal.copy(errorMessage = strings.invalidOtpError)) }
      return
    }
    otpTimerJob?.cancel()
    _uiState.update {
      it.copy(
        authModal =
          it.authModal.copy(
            step = 3,
            errorMessage = null,
          )
      )
    }
  }

  fun onAuthNameChanged(name: String) {
    _uiState.update {
      it.copy(authModal = it.authModal.copy(nameInput = name, errorMessage = null))
    }
  }

  fun onAuthGradeChanged(gradeId: Int) {
    _uiState.update { state ->
      val currentField = state.authModal.selectedFieldOfStudy
      val nextField =
        if (gradeId <= 9 && currentField !in listOf("عمومی", "استعدادهای درخشان (سمپاد)")) {
          "عمومی"
        } else if (gradeId >= 10 && currentField in listOf("عمومی", "استعدادهای درخشان (سمپاد)")) {
          "علوم تجربی"
        } else {
          currentField
        }
      state.copy(
        authModal =
          state.authModal.copy(
            selectedGradeId = gradeId,
            selectedFieldOfStudy = nextField,
            errorMessage = null,
          )
      )
    }
  }

  fun onAuthFieldChanged(field: String) {
    _uiState.update {
      it.copy(authModal = it.authModal.copy(selectedFieldOfStudy = field, errorMessage = null))
    }
  }

  fun completeRegistrationAndLogin() {
    val modal = _uiState.value.authModal
    val strings = _uiState.value.strings
    if (modal.nameInput.trim().isEmpty()) {
      _uiState.update {
        it.copy(authModal = it.authModal.copy(errorMessage = strings.invalidNameError))
      }
      return
    }
    viewModelScope.launch {
      _uiState.update { it.copy(authModal = it.authModal.copy(isLoading = true)) }
      val profile =
        repository.loginWithPhone(
          phone = modal.phoneInput,
          name = modal.nameInput,
          gradeId = modal.selectedGradeId,
          fieldOfStudy = modal.selectedFieldOfStudy,
        )
      val hasPendingQuestion =
        _uiState.value.chatInput.isNotBlank() || _uiState.value.attachedImageUri != null
      _uiState.update {
        it.copy(
          authModal = AuthModalState(isVisible = false),
          isLoggedIn = true,
          user =
            it.user.copy(
              name = profile.name,
              phoneNumber = profile.phoneNumber,
              gradeId = profile.gradeId,
              fieldOfStudy = profile.fieldOfStudy,
            ),
        )
      }
      if (hasPendingQuestion) {
        sendChatMessage()
      }
    }
  }

  fun logout() {
    viewModelScope.launch {
      repository.logout()
      _uiState.update {
        it.copy(
          isLoggedIn = false,
          isAccountMenuExpanded = false,
          activeDrawerSheet = DrawerSheet.NONE,
          currentScreen = AppScreen.CHAT,
        )
      }
    }
  }

  // --- Chat ---

  fun onChatInputChanged(text: String) {
    _uiState.update { it.copy(chatInput = text) }
  }

  fun toggleThinkingMode() {
    _uiState.update { it.copy(isThinkingMode = !it.isThinkingMode) }
  }

  fun setAttachedImage(uri: String?) {
    _uiState.update { it.copy(attachedImageUri = uri) }
  }

  fun startNewChat(bookHint: Textbook? = null) {
    _uiState.update {
      it.copy(
        currentScreen = AppScreen.CHAT,
        activeConversationId = null,
        chatInput = "",
        attachedImageUri = null,
        chatBookHint = bookHint,
      )
    }
  }

  fun selectConversation(conversationId: String) {
    _uiState.update {
      it.copy(
        currentScreen = AppScreen.CHAT,
        activeConversationId = conversationId,
      )
    }
  }

  fun deleteConversation(conversationId: String) {
    _uiState.update { state ->
      val remaining = state.conversations.filterNot { it.id == conversationId }
      val nextActive =
        if (state.activeConversationId == conversationId) remaining.firstOrNull()?.id
        else state.activeConversationId
      state.copy(conversations = remaining, activeConversationId = nextActive)
    }
  }

  fun sendChatMessage() {
    val state = _uiState.value
    if (!state.isLoggedIn) {
      openAuthModal()
      return
    }
    val prompt = state.chatInput.trim()
    val imageUri = state.attachedImageUri
    if (prompt.isEmpty() && imageUri == null) return
    if (state.isAiResponding) return

    val effectivePrompt =
      prompt.ifEmpty {
        if (state.language == AppLanguage.FA) "لطفاً این تصویر سؤال درسی را توضیح بده و حل کن."
        else "Please explain and solve the question in this image."
      }

    val userMessage =
      ChatMessage(
        id = UUID.randomUUID().toString(),
        isFromUser = true,
        text = effectivePrompt,
        imageUri = imageUri,
        timestampLabel = "اکنون",
      )

    val existingConvId = state.activeConversationId
    val convId = existingConvId ?: UUID.randomUUID().toString()
    val convTitle = effectivePrompt.take(36) + if (effectivePrompt.length > 36) "..." else ""

    _uiState.update { cur ->
      val updatedConversations =
        if (existingConvId == null) {
          listOf(
            ChatConversation(
              id = convId,
              title = convTitle,
              updatedAtLabel = "اکنون",
              bookTag = cur.chatBookHint?.title,
              messages = listOf(userMessage),
            )
          ) + cur.conversations
        } else {
          cur.conversations.map { conv ->
            if (conv.id == existingConvId) {
              conv.copy(messages = conv.messages + userMessage, updatedAtLabel = "اکنون")
            } else {
              conv
            }
          }
        }
      cur.copy(
        conversations = updatedConversations,
        activeConversationId = convId,
        chatInput = "",
        attachedImageUri = null,
        isAiResponding = true,
        user = cur.user.copy(dailyMessagesUsed = (cur.user.dailyMessagesUsed + 1).coerceAtMost(cur.user.dailyMessagesLimit)),
      )
    }

    viewModelScope.launch {
      val reply =
        repository.askTextbookAi(
          prompt = effectivePrompt,
          thinkingEnabled = state.isThinkingMode,
          gradeId = state.user.gradeId,
          imageUri = imageUri,
          bookHint = state.chatBookHint,
          language = state.language,
        )
      _uiState.update { cur ->
        cur.copy(
          isAiResponding = false,
          conversations =
            cur.conversations.map { conv ->
              if (conv.id == convId) conv.copy(messages = conv.messages + reply) else conv
            },
        )
      }
    }
  }

  fun saveMessageToNotes(message: ChatMessage) {
    val newNote =
      StudyNote(
        id = UUID.randomUUID().toString(),
        title = message.citedBookTitle ?: _uiState.value.strings.notesNav,
        content = message.text,
        bookTitle = message.citedBookTitle ?: "",
        updatedAtLabel = if (_uiState.value.language == AppLanguage.FA) "اکنون" else "Just now",
      )
    _uiState.update {
      it.copy(
        notes = listOf(newNote) + it.notes,
        snackbarMessage = it.strings.savedToNotesToast,
      )
    }
  }

  // --- Library ---

  fun setLibraryTab(index: Int) {
    _uiState.update { it.copy(libraryTabIndex = index) }
  }

  fun onLibrarySearchChanged(query: String) {
    _uiState.update { it.copy(librarySearchQuery = query) }
  }

  fun openBookReader(book: Textbook) {
    _uiState.update { it.copy(readingBook = book) }
  }

  fun closeBookReader() {
    _uiState.update { it.copy(readingBook = null) }
  }

  fun askAboutBook(book: Textbook) {
    _uiState.update {
      it.copy(
        readingBook = null,
        currentScreen = AppScreen.CHAT,
        activeConversationId = null,
        chatBookHint = book,
        chatInput =
          if (it.language == AppLanguage.FA) "مهم‌ترین مفاهیم کتاب ${book.title} را خلاصه کن."
          else "Summarize the key concepts of ${book.titleEn}.",
      )
    }
  }

  fun openExamForBook(book: Textbook) {
    _uiState.update {
      it.copy(
        readingBook = null,
        currentScreen = AppScreen.EXAM,
        examBuilder =
          it.examBuilder.copy(
            selectedBookId = book.id,
            selectedLessonIds = emptySet(),
            validationError = null,
          ),
      )
    }
  }

  fun setShowAddPersonalBookDialog(show: Boolean) {
    _uiState.update { it.copy(showAddPersonalBookDialog = show) }
  }

  fun addPersonalBook(title: String, subject: String, pages: Int) {
    if (title.isBlank()) return
    val item =
      PersonalBook(
        id = UUID.randomUUID().toString(),
        title = title.trim(),
        subject = subject.ifBlank { "جزوه شخصی" },
        pageCount = pages.coerceIn(1, 500),
        addedAtLabel = if (_uiState.value.language == AppLanguage.FA) "امروز" else "Today",
      )
    _uiState.update {
      it.copy(
        personalBooks = listOf(item) + it.personalBooks,
        showAddPersonalBookDialog = false,
      )
    }
  }

  fun removePersonalBook(id: String) {
    _uiState.update { it.copy(personalBooks = it.personalBooks.filterNot { b -> b.id == id }) }
  }

  // --- Exam Builder & Runner ---

  fun selectExamBook(bookId: String) {
    _uiState.update {
      it.copy(
        examBuilder =
          it.examBuilder.copy(
            selectedBookId = bookId,
            selectedLessonIds = emptySet(),
            validationError = null,
          )
      )
    }
  }

  fun toggleExamLesson(lessonId: String) {
    _uiState.update { state ->
      val current = state.examBuilder.selectedLessonIds
      val updated = if (current.contains(lessonId)) current - lessonId else current + lessonId
      state.copy(
        examBuilder = state.examBuilder.copy(selectedLessonIds = updated, validationError = null)
      )
    }
  }

  fun toggleSelectAllLessons() {
    _uiState.update { state ->
      val book = state.books.firstOrNull { it.id == state.examBuilder.selectedBookId }
      val allIds = book?.lessons?.map { it.id }?.toSet().orEmpty()
      val next = if (state.examBuilder.selectedLessonIds.size == allIds.size) emptySet() else allIds
      state.copy(
        examBuilder = state.examBuilder.copy(selectedLessonIds = next, validationError = null)
      )
    }
  }

  fun toggleCustomPageRange() {
    _uiState.update { state ->
      state.copy(
        examBuilder =
          state.examBuilder.copy(
            useCustomPageRange = !state.examBuilder.useCustomPageRange,
            validationError = null,
          )
      )
    }
  }

  fun onCustomPageRangeChanged(start: String, end: String) {
    _uiState.update { state ->
      state.copy(
        examBuilder =
          state.examBuilder.copy(
            customPageStart = start.filter { it.isDigit() }.take(3),
            customPageEnd = end.filter { it.isDigit() }.take(3),
            validationError = null,
          )
      )
    }
  }

  fun adjustQuestionCount(
    mcqDelta: Int = 0,
    tfDelta: Int = 0,
    fillDelta: Int = 0,
    descDelta: Int = 0,
  ) {
    _uiState.update { state ->
      val eb = state.examBuilder
      val newMcq = (eb.mcqCount + mcqDelta).coerceAtLeast(0)
      val newTf = (eb.trueFalseCount + tfDelta).coerceAtLeast(0)
      val newFill = (eb.fillBlankCount + fillDelta).coerceAtLeast(0)
      val newDesc = (eb.descriptiveCount + descDelta).coerceAtLeast(0)
      val total = newMcq + newTf + newFill + newDesc
      if (total > 30) return@update state
      state.copy(
        examBuilder =
          eb.copy(
            mcqCount = newMcq,
            trueFalseCount = newTf,
            fillBlankCount = newFill,
            descriptiveCount = newDesc,
            validationError = null,
          )
      )
    }
  }

  fun setExamDifficulty(difficulty: ExamDifficulty) {
    _uiState.update {
      it.copy(examBuilder = it.examBuilder.copy(difficulty = difficulty))
    }
  }

  fun buildAndStartExam() {
    val state = _uiState.value
    val eb = state.examBuilder
    val book = state.books.firstOrNull { it.id == eb.selectedBookId } ?: return
    val strings = state.strings

    if (eb.totalSelectedQuestions == 0) {
      _uiState.update {
        it.copy(examBuilder = eb.copy(validationError = strings.selectAtLeastOneQuestion))
      }
      return
    }

    val chosenLessons =
      if (eb.useCustomPageRange) {
        val start = eb.customPageStart.toIntOrNull() ?: 1
        val end = eb.customPageEnd.toIntOrNull() ?: book.totalPages
        book.lessons.filter { it.pageEnd >= start && it.pageStart <= end }.ifEmpty { book.lessons }
      } else {
        book.lessons.filter { it.id in eb.selectedLessonIds }.ifEmpty { book.lessons }
      }

    _uiState.update {
      it.copy(examBuilder = eb.copy(isGenerating = true, validationError = null))
    }

    viewModelScope.launch {
      val questions =
        repository.generateExam(
          book = book,
          selectedLessons = chosenLessons,
          mcqCount = eb.mcqCount,
          trueFalseCount = eb.trueFalseCount,
          fillBlankCount = eb.fillBlankCount,
          descriptiveCount = eb.descriptiveCount,
          difficulty = eb.difficulty,
        )
      _uiState.update { cur ->
        cur.copy(
          examBuilder =
            cur.examBuilder.copy(
              isGenerating = false,
              activeExamBook = book,
              activeExamQuestions = questions,
              activeUserAnswers = emptyMap(),
              activeQuestionIndex = 0,
              activeResult = null,
              isReviewingHistory = false,
            ),
          user =
            cur.user.copy(
              dailyExamsUsed = (cur.user.dailyExamsUsed + 1).coerceAtMost(cur.user.dailyExamsLimit)
            ),
        )
      }
    }
  }

  fun answerExamQuestion(questionId: String, answer: String) {
    _uiState.update { state ->
      val updated = state.examBuilder.activeUserAnswers + (questionId to answer)
      state.copy(examBuilder = state.examBuilder.copy(activeUserAnswers = updated))
    }
  }

  fun setActiveExamQuestionIndex(index: Int) {
    _uiState.update { state ->
      val max = (state.examBuilder.activeExamQuestions.size - 1).coerceAtLeast(0)
      state.copy(examBuilder = state.examBuilder.copy(activeQuestionIndex = index.coerceIn(0, max)))
    }
  }

  fun submitAndGradeExam() {
    val eb = _uiState.value.examBuilder
    val book = eb.activeExamBook ?: return
    val result =
      repository.gradeExam(
        book = book,
        difficulty = eb.difficulty,
        questions = eb.activeExamQuestions,
        userAnswers = eb.activeUserAnswers,
      )
    _uiState.update { state ->
      state.copy(
        examBuilder = state.examBuilder.copy(activeResult = result),
        examHistory = listOf(result) + state.examHistory,
      )
    }
  }

  fun openHistoryExamReview(exam: CompletedExam) {
    _uiState.update { state ->
      state.copy(
        examBuilder =
          state.examBuilder.copy(
            activeExamQuestions = exam.questions,
            activeUserAnswers = exam.userAnswers,
            activeResult = exam,
            isReviewingHistory = true,
          )
      )
    }
  }

  fun closeActiveExam() {
    _uiState.update { state ->
      state.copy(
        examBuilder =
          state.examBuilder.copy(
            activeExamBook = null,
            activeExamQuestions = emptyList(),
            activeUserAnswers = emptyMap(),
            activeResult = null,
            isReviewingHistory = false,
          )
      )
    }
  }

  // --- Notes ---

  fun onNotesSearchChanged(query: String) {
    _uiState.update { it.copy(notesSearchQuery = query) }
  }

  fun openNoteEditor(note: StudyNote? = null) {
    _uiState.update { it.copy(editingNote = note, showNoteEditor = true) }
  }

  fun closeNoteEditor() {
    _uiState.update { it.copy(editingNote = null, showNoteEditor = false) }
  }

  fun saveNote(title: String, content: String, bookTitle: String) {
    if (title.isBlank() && content.isBlank()) return
    val editing = _uiState.value.editingNote
    val nowLabel = if (_uiState.value.language == AppLanguage.FA) "اکنون" else "Just now"
    _uiState.update { state ->
      val updatedNotes =
        if (editing == null) {
          listOf(
            StudyNote(
              id = UUID.randomUUID().toString(),
              title = title.ifBlank { state.strings.newNoteCta },
              content = content,
              bookTitle = bookTitle,
              updatedAtLabel = nowLabel,
            )
          ) + state.notes
        } else {
          state.notes.map { n ->
            if (n.id == editing.id) {
              n.copy(
                title = title.ifBlank { n.title },
                content = content,
                bookTitle = bookTitle,
                updatedAtLabel = nowLabel,
              )
            } else {
              n
            }
          }
        }
      state.copy(notes = updatedNotes, editingNote = null, showNoteEditor = false)
    }
  }

  fun togglePinNote(noteId: String) {
    _uiState.update { state ->
      val updated =
        state.notes
          .map { if (it.id == noteId) it.copy(isPinned = !it.isPinned) else it }
          .sortedByDescending { it.isPinned }
      state.copy(notes = updated)
    }
  }

  fun deleteNote(noteId: String) {
    _uiState.update { state ->
      state.copy(notes = state.notes.filterNot { it.id == noteId })
    }
  }

  // --- Profile, Wallet, Subscription, Server Config ---

  fun updateUserProfile(name: String, gradeId: Int, fieldOfStudy: String) {
    viewModelScope.launch {
      repository.updateProfile(name, gradeId, fieldOfStudy)
      _uiState.update { it.copy(activeDrawerSheet = DrawerSheet.NONE) }
    }
  }

  fun activatePlan(tier: SubscriptionTier) {
    viewModelScope.launch {
      repository.updatePlan(tier)
      _uiState.update { state ->
        val newLimit =
          when (tier) {
            SubscriptionTier.FREE -> 20
            SubscriptionTier.PLUS -> 150
            SubscriptionTier.PRO -> 500
          }
        state.copy(
          user = state.user.copy(planTier = tier, dailyMessagesLimit = newLimit),
          activeDrawerSheet = DrawerSheet.NONE,
          snackbarMessage =
            if (state.language == AppLanguage.FA) "اشتراک آزمایشی با موفقیت فعال شد"
            else "Prototype plan activated",
        )
      }
    }
  }

  fun topUpWalletDemo(amountToman: Int) {
    _uiState.update { state ->
      state.copy(
        user = state.user.copy(walletBalanceToman = state.user.walletBalanceToman + amountToman),
        snackbarMessage =
          if (state.language == AppLanguage.FA) "کیف پول آزمایشی شارژ شد"
          else "Prototype wallet topped up",
      )
    }
  }

  fun updateApiBaseUrl(url: String) {
    viewModelScope.launch {
      repository.saveApiBaseUrl(url)
      _uiState.update {
        it.copy(
          activeDrawerSheet = DrawerSheet.NONE,
          snackbarMessage =
            if (it.language == AppLanguage.FA) "آدرس سرور ذخیره شد"
            else "Server endpoint saved",
        )
      }
    }
  }
}
