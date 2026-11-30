package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.core.AppLanguage
import com.example.core.AppScreen
import com.example.core.DrawerSheet
import com.example.core.LayoutAlignment
import com.example.ui.MainViewModel
import com.example.ui.components.AuthOtpModal
import com.example.ui.components.ClassyBackdrop
import com.example.ui.components.ClassyDrawerSheet
import com.example.ui.components.ClassyTopBar
import com.example.ui.components.DrawerAccountSheetHost
import com.example.ui.screens.ChatScreen
import com.example.ui.screens.ExamScreen
import com.example.ui.screens.LibraryScreen
import com.example.ui.screens.NotesScreen
import com.example.ui.theme.ClassyTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent { ClassyApp() }
  }
}

@Composable
fun ClassyApp(viewModel: MainViewModel = viewModel()) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()
  val strings = uiState.strings

  val resolvedDirection =
    when (uiState.alignment) {
      LayoutAlignment.RTL -> LayoutDirection.Rtl
      LayoutAlignment.LTR -> LayoutDirection.Ltr
      LayoutAlignment.AUTO ->
        if (uiState.language == AppLanguage.FA) LayoutDirection.Rtl else LayoutDirection.Ltr
    }

  val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
  val scope = rememberCoroutineScope()
  val snackbarHostState = remember { SnackbarHostState() }

  LaunchedEffect(uiState.snackbarMessage) {
    val msg = uiState.snackbarMessage
    if (msg != null) {
      snackbarHostState.showSnackbar(msg)
      viewModel.consumeSnackbar()
    }
  }

  // Handle back button gracefully when on secondary screens or when drawer is open
  BackHandler(enabled = drawerState.isOpen) {
    scope.launch { drawerState.close() }
  }
  BackHandler(enabled = !drawerState.isOpen && uiState.currentScreen != AppScreen.CHAT) {
    viewModel.navigateTo(AppScreen.CHAT)
  }

  CompositionLocalProvider(LocalLayoutDirection provides resolvedDirection) {
    ClassyTheme(
      themeMode = uiState.themeMode,
      usePersianTypography = uiState.language == AppLanguage.FA,
    ) {
      ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = uiState.isLoggedIn,
        drawerContent = {
          if (uiState.isLoggedIn) {
            ClassyDrawerSheet(
              uiState = uiState,
              onNavigate = { screen ->
                viewModel.navigateTo(screen)
                scope.launch { drawerState.close() }
              },
              onSelectConversation = { convId ->
                viewModel.selectConversation(convId)
                scope.launch { drawerState.close() }
              },
              onDeleteConversation = { convId -> viewModel.deleteConversation(convId) },
              onToggleAccountMenu = { viewModel.toggleAccountMenuExpanded() },
              onOpenSheet = { sheet ->
                scope.launch { drawerState.close() }
                viewModel.openSheet(sheet)
              },
              onThemeChange = { viewModel.setThemeMode(it) },
              onLanguageChange = { viewModel.setLanguage(it) },
              onAlignmentChange = { viewModel.setAlignment(it) },
              onLoginClick = {
                scope.launch { drawerState.close() }
                viewModel.openAuthModal()
              },
              onLogoutClick = {
                scope.launch { drawerState.close() }
                viewModel.logout()
              },
            )
          }
        },
      ) {
        ClassyBackdrop {
          Scaffold(
            containerColor = Color.Transparent,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
          ) { innerPadding ->
            Column(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
              val screenTitle =
                when (uiState.currentScreen) {
                  AppScreen.CHAT -> strings.chatNav
                  AppScreen.EXAM -> strings.examTitle
                  AppScreen.LIBRARY -> strings.libraryTitle
                  AppScreen.NOTES -> strings.notesTitle
                }

              ClassyTopBar(
                isLoggedIn = uiState.isLoggedIn,
                screenTitle = screenTitle,
                themeMode = uiState.themeMode,
                strings = strings,
                showNewChatAction =
                  uiState.currentScreen == AppScreen.CHAT && uiState.activeConversation != null,
                showBackForGuest =
                  !uiState.isLoggedIn && uiState.currentScreen != AppScreen.CHAT,
                onLoginClick = { viewModel.openAuthModal() },
                onToggleTheme = { viewModel.cycleThemeMode() },
                onOpenDrawer = {
                  if (uiState.isLoggedIn) {
                    scope.launch { drawerState.open() }
                  }
                },
                onNewChatClick = { viewModel.startNewChat() },
                onGuestBack = { viewModel.navigateTo(AppScreen.CHAT) },
              )

              Crossfade(
                targetState = uiState.currentScreen,
                label = "classy_screen_crossfade",
                modifier = Modifier.weight(1f),
              ) { screen ->
                when (screen) {
                  AppScreen.CHAT ->
                    ChatScreen(
                      uiState = uiState,
                      onInputChanged = viewModel::onChatInputChanged,
                      onToggleThinking = viewModel::toggleThinkingMode,
                      onAttachImage = viewModel::setAttachedImage,
                      onSend = viewModel::sendChatMessage,
                      onNavigateScreen = viewModel::navigateTo,
                      onSaveToNotes = viewModel::saveMessageToNotes,
                      onClearBookHint = { viewModel.startNewChat(null) },
                    )

                  AppScreen.EXAM ->
                    ExamScreen(
                      uiState = uiState,
                      onSelectBook = viewModel::selectExamBook,
                      onToggleLesson = viewModel::toggleExamLesson,
                      onToggleSelectAll = viewModel::toggleSelectAllLessons,
                      onToggleCustomPageRange = viewModel::toggleCustomPageRange,
                      onCustomPageRangeChange = viewModel::onCustomPageRangeChanged,
                      onAdjustQuestionCount = { mcq, tf, fill, desc ->
                        viewModel.adjustQuestionCount(mcq, tf, fill, desc)
                      },
                      onSelectDifficulty = viewModel::setExamDifficulty,
                      onBuildExam = viewModel::buildAndStartExam,
                      onAnswerQuestion = viewModel::answerExamQuestion,
                      onSelectQuestionIndex = viewModel::setActiveExamQuestionIndex,
                      onSubmitExam = viewModel::submitAndGradeExam,
                      onCloseActiveExam = viewModel::closeActiveExam,
                      onOpenHistoryExam = viewModel::openHistoryExamReview,
                    )

                  AppScreen.LIBRARY ->
                    LibraryScreen(
                      uiState = uiState,
                      onSelectTab = viewModel::setLibraryTab,
                      onSearchChange = viewModel::onLibrarySearchChanged,
                      onStudyBook = viewModel::openBookReader,
                      onCloseBookReader = viewModel::closeBookReader,
                      onAskAboutBook = viewModel::askAboutBook,
                      onExamFromBook = viewModel::openExamForBook,
                      onShowAddPersonalBook = viewModel::setShowAddPersonalBookDialog,
                      onAddPersonalBook = viewModel::addPersonalBook,
                      onRemovePersonalBook = viewModel::removePersonalBook,
                    )

                  AppScreen.NOTES ->
                    NotesScreen(
                      uiState = uiState,
                      onSearchChange = viewModel::onNotesSearchChanged,
                      onOpenNoteEditor = viewModel::openNoteEditor,
                      onCloseNoteEditor = viewModel::closeNoteEditor,
                      onSaveNote = viewModel::saveNote,
                      onTogglePin = viewModel::togglePinNote,
                      onDeleteNote = viewModel::deleteNote,
                    )
                }
              }
            }
          }
        }
      }

      AuthOtpModal(
        state = uiState.authModal,
        strings = strings,
        language = uiState.language,
        onDismiss = viewModel::closeAuthModal,
        onPhoneChange = viewModel::onAuthPhoneChanged,
        onSendOtp = viewModel::sendOtpCode,
        onOtpChange = viewModel::onOtpChanged,
        onVerifyOtp = viewModel::verifyOtpAndLogin,
        onResendOtp = viewModel::resendOtp,
        onChangeNumber = viewModel::backToPhoneStep,
        onNameChange = viewModel::onAuthNameChanged,
        onGradeChange = viewModel::onAuthGradeChanged,
        onFieldChange = viewModel::onAuthFieldChanged,
        onCompleteRegistration = viewModel::completeRegistrationAndLogin,
        onOpenTerms = { viewModel.openSheet(DrawerSheet.TERMS_PRIVACY) },
      )

      DrawerAccountSheetHost(
        uiState = uiState,
        onDismiss = viewModel::closeSheet,
        onUpdateProfile = viewModel::updateUserProfile,
        onActivatePlan = viewModel::activatePlan,
        onTopUpWallet = viewModel::topUpWalletDemo,
        onSaveApiUrl = viewModel::updateApiBaseUrl,
      )
    }
  }
}
