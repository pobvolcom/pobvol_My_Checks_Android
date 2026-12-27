/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.graphics.drawable.ColorDrawable
import android.nfc.NdefMessage
import android.nfc.NdefRecord
import android.nfc.NfcAdapter
import android.nfc.Tag
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.compose.LocalActivityResultRegistryOwner
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.edit
import androidx.core.os.LocaleListCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.pobvol.mychecks.data.local.AppDatabase
import com.pobvol.mychecks.data.repository.CategoryRepositoryImpl
import com.pobvol.mychecks.data.repository.ChecklistAnswerRepositoryImpl
import com.pobvol.mychecks.data.repository.ChecklistQuestionRepositoryImpl
import com.pobvol.mychecks.data.repository.ChecklistRepositoryImpl
import com.pobvol.mychecks.data.repository.ChecklistSubmissionRepositoryImpl
import com.pobvol.mychecks.data.repository.DeviceRepositoryImpl
import com.pobvol.mychecks.data.repository.LanguageRepositoryImpl
import com.pobvol.mychecks.data.repository.SettingsRepositoryImpl
import com.pobvol.mychecks.data.repository.TextBlockRepositoryImpl
import com.pobvol.mychecks.ui.components.CloudsBackground
import com.pobvol.mychecks.ui.components.CsvImportProgressDialog
import com.pobvol.mychecks.ui.components.ExportFolderConfirmDialog
import com.pobvol.mychecks.ui.components.ManageDatabaseDialog
import com.pobvol.mychecks.ui.screens.AppLogDialog
import com.pobvol.mychecks.ui.screens.ChecklistChartScreen
import com.pobvol.mychecks.ui.screens.ChecklistListScreen
import com.pobvol.mychecks.ui.screens.ChecklistQuestionsScreen
import com.pobvol.mychecks.ui.screens.DisplaySettingsScreen
import com.pobvol.mychecks.ui.screens.FillChecklistScreen
import com.pobvol.mychecks.ui.screens.HelpScreen
import com.pobvol.mychecks.ui.screens.InspectorAndSignatureDialog
import com.pobvol.mychecks.ui.screens.LicenseScreen
import com.pobvol.mychecks.ui.screens.PdfSettingsScreen
import com.pobvol.mychecks.ui.screens.SettingsMenuScreen
import com.pobvol.mychecks.ui.screens.SplashScreen
import com.pobvol.mychecks.ui.screens.StartScreen
import com.pobvol.mychecks.ui.screens.SubmissionDetailScreen
import com.pobvol.mychecks.ui.screens.SubmissionsOverviewScreen
import com.pobvol.mychecks.ui.screens.TextBlocksScreen
import com.pobvol.mychecks.ui.theme.MyChecksTheme
import com.pobvol.mychecks.ui.theme.isEffectiveDarkTheme
import com.pobvol.mychecks.ui.viewmodels.MainViewModel
import com.pobvol.mychecks.util.AppStorageManager
import com.pobvol.mychecks.util.SqlExporter
import com.pobvol.mychecks.util.TtsHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.nio.charset.Charset
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private var nfcAdapter: NfcAdapter? = null
    private var pendingIntent: PendingIntent? = null
    private var viewModelRef: MainViewModel? = null
    private var ttsHelper: TtsHelper? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        window.setBackgroundDrawable(ColorDrawable(0xFF28466E.toInt()))
        val prefs = getSharedPreferences("my_checks_prefs", MODE_PRIVATE)
        val savedLang = prefs.getString("saved_language", null)
        if (!savedLang.isNullOrBlank()) {
            val targetLocales = LocaleListCompat.forLanguageTags(savedLang)
            if (!AppCompatDelegate.getApplicationLocales().toLanguageTags()
                    .equals(targetLocales.toLanguageTags(), ignoreCase = true)
            ) {
                AppCompatDelegate.setApplicationLocales(targetLocales)
            }
        }

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        lifecycleScope.launch(Dispatchers.IO) {
            val helper = TtsHelper(applicationContext)
            withContext(Dispatchers.Main) {
                ttsHelper = helper
            }
        }

        nfcAdapter = NfcAdapter.getDefaultAdapter(this)
        if (nfcAdapter != null) {
            val flags = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                PendingIntent.FLAG_MUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
            } else {
                PendingIntent.FLAG_UPDATE_CURRENT
            }
            pendingIntent = PendingIntent.getActivity(
                this, 0,
                Intent(this, javaClass).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP),
                flags
            )
        }

        val database = AppDatabase.getDatabase(applicationContext)
        val repository = ChecklistRepositoryImpl(database.checklistDao())
        val deviceRepository = DeviceRepositoryImpl(database.deviceDao())
        val questionRepository = ChecklistQuestionRepositoryImpl(database.checklistquestionDao())
        val languageRepository = LanguageRepositoryImpl(database.languageDao())
        val settingsRepository = SettingsRepositoryImpl(applicationContext)
        val categoryRepository = CategoryRepositoryImpl(database.categoryDao())
        val submissionRepository = ChecklistSubmissionRepositoryImpl(database.checklistsubmissionDao())
        val answerRepository = ChecklistAnswerRepositoryImpl(database.checklistanswerDao())
        val textBlockRepository = TextBlockRepositoryImpl(database.textblockDao())

        setContent {
            val viewModel: MainViewModel = viewModel(
                factory = MainViewModel.Factory(
                    repository = repository,
                    questionRepository = questionRepository,
                    deviceRepository = deviceRepository,
                    languageRepository = languageRepository,
                    settingsRepository = settingsRepository,
                    categoryRepository = categoryRepository,
                    submissionRepository = submissionRepository,
                    answerRepository = answerRepository,
                    textBlockRepository = textBlockRepository,
                    application = application,
                ),
            )
            viewModelRef = viewModel
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            val csvImportDialogState by viewModel.csvImportDialogState.collectAsStateWithLifecycle()

            var isSplashVisible by rememberSaveable { mutableStateOf(true) }
            var showAppLogFromImport by rememberSaveable { mutableStateOf(false) }

            LaunchedEffect(Unit) {
                window.setBackgroundDrawable(null)
                if (intent?.data != null) {
                    viewModel.handleDeepLinkUri(intent.data)
                }
            }

            LaunchedEffect(uiState.userMessage, uiState.userSettings.audioFeedback) {
                val message = uiState.userMessage
                if (!message.isNullOrBlank() && uiState.userSettings.audioFeedback) {
                    ttsHelper?.speak(message, uiState.userSettings.preferredLanguage)
                }
            }

            LaunchedEffect(settingsRepository) {
                settingsRepository.userSettings.collect { settings ->
                    val lang = settings.preferredLanguage
                    if (lang.isBlank()) return@collect
                    val prefs = getSharedPreferences("my_checks_prefs", MODE_PRIVATE)
                    if (prefs.getString("saved_language", null) != lang) {
                        prefs.edit { putString("saved_language", lang) }
                    }
                    val locale = Locale.forLanguageTag(lang)
                    Locale.setDefault(locale)

                    val currentResourcesLang = resources.configuration.locales[0]?.language
                    if (!currentResourcesLang.equals(locale.language, ignoreCase = true)) {
                        val config = Configuration(resources.configuration)
                        config.setLocale(locale)
                        @Suppress("DEPRECATION")
                        resources.updateConfiguration(config, resources.displayMetrics)
                        @Suppress("DEPRECATION")
                        applicationContext.resources.updateConfiguration(
                            config,
                            applicationContext.resources.displayMetrics
                        )
                    }

                    val targetLocales = LocaleListCompat.forLanguageTags(lang)
                    if (!AppCompatDelegate.getApplicationLocales().toLanguageTags()
                            .equals(targetLocales.toLanguageTags(), ignoreCase = true)
                    ) {
                        AppCompatDelegate.setApplicationLocales(targetLocales)
                    }
                }
            }

            val darkTheme = uiState.userSettings.isEffectiveDarkTheme(isSystemInDarkTheme())

            LocalizedContent(languageCode = uiState.userSettings.preferredLanguage) {
                MyChecksTheme(
                    darkTheme = darkTheme,
                    userSettings = uiState.userSettings,
                ) {
                val importDbLauncher =
                    rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
                        if (uri != null) {
                            lifecycleScope.launch(Dispatchers.IO) {
                                val success =
                                    viewModel.importDatabaseFromUri(this@MainActivity, uri)
                                withContext(Dispatchers.Main) {
                                    if (success) {
                                        Toast.makeText(
                                            this@MainActivity,
                                            R.string.msg_db_imported,
                                            Toast.LENGTH_LONG
                                        ).show()
                                        restartApp(this@MainActivity)
                                    } else {
                                        Toast.makeText(
                                            this@MainActivity,
                                            R.string.msg_db_import_failed,
                                            Toast.LENGTH_LONG
                                        ).show()
                                    }
                                }
                            }
                        }
                    }

                    var showExportFolderDialog by rememberSaveable { mutableStateOf(false) }
                    var exportFolderDismissedThisSession by rememberSaveable { mutableStateOf(false) }

                    val exportFolderLauncher =
                        rememberLauncherForActivityResult(ActivityResultContracts.OpenDocumentTree()) { treeUri ->
                            if (treeUri != null) {
                                lifecycleScope.launch(Dispatchers.IO) {
                                    val confirmed =
                                        AppStorageManager.persistAndPrepareConfirmedFolder(
                                            this@MainActivity,
                                            treeUri,
                                        )
                                    withContext(Dispatchers.Main) {
                                        if (confirmed) {
                                            viewModel.updateExportFolderUri(treeUri.toString())
                                            showExportFolderDialog = false
                                            exportFolderDismissedThisSession = false
                                            Toast.makeText(
                                                this@MainActivity,
                                                R.string.export_folder_confirmed_msg,
                                                Toast.LENGTH_LONG,
                                            ).show()
                                        } else {
                                            Toast.makeText(
                                                this@MainActivity,
                                                R.string.export_folder_confirm_failed_msg,
                                                Toast.LENGTH_LONG,
                                            ).show()
                                        }
                                    }
                                }
                            }
                        }

                    val launchExportFolderPicker: () -> Unit = {
                        lifecycleScope.launch(Dispatchers.IO) {
                            AppStorageManager.ensureDefaultDownloadFolderExists(this@MainActivity)
                            val initialUri = AppStorageManager.buildDefaultInitialPickerUri()
                            withContext(Dispatchers.Main) {
                                try {
                                    exportFolderLauncher.launch(initialUri)
                                } catch (_: Exception) {
                                    exportFolderLauncher.launch(null)
                                }
                            }
                        }
                    }

                    LaunchedEffect(
                        isSplashVisible,
                        uiState.userSettings.isLicenseAccepted,
                        uiState.userSettings.exportFolderUri,
                    ) {
                        if (!isSplashVisible && uiState.userSettings.isLicenseAccepted) {
                            val isConfirmed = withContext(Dispatchers.IO) {
                                AppStorageManager.ensureDefaultDownloadFolderExists(this@MainActivity)
                                val valid = AppStorageManager.hasValidConfirmedFolder(
                                    this@MainActivity,
                                    uiState.userSettings.exportFolderUri,
                                )
                                if (valid) {
                                    AppStorageManager.ensureAllSubfoldersExist(this@MainActivity)
                                }
                                valid
                            }
                            if (isConfirmed) {
                                showExportFolderDialog = false
                            } else if (!exportFolderDismissedThisSession) {
                                showExportFolderDialog = true
                            }
                            viewModel.runPendingCsvImports(this@MainActivity)
                        }
                    }

                    val usesCloudsBackground = !isSplashVisible &&
                            uiState.userSettings.isLicenseAccepted &&
                            !uiState.isLicenseScreenVisible &&
                            !uiState.isHelpVisible &&
                            (uiState.selectedChecklistForChart != null ||
                                    uiState.isPdfSettingsVisible ||
                                    uiState.isDisplaySettingsVisible ||
                                    uiState.isTextBlocksVisible ||
                                    uiState.isSettingsMenuVisible ||
                                    uiState.selectedSubmissionToEdit != null ||
                                    uiState.selectedChecklistToAnswer != null ||
                                    uiState.isSubmissionsOverviewVisible ||
                                    uiState.selectedChecklistForQuestions == null)

                    Box(modifier = Modifier.fillMaxSize()) {
                        if (usesCloudsBackground) {
                            CloudsBackground(modifier = Modifier.fillMaxSize())
                        }

                if (isSplashVisible) {
                    SplashScreen(onTimeout = { isSplashVisible = false })
                } else if (!uiState.userSettings.isLicenseAccepted || uiState.isLicenseScreenVisible) {
                    LicenseScreen(
                        uiState = uiState,
                        onAcceptClick = viewModel::acceptLicense,
                        onLanguageSelected = viewModel::updatePreferredLanguage,
                        onBackClick = if (uiState.userSettings.isLicenseAccepted) viewModel::closeLicenseScreen else null,
                        modifier = Modifier.fillMaxSize(),
                    )
                } else {
                    val selectedSubmissionToEdit = uiState.selectedSubmissionToEdit
                    val selectedChecklistToAnswer = uiState.selectedChecklistToAnswer
                    val selectedChecklistForQuestions = uiState.selectedChecklistForQuestions

                    val chartChecklist = uiState.selectedChecklistForChart
                    if (chartChecklist != null) {
                        ChecklistChartScreen(
                            checklist = chartChecklist,
                            uiState = uiState,
                            onBackClick = viewModel::closeChartScreen,
                            onLoadMoreClick = viewModel::loadMoreSubmissions,
                            modifier = Modifier.fillMaxSize(),
                        )
                    } else if (uiState.isHelpVisible) {
                        HelpScreen(
                            uiState = uiState,
                            onBackClick = viewModel::closeHelpScreen,
                            modifier = Modifier.fillMaxSize(),
                        )
                    } else if (uiState.isPdfSettingsVisible) {
                        PdfSettingsScreen(
                            uiState = uiState,
                            onBackClick = viewModel::closePdfSettings,
                            onOpenHelpClick = viewModel::openHelpScreen,
                            onPdfHeaderTitleChanged = viewModel::updatePdfHeaderTitle,
                            onPdfDefaultLocationChanged = viewModel::updatePdfDefaultLocation,
                            onPdfIncludeChecklistTitleChanged = viewModel::updatePdfIncludeChecklistTitle,
                            onPdfIncludeChecklistDescriptionChanged = viewModel::updatePdfIncludeChecklistDescription,
                            onPdfIncludeDateChanged = viewModel::updatePdfIncludeDate,
                            onPdfIncludeInspectorChanged = viewModel::updatePdfIncludeInspector,
                            onPdfIncludeStatusChanged = viewModel::updatePdfIncludeStatus,
                            onPdfIncludeNotesChanged = viewModel::updatePdfIncludeNotes,
                            onPdfNotesBoldChanged = viewModel::updatePdfNotesBold,
                            onPdfTableHeaderPosChanged = viewModel::updatePdfTableHeaderPos,
                            onPdfTableHeaderCheckpointChanged = viewModel::updatePdfTableHeaderCheckpoint,
                            onPdfTableHeaderResultChanged = viewModel::updatePdfTableHeaderResult,
                            onPdfIncludeTimestampChanged = viewModel::updatePdfIncludeTimestamp,
                            onPdfIncludePageNumberChanged = viewModel::updatePdfIncludePageNumber,
                            onPdfIncludeUnansweredQuestionsChanged = viewModel::updatePdfIncludeUnansweredQuestions,
                            onPdfIncludeQuestionTitleChanged = viewModel::updatePdfIncludeQuestionTitle,
                            onPdfIncludeQuestionDescriptionChanged = viewModel::updatePdfIncludeQuestionDescription,
                            onPdfIncludeAnswerValueChanged = viewModel::updatePdfIncludeAnswerValue,
                            onPdfIncludeAnswerNotesChanged = viewModel::updatePdfIncludeAnswerNotes,
                            onPdfIncludeAnswerPictureChanged = viewModel::updatePdfIncludeAnswerPicture,
                            onPdfFooterTextChanged = viewModel::updatePdfFooterText,
                            onPdfPictureSizeSmallChanged = viewModel::updatePdfPictureSizeSmall,
                            onPdfPictureSizeMediumChanged = viewModel::updatePdfPictureSizeMedium,
                            onPdfPictureSizeLargeChanged = viewModel::updatePdfPictureSizeLarge,
                            modifier = Modifier.fillMaxSize(),
                        )
                    } else if (uiState.isDisplaySettingsVisible) {
                        DisplaySettingsScreen(
                            userSettings = uiState.userSettings,
                            onBackClick = viewModel::closeDisplaySettings,
                            onThemeModeSelected = viewModel::updateThemeMode,
                            onChecklistCardColorSelected = viewModel::updateChecklistCardColor,
                            onLogCardColorSelected = viewModel::updateLogCardColor,
                            onOtherCardColorSelected = viewModel::updateOtherCardColor,
                            onActiveButtonColorSelected = viewModel::updateActiveButtonColor,
                            onInactiveButtonColorSelected = viewModel::updateInactiveButtonColor,
                            onCustomColorSelected = viewModel::updateCustomColor,
                            onTitleSizeScaleSelected = viewModel::updateTitleSizeScale,
                            onTextSizeScaleSelected = viewModel::updateTextSizeScale,
                            onTitlesBoldChanged = viewModel::updateTitlesBold,
                            onTextsBoldChanged = viewModel::updateTextsBold,
                            onResetDisplaySettings = viewModel::resetDisplaySettings,
                            modifier = Modifier.fillMaxSize(),
                        )
                    } else if (uiState.isTextBlocksVisible) {
                        TextBlocksScreen(
                            uiState = uiState,
                            onBackClick = viewModel::closeTextBlocksScreen,
                            onOpenHelpClick = viewModel::openHelpScreen,
                            onAddTextBlockClick = viewModel::openAddTextBlockDialog,
                            onEditTextBlockClick = viewModel::openEditTextBlockDialog,
                            onDeleteTextBlockClick = viewModel::requestDeleteTextBlockConfirmation,
                            onMoveTextBlockUp = viewModel::moveTextBlockUp,
                            onMoveTextBlockDown = viewModel::moveTextBlockDown,
                            onDismissAddEditDialog = viewModel::dismissAddEditTextBlockDialog,
                            onSaveTextBlock = viewModel::saveTextBlock,
                            onDismissDeleteDialog = viewModel::dismissDeleteTextBlockConfirmation,
                            onConfirmDeleteTextBlock = viewModel::confirmDeleteTextBlock,
                            onUserMessageShown = viewModel::userMessageShown,
                            modifier = Modifier.fillMaxSize(),
                        )
                    } else if (uiState.isSettingsMenuVisible) {
                        SettingsMenuScreen(
                            uiState = uiState,
                            onBackClick = viewModel::closeSettingsMenu,
                            onOpenManageDatabaseClick = viewModel::openManageDatabaseDialog,
                            onOpenDisplaySettingsClick = viewModel::openDisplaySettings,
                            onOpenPdfSettingsClick = viewModel::openPdfSettings,
                            onOpenTextBlocksClick = viewModel::openTextBlocksScreen,
                            onThemeModeSelected = viewModel::updateThemeMode,
                            onLanguageSelected = viewModel::updatePreferredLanguage,
                            onUserNameChanged = viewModel::updateUserName,
                            onSignatureCaptured = viewModel::updateSignaturePath,
                            onAudioFeedbackChanged = viewModel::updateAudioFeedback,
                            onChooseExportFolderClick = {
                                val alreadyConfirmed = AppStorageManager.hasValidConfirmedFolder(
                                    this@MainActivity,
                                    uiState.userSettings.exportFolderUri,
                                )
                                if (alreadyConfirmed) {
                                    launchExportFolderPicker()
                                } else {
                                    showExportFolderDialog = true
                                }
                            },
                            onExportSettingsClick = {
                                viewModel.exportAllSettings(this@MainActivity)
                            },
                            onImportSettingsClick = {
                                viewModel.importAllSettings(this@MainActivity)
                            },
                            onAddCategory = viewModel::addCategory,
                            onDeleteCategory = viewModel::deleteCategory,
                            onOpenHelpClick = viewModel::openHelpScreen,
                            onUserMessageShown = viewModel::userMessageShown,
                            modifier = Modifier.fillMaxSize(),
                        )
                    } else if (selectedSubmissionToEdit != null) {
                        val checklist =
                            uiState.allChecklists.find { it.id == selectedSubmissionToEdit.checklistid }
                                ?: uiState.checklists.find { it.id == selectedSubmissionToEdit.checklistid }
                        SubmissionDetailScreen(
                            submission = selectedSubmissionToEdit,
                            checklist = checklist,
                            uiState = uiState,
                            onBackClick = viewModel::closeEditSubmission,
                            onOpenHelpClick = viewModel::openHelpScreen,
                            onSaveSubmission = viewModel::updateSubmissionAndAnswers,
                            onUserMessageShown = viewModel::userMessageShown,
                            onNfcTagConsumed = viewModel::clearNfcTag,
                            modifier = Modifier.fillMaxSize(),
                        )
                    } else if (selectedChecklistToAnswer != null) {
                        FillChecklistScreen(
                            checklist = selectedChecklistToAnswer,
                            uiState = uiState,
                            onBackClick = viewModel::closeFillChecklist,
                            onOpenHelpClick = viewModel::openHelpScreen,
                            onSubmit = { checklistId, inspector, location, notes, date, status, answers ->
                                viewModel.submitChecklistAnswers(
                                    checklistId = checklistId,
                                    inspector = inspector,
                                    location = location,
                                    notes = notes,
                                    date = date,
                                    status = status,
                                    answers = answers,
                                )
                            },
                            onUserMessageShown = viewModel::userMessageShown,
                            onNfcTagConsumed = viewModel::clearNfcTag,
                            modifier = Modifier.fillMaxSize(),
                        )
                    } else if (uiState.isSubmissionsOverviewVisible) {
                        SubmissionsOverviewScreen(
                            uiState = uiState,
                            onSearchQueryChange = viewModel::onSubmissionSearchQueryChange,
                            onStatusFilterChange = viewModel::onSubmissionStatusFilterChange,
                            onClearChecklistFilter = viewModel::clearChecklistSubmissionsFilter,
                            onClearMonthFilter = viewModel::clearMonthSubmissionsFilter,
                            onSortChange = viewModel::onSubmissionSortChange,
                            onToggleSortDirection = viewModel::onToggleSubmissionSortDirection,
                            onResetSortToDefault = viewModel::resetSubmissionSortToDefault,
                            onBackClick = viewModel::closeSubmissionsOverview,
                            onOpenHelpClick = viewModel::openHelpScreen,
                            onOpenSettingsClick = viewModel::openSettingsMenu,
                            onDismissSettingsDialog = viewModel::closeSettingsMenu,
                            onThemeModeSelected = viewModel::updateThemeMode,
                            onLanguageSelected = viewModel::updatePreferredLanguage,
                            onUserNameChanged = viewModel::updateUserName,
                            onAudioFeedbackChanged = viewModel::updateAudioFeedback,
                            onAddCategory = viewModel::addCategory,
                            onDeleteCategory = viewModel::deleteCategory,
                            onOpenPdfSettingsClick = viewModel::openPdfSettings,
                            onDismissPdfSettingsDialog = viewModel::closePdfSettings,
                            onPdfHeaderTitleChanged = viewModel::updatePdfHeaderTitle,
                            onPdfIncludeChecklistTitleChanged = viewModel::updatePdfIncludeChecklistTitle,
                            onPdfIncludeChecklistDescriptionChanged = viewModel::updatePdfIncludeChecklistDescription,
                            onPdfIncludeDateChanged = viewModel::updatePdfIncludeDate,
                            onPdfIncludeInspectorChanged = viewModel::updatePdfIncludeInspector,
                            onPdfIncludeStatusChanged = viewModel::updatePdfIncludeStatus,
                            onPdfIncludeNotesChanged = viewModel::updatePdfIncludeNotes,
                            onPdfIncludeTimestampChanged = viewModel::updatePdfIncludeTimestamp,
                            onPdfIncludePageNumberChanged = viewModel::updatePdfIncludePageNumber,
                            onPdfIncludeUnansweredQuestionsChanged = viewModel::updatePdfIncludeUnansweredQuestions,
                            onPdfIncludeQuestionTitleChanged = viewModel::updatePdfIncludeQuestionTitle,
                            onPdfIncludeQuestionDescriptionChanged = viewModel::updatePdfIncludeQuestionDescription,
                            onPdfIncludeAnswerValueChanged = viewModel::updatePdfIncludeAnswerValue,
                            onPdfIncludeAnswerNotesChanged = viewModel::updatePdfIncludeAnswerNotes,
                            onPdfIncludeAnswerPictureChanged = viewModel::updatePdfIncludeAnswerPicture,
                            onPdfFooterTextChanged = viewModel::updatePdfFooterText,
                            onPdfTemplateVersionChanged = viewModel::updatePdfTemplateVersion,
                            onPdfPictureSizeSmallChanged = viewModel::updatePdfPictureSizeSmall,
                            onPdfPictureSizeMediumChanged = viewModel::updatePdfPictureSizeMedium,
                            onPdfPictureSizeLargeChanged = viewModel::updatePdfPictureSizeLarge,
                            onSignatureCaptured = viewModel::updateSignaturePath,
                            onAddSubmissionClick = viewModel::openFillChecklist,
                            onLoadMoreClick = viewModel::loadMoreSubmissions,
                            onExportPdfClick = { submission ->
                                viewModel.exportSubmissionPdf(this@MainActivity, submission)
                            },
                            onSignPdfClick = { submission ->
                                viewModel.signSubmissionPdf(this@MainActivity, submission)
                            },
                            onExportSqlClick = { submission ->
                                viewModel.exportSubmissionSql(this@MainActivity, submission)
                            },
                            onEditSubmissionClick = viewModel::openEditSubmission,
                            onDeleteSubmissionClick = viewModel::requestDeleteSubmission,
                            onDismissDeleteSubmissionDialog = viewModel::dismissDeleteSubmission,
                            onConfirmDeleteSubmission = viewModel::confirmDeleteSubmission,
                            onUserMessageShown = viewModel::userMessageShown,
                            modifier = Modifier.fillMaxSize(),
                        )
                    } else if (selectedChecklistForQuestions != null) {
                        ChecklistQuestionsScreen(
                            checklist = selectedChecklistForQuestions,
                            uiState = uiState,
                            onBackClick = viewModel::closeQuestionsScreen,
                            onOpenHelpClick = viewModel::openHelpScreen,
                            onAddQuestionClick = viewModel::openAddQuestionDialog,
                            onEditQuestionClick = viewModel::openEditQuestionDialog,
                            onDeleteQuestionClick = viewModel::requestDeleteQuestionConfirmation,
                            onMoveQuestionUp = viewModel::moveQuestionUp,
                            onMoveQuestionDown = viewModel::moveQuestionDown,
                            onDismissAddEditQuestionDialog = viewModel::dismissAddEditQuestionDialog,
                            onSaveQuestion = viewModel::saveQuestion,
                            onDismissDeleteQuestionDialog = viewModel::dismissDeleteQuestionConfirmation,
                            onConfirmDeleteQuestion = viewModel::confirmDeleteQuestion,
                            onUserMessageShown = viewModel::userMessageShown,
                            modifier = Modifier.fillMaxSize(),
                        )
                    } else if (uiState.isChecklistListVisible) {
                        ChecklistListScreen(
                            uiState = uiState,
                            onSearchQueryChange = viewModel::onChecklistSearchQueryChange,
                            onCategoryFilterChange = viewModel::onCategoryFilterChange,
                            onAddClick = viewModel::openAddDialog,
                            onSelectChecklist = viewModel::openSubmissionsForChecklist,
                            onQuestionsClick = viewModel::openQuestionsForChecklist,
                            onEditClick = viewModel::openEditDialog,
                            onDeleteClick = viewModel::requestDeleteConfirmation,
                            onChartClick = viewModel::openChartForChecklist,
                            onDismissAddEditDialog = viewModel::dismissAddEditDialog,
                            onSaveChecklist = { title, lang, desc, cat, icon, color ->
                                viewModel.saveChecklist(title, lang, desc, cat, icon, color)
                            },
                            onDismissDeleteDialog = viewModel::dismissDeleteConfirmation,
                            onConfirmDelete = viewModel::confirmDelete,
                            onCopyClick = viewModel::openCopyChecklistDialog,
                            onDismissCopyDialog = viewModel::dismissCopyChecklistDialog,
                            onConfirmCopyChecklist = { source, newTitle ->
                                viewModel.copyChecklist(source, newTitle)
                            },
                            onUserMessageShown = viewModel::userMessageShown,
                            onBackClick = viewModel::closeChecklistsScreen,
                            onOpenHelpClick = viewModel::openHelpScreen,
                            onOpenSettingsClick = viewModel::openSettingsMenu,
                            onDismissSettingsDialog = viewModel::closeSettingsMenu,
                            onSignatureCaptured = viewModel::updateSignaturePath,
                            onOpenPdfSettingsClick = viewModel::openPdfSettings,
                            onDismissPdfSettingsDialog = viewModel::closePdfSettings,
                            onThemeModeSelected = viewModel::updateThemeMode,
                            onLanguageSelected = viewModel::updatePreferredLanguage,
                            onUserNameChanged = viewModel::updateUserName,
                            onAudioFeedbackChanged = viewModel::updateAudioFeedback,
                            onPdfHeaderTitleChanged = viewModel::updatePdfHeaderTitle,
                            onPdfIncludeChecklistTitleChanged = viewModel::updatePdfIncludeChecklistTitle,
                            onPdfIncludeChecklistDescriptionChanged = viewModel::updatePdfIncludeChecklistDescription,
                            onPdfIncludeDateChanged = viewModel::updatePdfIncludeDate,
                            onPdfIncludeInspectorChanged = viewModel::updatePdfIncludeInspector,
                            onPdfIncludeStatusChanged = viewModel::updatePdfIncludeStatus,
                            onPdfIncludeNotesChanged = viewModel::updatePdfIncludeNotes,
                            onPdfIncludeTimestampChanged = viewModel::updatePdfIncludeTimestamp,
                            onPdfIncludePageNumberChanged = viewModel::updatePdfIncludePageNumber,
                            onPdfIncludeUnansweredQuestionsChanged = viewModel::updatePdfIncludeUnansweredQuestions,
                            onPdfIncludeQuestionTitleChanged = viewModel::updatePdfIncludeQuestionTitle,
                            onPdfIncludeQuestionDescriptionChanged = viewModel::updatePdfIncludeQuestionDescription,
                            onPdfIncludeAnswerValueChanged = viewModel::updatePdfIncludeAnswerValue,
                            onPdfIncludeAnswerNotesChanged = viewModel::updatePdfIncludeAnswerNotes,
                            onPdfIncludeAnswerPictureChanged = viewModel::updatePdfIncludeAnswerPicture,
                            onPdfFooterTextChanged = viewModel::updatePdfFooterText,
                            onPdfTemplateVersionChanged = viewModel::updatePdfTemplateVersion,
                            onPdfPictureSizeSmallChanged = viewModel::updatePdfPictureSizeSmall,
                            onPdfPictureSizeMediumChanged = viewModel::updatePdfPictureSizeMedium,
                            onPdfPictureSizeLargeChanged = viewModel::updatePdfPictureSizeLarge,
                            onAddCategory = viewModel::addCategory,
                            onDeleteCategory = viewModel::deleteCategory,
                            modifier = Modifier.fillMaxSize(),
                        )
                    } else {
                        StartScreen(
                            uiState = uiState,
                            onOpenChecklistsClick = viewModel::openChecklistsScreen,
                            onOpenSubmissionsClick = viewModel::openSubmissionsOverview,
                            onOpenSubmissionsWithStatusClick = viewModel::openSubmissionsOverviewWithStatus,
                            onOpenSubmissionsForMonthClick = viewModel::openSubmissionsOverviewForMonth,
                            onOpenTextBlocksClick = viewModel::openTextBlocksScreen,
                            onOpenLicenseClick = viewModel::openLicenseScreen,
                            onOpenSettingsClick = viewModel::openSettingsMenu,
                            onOpenDisplaySettingsClick = viewModel::openDisplaySettings,
                            onOpenHelpClick = viewModel::openHelpScreen,
                            onDismissSettingsDialog = viewModel::closeSettingsMenu,
                            onSignatureCaptured = viewModel::updateSignaturePath,
                            onOpenPdfSettingsClick = viewModel::openPdfSettings,
                            onDismissPdfSettingsDialog = viewModel::closePdfSettings,
                            onThemeModeSelected = viewModel::updateThemeMode,
                            onLanguageSelected = viewModel::updatePreferredLanguage,
                            onUserNameChanged = viewModel::updateUserName,
                            onAudioFeedbackChanged = viewModel::updateAudioFeedback,
                            onPdfHeaderTitleChanged = viewModel::updatePdfHeaderTitle,
                            onPdfIncludeChecklistTitleChanged = viewModel::updatePdfIncludeChecklistTitle,
                            onPdfIncludeChecklistDescriptionChanged = viewModel::updatePdfIncludeChecklistDescription,
                            onPdfIncludeDateChanged = viewModel::updatePdfIncludeDate,
                            onPdfIncludeInspectorChanged = viewModel::updatePdfIncludeInspector,
                            onPdfIncludeStatusChanged = viewModel::updatePdfIncludeStatus,
                            onPdfIncludeNotesChanged = viewModel::updatePdfIncludeNotes,
                            onPdfIncludeTimestampChanged = viewModel::updatePdfIncludeTimestamp,
                            onPdfIncludePageNumberChanged = viewModel::updatePdfIncludePageNumber,
                            onPdfIncludeUnansweredQuestionsChanged = viewModel::updatePdfIncludeUnansweredQuestions,
                            onPdfIncludeQuestionTitleChanged = viewModel::updatePdfIncludeQuestionTitle,
                            onPdfIncludeQuestionDescriptionChanged = viewModel::updatePdfIncludeQuestionDescription,
                            onPdfIncludeAnswerValueChanged = viewModel::updatePdfIncludeAnswerValue,
                            onPdfIncludeAnswerNotesChanged = viewModel::updatePdfIncludeAnswerNotes,
                            onPdfIncludeAnswerPictureChanged = viewModel::updatePdfIncludeAnswerPicture,
                            onPdfFooterTextChanged = viewModel::updatePdfFooterText,
                            onPdfTemplateVersionChanged = viewModel::updatePdfTemplateVersion,
                            onPdfPictureSizeSmallChanged = viewModel::updatePdfPictureSizeSmall,
                            onPdfPictureSizeMediumChanged = viewModel::updatePdfPictureSizeMedium,
                            onPdfPictureSizeLargeChanged = viewModel::updatePdfPictureSizeLarge,
                            onAddCategory = viewModel::addCategory,
                            onDeleteCategory = viewModel::deleteCategory,
                            onLoadDemoClick = {
                                lifecycleScope.launch(Dispatchers.IO) {
                                    val success = viewModel.loadDemoDatabase(this@MainActivity)
                                    withContext(Dispatchers.Main) {
                                        if (success) {
                                            Toast.makeText(
                                                this@MainActivity,
                                                R.string.msg_demo_data_loaded,
                                                Toast.LENGTH_LONG
                                            ).show()
                                            restartApp(this@MainActivity)
                                        } else {
                                            Toast.makeText(
                                                this@MainActivity,
                                                "Failed to load demo database",
                                                Toast.LENGTH_LONG
                                            ).show()
                                        }
                                    }
                                }
                            },
                            onOpenManageDatabaseClick = viewModel::openManageDatabaseDialog,
                            onDismissManageDatabaseDialog = viewModel::closeManageDatabaseDialog,
                            onResetDbClick = {
                                lifecycleScope.launch(Dispatchers.IO) {
                                    val success = viewModel.resetDatabase(this@MainActivity)
                                    withContext(Dispatchers.Main) {
                                        if (success) {
                                            Toast.makeText(
                                                this@MainActivity,
                                                R.string.msg_db_reset,
                                                Toast.LENGTH_LONG
                                            ).show()
                                            restartApp(this@MainActivity)
                                        } else {
                                            Toast.makeText(
                                                this@MainActivity,
                                                "Failed to reset database",
                                                Toast.LENGTH_LONG
                                            ).show()
                                        }
                                    }
                                }
                            },
                            onClearCacheClick = { viewModel.clearAppCache(this@MainActivity) },
                            onExportDbClick = {
                                lifecycleScope.launch(Dispatchers.IO) {
                                    val success = SqlExporter.exportDatabaseCopy(this@MainActivity)
                                    withContext(Dispatchers.Main) {
                                        val msg =
                                            if (success) getString(R.string.msg_db_backup_saved) else "Failed to export database"
                                        Toast.makeText(this@MainActivity, msg, Toast.LENGTH_LONG)
                                            .show()
                                    }
                                }
                            },
                            onImportDbClick = {
                                importDbLauncher.launch(arrayOf("*/*"))
                            },
                            onCloseAppClick = {
                                finishAffinity()
                            },
                            onUserMessageShown = viewModel::userMessageShown,
                            modifier = Modifier.fillMaxSize(),
                        )
                    }
                }

                        if (uiState.isManageDatabaseDialogVisible) {
                            ManageDatabaseDialog(
                                onExportDbClick = {
                                    lifecycleScope.launch(Dispatchers.IO) {
                                        val success =
                                            SqlExporter.exportDatabaseCopy(this@MainActivity)
                                        withContext(Dispatchers.Main) {
                                            val msg =
                                                if (success) getString(R.string.msg_db_backup_saved) else "Failed to export database"
                                            Toast.makeText(
                                                this@MainActivity,
                                                msg,
                                                Toast.LENGTH_LONG,
                                            ).show()
                                        }
                                    }
                                },
                                onImportDbClick = {
                                    importDbLauncher.launch(arrayOf("*/*"))
                                },
                                onLoadDemoClick = {
                                    lifecycleScope.launch(Dispatchers.IO) {
                                        val success =
                                            viewModel.loadDemoDatabase(this@MainActivity)
                                        withContext(Dispatchers.Main) {
                                            if (success) {
                                                Toast.makeText(
                                                    this@MainActivity,
                                                    R.string.msg_demo_data_loaded,
                                                    Toast.LENGTH_LONG,
                                                ).show()
                                                restartApp(this@MainActivity)
                                            } else {
                                                Toast.makeText(
                                                    this@MainActivity,
                                                    "Failed to load demo database",
                                                    Toast.LENGTH_LONG,
                                                ).show()
                                            }
                                        }
                                    }
                                },
                                onResetDbClick = {
                                    lifecycleScope.launch(Dispatchers.IO) {
                                        val success = viewModel.resetDatabase(this@MainActivity)
                                        withContext(Dispatchers.Main) {
                                            if (success) {
                                                Toast.makeText(
                                                    this@MainActivity,
                                                    R.string.msg_db_reset,
                                                    Toast.LENGTH_LONG,
                                                ).show()
                                                restartApp(this@MainActivity)
                                            } else {
                                                Toast.makeText(
                                                    this@MainActivity,
                                                    "Failed to reset database",
                                                    Toast.LENGTH_LONG,
                                                ).show()
                                            }
                                        }
                                    }
                                },
                                onClearCacheClick = { viewModel.clearAppCache(this@MainActivity) },
                                onDismissRequest = viewModel::closeManageDatabaseDialog,
                            )
                        }

                        if (showExportFolderDialog &&
                            !isSplashVisible &&
                            uiState.userSettings.isLicenseAccepted &&
                            !uiState.isLicenseScreenVisible
                        ) {
                            ExportFolderConfirmDialog(
                                onConfirmFolderClick = {
                                    launchExportFolderPicker()
                                },
                                onDismissLaterClick = {
                                    showExportFolderDialog = false
                                    exportFolderDismissedThisSession = true
                                },
                            )
                        }

                        val activeCsvImportState = csvImportDialogState
                        if (activeCsvImportState != null &&
                            !showExportFolderDialog &&
                            !isSplashVisible &&
                            uiState.userSettings.isLicenseAccepted &&
                            !uiState.isLicenseScreenVisible
                        ) {
                            CsvImportProgressDialog(
                                state = activeCsvImportState,
                                onOpenAppLogClick = {
                                    viewModel.dismissCsvImportDialog()
                                    showAppLogFromImport = true
                                },
                                onDismissRequest = viewModel::dismissCsvImportDialog,
                            )
                        }

                        if (showAppLogFromImport &&
                            !isSplashVisible &&
                            uiState.userSettings.isLicenseAccepted &&
                            !uiState.isLicenseScreenVisible
                        ) {
                            AppLogDialog(
                                onDismissRequest = { showAppLogFromImport = false },
                                onLogCleared = {
                                    Toast.makeText(
                                        this@MainActivity,
                                        R.string.app_log_cleared_msg,
                                        Toast.LENGTH_SHORT,
                                    ).show()
                                },
                            )
                        }

                        if (uiState.isInspectorPromptDialogVisible &&
                            !showExportFolderDialog &&
                            activeCsvImportState == null &&
                            !showAppLogFromImport &&
                            !isSplashVisible &&
                            uiState.userSettings.isLicenseAccepted &&
                            !uiState.isLicenseScreenVisible
                        ) {
                            InspectorAndSignatureDialog(
                                userName = uiState.userSettings.userName,
                                signaturePath = uiState.userSettings.signaturePath,
                                onUserNameChanged = viewModel::updateUserName,
                                onSignatureCaptured = viewModel::updateSignaturePath,
                                onDismissRequest = viewModel::dismissInspectorPromptDialog,
                            )
                        }
                    }
                }
            }
    }
    }

    private fun restartApp(context: Context) {
        val packageManager = context.packageManager
        val intent = packageManager.getLaunchIntentForPackage(context.packageName)
        if (intent != null) {
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
            context.startActivity(intent)
            Runtime.getRuntime().exit(0)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        ttsHelper?.shutdown()
    }

    override fun onResume() {
        super.onResume()
        if (nfcAdapter != null && pendingIntent != null) {
            try {
                nfcAdapter?.enableForegroundDispatch(this, pendingIntent, null, null)
            } catch (_: Exception) {
                // Ignore
            }
        }
    }

    override fun onPause() {
        super.onPause()
        if (nfcAdapter != null) {
            try {
                nfcAdapter?.disableForegroundDispatch(this)
            } catch (_: Exception) {
                // Ignore
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        viewModelRef?.handleDeepLinkUri(intent.data)
        handleNfcIntent(intent)
    }

    private fun handleNfcIntent(intent: Intent) {
        val action = intent.action

        @Suppress("DEPRECATION")
        val isTagDiscovered = NfcAdapter.ACTION_TAG_DISCOVERED == action
        if (isTagDiscovered ||
            NfcAdapter.ACTION_TECH_DISCOVERED == action ||
            NfcAdapter.ACTION_NDEF_DISCOVERED == action) {

            var tagContent: String? = null

            val rawMsgs = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                intent.getParcelableArrayExtra(NfcAdapter.EXTRA_NDEF_MESSAGES, NdefMessage::class.java)
            } else {
                @Suppress("DEPRECATION")
                intent.getParcelableArrayExtra(NfcAdapter.EXTRA_NDEF_MESSAGES)
            }

            if (!rawMsgs.isNullOrEmpty()) {
                val msgs = rawMsgs.filterIsInstance<NdefMessage>()
                for (msg in msgs) {
                    for (record in msg.records) {
                        if (record.tnf == NdefRecord.TNF_WELL_KNOWN && record.type.contentEquals(
                                NdefRecord.RTD_TEXT
                            )
                        ) {
                            try {
                                val payload = record.payload
                                val textEncoding = if ((payload[0].toInt() and 128) == 0) "UTF-8" else "UTF-16"
                                val languageCodeLength = payload[0].toInt() and 63
                                tagContent = String(payload, languageCodeLength + 1, payload.size - languageCodeLength - 1, Charset.forName(textEncoding))
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                        }
                    }
                }
            }

            if (tagContent == null) {
                val tag: Tag? = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    intent.getParcelableExtra(NfcAdapter.EXTRA_TAG, Tag::class.java)
                } else {
                    @Suppress("DEPRECATION")
                    intent.getParcelableExtra(NfcAdapter.EXTRA_TAG)
                }
                if (tag != null) {
                    val id = tag.id
                    tagContent = id.joinToString("") { "%02X".format(it) }
                }
            }


            if (!tagContent.isNullOrBlank()) {
                viewModelRef?.onNfcTagScanned(tagContent)
            }
        }
    }
}

@Composable
fun LocalizedContent(
    languageCode: String,
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    val configuration = LocalConfiguration.current
    val (localizedContext, localizedConfig) = remember(languageCode, configuration, context) {
        if (languageCode.isBlank()) {
            Pair(context, configuration)
        } else {
            val locale = Locale.forLanguageTag(languageCode)
            Locale.setDefault(locale)
            val config = Configuration(configuration)
            config.setLocale(locale)
            val configContext = context.createConfigurationContext(config)

            val wrappedContext = object : android.content.ContextWrapper(context) {
                override fun getResources(): android.content.res.Resources {
                    return configContext.resources
                }
            }
            Pair(wrappedContext, config)
        }
    }
    val registryOwner = LocalActivityResultRegistryOwner.current
    if (registryOwner != null) {
        CompositionLocalProvider(
            LocalContext provides localizedContext,
            LocalConfiguration provides localizedConfig,
            LocalActivityResultRegistryOwner provides registryOwner
        ) {
            content()
        }
    } else {
        CompositionLocalProvider(
            LocalContext provides localizedContext,
            LocalConfiguration provides localizedConfig
        ) {
            content()
        }
    }
}
