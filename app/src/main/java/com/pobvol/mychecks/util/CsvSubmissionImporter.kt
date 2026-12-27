/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.util

import android.content.Context
import com.pobvol.mychecks.data.local.ChecklistAnswerEntity
import com.pobvol.mychecks.data.local.ChecklistEntity
import com.pobvol.mychecks.data.local.ChecklistQuestionEntity
import com.pobvol.mychecks.data.local.ChecklistSubmissionEntity
import com.pobvol.mychecks.data.repository.ChecklistAnswerRepository
import com.pobvol.mychecks.data.repository.ChecklistQuestionRepository
import com.pobvol.mychecks.data.repository.ChecklistRepository
import com.pobvol.mychecks.data.repository.ChecklistSubmissionRepository
import com.pobvol.mychecks.data.repository.SettingsRepository
import kotlinx.coroutines.flow.first
import java.nio.ByteBuffer
import java.nio.charset.Charset
import java.nio.charset.CodingErrorAction
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object CsvSubmissionImporter {

    private const val ROW_TYPE_HEADER = "header"
    private const val ROW_TYPE_DATA = "data"
    private const val COLUMN_CHECKLIST = "checklist"
    private const val COLUMN_KEY = "**key**"
    private const val COLUMN_INSPECTOR = "**inspector**"
    private const val COLUMN_LOCATION = "**location**"
    private const val COLUMN_DATE = "**date**"
    private const val COLUMN_NOTES = "**notes**"
    private const val COLUMN_STATUS = "**status**"

    private val STRICT_ISO_DATE_REGEX = Regex("""^(\d{4})-(\d{2})-(\d{2})$""")

    data class CsvQuestionColumn(
        val columnIndex: Int,
        val title: String,
    )

    data class CsvRecord(
        val lineNumber: Int,
        val cells: List<String>,
    )

    data class CsvDataRow(
        val rowNumber: Int,
        val checklistTitle: String,
        val answersByQuestionTitle: List<Pair<String, String>>,
        val keyQuestionTitle: String? = null,
        val inspector: String? = null,
        val location: String? = null,
        val date: String? = null,
        val notes: String? = null,
        val status: String? = null,
    )

    data class ParsedCsv(
        val delimiter: Char,
        val rows: List<CsvDataRow>,
        val warnings: List<String>,
        val error: String? = null,
    )

    enum class ImportStage {
        READING_FILE,
        IMPORTING_ROWS,
        RENAMING_FILE,
    }

    data class ImportProgress(
        val currentFileName: String,
        val currentFileIndex: Int,
        val totalFiles: Int,
        val currentRowIndex: Int = 0,
        val totalRowsInFile: Int = 0,
        val stage: ImportStage = ImportStage.READING_FILE,
    )

    data class ImportSummary(
        val filesProcessed: Int = 0,
        val submissionsImported: Int = 0,
        val submissionsCreated: Int = 0,
        val submissionsUpdated: Int = 0,
        val answersImported: Int = 0,
        val skippedRows: Int = 0,
        val warningsCount: Int = 0,
        val errorsCount: Int = 0,
    )

    internal data class FileImportStats(
        val submissionsCreated: Int = 0,
        val submissionsUpdated: Int = 0,
        val answersImported: Int = 0,
        val skippedRows: Int = 0,
        val warningsCount: Int = 0,
    ) {
        val totalSubmissions: Int get() = submissionsCreated + submissionsUpdated
    }

    /**
     * Decodes raw CSV bytes as UTF-8 (stripping an optional UTF-8 BOM), falling back to
     * Windows-1252 / ISO-8859-1 if invalid UTF-8 byte sequences are encountered (common for
     * German Excel CSV exports containing umlauts).
     */
    fun decodeCsvBytes(bytes: ByteArray): String {
        val offset = if (
            bytes.size >= 3 &&
            bytes[0] == 0xEF.toByte() &&
            bytes[1] == 0xBB.toByte() &&
            bytes[2] == 0xBF.toByte()
        ) {
            3
        } else {
            0
        }
        val length = bytes.size - offset
        if (length <= 0) return ""

        return try {
            val decoder = Charsets.UTF_8.newDecoder()
                .onMalformedInput(CodingErrorAction.REPORT)
                .onUnmappableCharacter(CodingErrorAction.REPORT)
            decoder.decode(ByteBuffer.wrap(bytes, offset, length)).toString()
        } catch (_: CharacterCodingException) {
            val fallbackCharset = try {
                Charset.forName("windows-1252")
            } catch (_: Exception) {
                Charsets.ISO_8859_1
            }
            String(bytes, offset, length, fallbackCharset)
        }
    }

    /**
     * Auto-detects the delimiter (`;`, `,`, or `\t`) from the first non-blank line outside quotes.
     */
    fun detectDelimiter(content: String): Char {
        val firstLine = content
            .removePrefix("\uFEFF")
            .lineSequence()
            .firstOrNull { it.isNotBlank() }
            ?: return ';'

        var inQuotes = false
        var semicolons = 0
        var commas = 0
        var tabs = 0

        for (ch in firstLine) {
            when {
                ch == '"' -> inQuotes = !inQuotes
                !inQuotes && ch == ';' -> semicolons++
                !inQuotes && ch == ',' -> commas++
                !inQuotes && ch == '\t' -> tabs++
            }
        }

        return when {
            semicolons > 0 && semicolons >= commas && semicolons >= tabs -> ';'
            commas > 0 && commas >= tabs -> ','
            tabs > 0 -> '\t'
            else -> ';'
        }
    }

    /**
     * Parses RFC-4180 CSV content into logical records (preserving quoted fields, escaped `""`,
     * and embedded newlines inside quotes). Each returned item pairs the 1-based starting line
     * number with its trimmed cell values.
     */
    fun parseCsvRecords(content: String, delimiter: Char): List<CsvRecord> {
        val cleaned = content.removePrefix("\uFEFF")
        if (cleaned.isBlank()) return emptyList()

        val records = mutableListOf<CsvRecord>()
        var currentRow = mutableListOf<String>()
        val currentField = StringBuilder()
        var inQuotes = false
        var lineNumber = 1
        var rowStartLine = 1
        var i = 0

        while (i < cleaned.length) {
            val ch = cleaned[i]
            if (inQuotes) {
                if (ch == '"') {
                    if (i + 1 < cleaned.length && cleaned[i + 1] == '"') {
                        currentField.append('"')
                        i += 2
                        continue
                    } else {
                        inQuotes = false
                    }
                } else {
                    if (ch == '\r') {
                        if (i + 1 < cleaned.length && cleaned[i + 1] == '\n') {
                            i++
                        }
                        currentField.append('\n')
                        lineNumber++
                    } else {
                        if (ch == '\n') lineNumber++
                        currentField.append(ch)
                    }
                }
            } else {
                when (ch) {
                    '"' -> {
                        if (currentField.isEmpty()) {
                            inQuotes = true
                        } else {
                            currentField.append(ch)
                        }
                    }

                    delimiter -> {
                        currentRow.add(currentField.toString().trim())
                        currentField.setLength(0)
                    }

                    '\r', '\n' -> {
                        currentRow.add(currentField.toString().trim())
                        currentField.setLength(0)
                        if (currentRow.any { it.isNotEmpty() }) {
                            records.add(CsvRecord(rowStartLine, currentRow))
                        }
                        currentRow = mutableListOf()
                        if (ch == '\r' && i + 1 < cleaned.length && cleaned[i + 1] == '\n') {
                            i++
                        }
                        lineNumber++
                        rowStartLine = lineNumber
                    }

                    else -> currentField.append(ch)
                }
            }
            i++
        }

        if (currentField.isNotEmpty() || currentRow.isNotEmpty()) {
            currentRow.add(currentField.toString().trim())
            if (currentRow.any { it.isNotEmpty() }) {
                records.add(CsvRecord(rowStartLine, currentRow))
            }
        }

        return records
    }

    /**
     * Parses CSV content using the My Checks `header` / `data` format:
     * - Header row: `header;checklist;<Question Title 1>;<Question Title 2>;...`
     * - Data row:   `data;<Checklist Title>;<Answer 1>;<Answer 2>;...`
     */
    fun parseCsvContent(content: String): ParsedCsv {
        val delimiter = detectDelimiter(content)
        val records = parseCsvRecords(content, delimiter)
        if (records.isEmpty()) {
            return ParsedCsv(
                delimiter = delimiter,
                rows = emptyList(),
                warnings = emptyList(),
                error = "CSV file is empty.",
            )
        }

        var checklistColumnIndex = -1
        var keyColumnIndex = -1
        var inspectorColumnIndex = -1
        var locationColumnIndex = -1
        var dateColumnIndex = -1
        var notesColumnIndex = -1
        var statusColumnIndex = -1
        var questionColumns: List<CsvQuestionColumn> = emptyList()
        var hasHeader = false
        val dataRows = mutableListOf<CsvDataRow>()
        val warnings = mutableListOf<String>()

        for (record in records) {
            val lineNumber = record.lineNumber
            val cells = record.cells
            val rowMarker = cells.firstOrNull().orEmpty()
            when {
                rowMarker.equals(ROW_TYPE_HEADER, ignoreCase = true) -> {
                    val foundChecklistIdx = cells.indexOfFirst {
                        it.equals(COLUMN_CHECKLIST, ignoreCase = true)
                    }
                    if (foundChecklistIdx < 1) {
                        return ParsedCsv(
                            delimiter = delimiter,
                            rows = emptyList(),
                            warnings = warnings,
                            error = "Line $lineNumber: Header row is missing the 'checklist' column.",
                        )
                    }
                    fun findControlColumn(name: String): Int =
                        cells.indexOfFirst { it.equals(name, ignoreCase = true) }
                            .takeIf { it >= 1 } ?: -1

                    checklistColumnIndex = foundChecklistIdx
                    keyColumnIndex = findControlColumn(COLUMN_KEY)
                    inspectorColumnIndex = findControlColumn(COLUMN_INSPECTOR)
                    locationColumnIndex = findControlColumn(COLUMN_LOCATION)
                    dateColumnIndex = findControlColumn(COLUMN_DATE)
                    notesColumnIndex = findControlColumn(COLUMN_NOTES)
                    statusColumnIndex = findControlColumn(COLUMN_STATUS)

                    val controlColumnIndices = setOf(
                        checklistColumnIndex,
                        keyColumnIndex,
                        inspectorColumnIndex,
                        locationColumnIndex,
                        dateColumnIndex,
                        notesColumnIndex,
                        statusColumnIndex,
                    )

                    questionColumns = ((foundChecklistIdx + 1) until cells.size)
                        .mapNotNull { colIdx ->
                            if (colIdx in controlColumnIndices) return@mapNotNull null
                            val title = cells[colIdx].trim()
                            if (title.isNotEmpty()) CsvQuestionColumn(colIdx, title) else null
                        }
                    hasHeader = true
                }

                rowMarker.equals(ROW_TYPE_DATA, ignoreCase = true) -> {
                    if (!hasHeader) {
                        warnings.add("Line $lineNumber: Data row skipped because no 'header' row was found above it.")
                        continue
                    }
                    val checklistTitle = cells.getOrNull(checklistColumnIndex)?.trim().orEmpty()
                    if (checklistTitle.isEmpty()) {
                        warnings.add("Line $lineNumber: Data row skipped because checklist title is empty.")
                        continue
                    }
                    fun readOptionalCell(colIdx: Int): String? =
                        if (colIdx >= 1) {
                            cells.getOrNull(colIdx)?.trim()?.takeIf { it.isNotEmpty() }
                        } else {
                            null
                        }

                    val answers = questionColumns.map { col ->
                        val value = cells.getOrNull(col.columnIndex)?.trim().orEmpty()
                        col.title to value
                    }
                    dataRows.add(
                        CsvDataRow(
                            rowNumber = lineNumber,
                            checklistTitle = checklistTitle,
                            answersByQuestionTitle = answers,
                            keyQuestionTitle = readOptionalCell(keyColumnIndex),
                            inspector = readOptionalCell(inspectorColumnIndex),
                            location = readOptionalCell(locationColumnIndex),
                            date = readOptionalCell(dateColumnIndex),
                            notes = readOptionalCell(notesColumnIndex),
                            status = readOptionalCell(statusColumnIndex),
                        )
                    )
                }

                else -> {
                    warnings.add("Line $lineNumber: Ignored row with unknown marker '$rowMarker' (expected 'header' or 'data').")
                }
            }
        }

        if (!hasHeader) {
            return ParsedCsv(
                delimiter = delimiter,
                rows = emptyList(),
                warnings = warnings,
                error = "No 'header' row found in CSV file.",
            )
        }

        return ParsedCsv(
            delimiter = delimiter,
            rows = dataRows,
            warnings = warnings,
        )
    }

    /**
     * Scans `Download/pobvolMyChecks/import/` for pending `*.csv` files, imports all valid
     * `data` rows as submissions and answers into the local Room database, renames each
     * processed `<name>.csv` file to `<name>.csv.done`, and records the full execution trace
     * in [AppLogManager].
     */
    suspend fun importPendingFiles(
        context: Context,
        checklistRepository: ChecklistRepository,
        questionRepository: ChecklistQuestionRepository,
        submissionRepository: ChecklistSubmissionRepository,
        answerRepository: ChecklistAnswerRepository,
        settingsRepository: SettingsRepository,
        onProgress: (ImportProgress) -> Unit = {},
    ): ImportSummary {
        val pendingFiles = AppStorageManager.listPendingImportCsvFiles(context)
        if (pendingFiles.isEmpty()) {
            return ImportSummary()
        }

        val allChecklists = checklistRepository.getAllChecklists().first()
        val settings = settingsRepository.userSettings.first()
        val todayIso = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
        val questionsCache = mutableMapOf<String, List<ChecklistQuestionEntity>>()

        val submissionsById = submissionRepository.getAllChecklistSubmissions()
            .first()
            .associateBy { it.id }
            .toMutableMap()
        val answersBySubmissionId = answerRepository.getAllChecklistAnswers()
            .first()
            .groupBy { it.submissionid }
            .mapValues { it.value.toMutableList() }
            .toMutableMap()

        var totalFilesProcessed = 0
        var totalSubmissionsCreated = 0
        var totalSubmissionsUpdated = 0
        var totalAnswers = 0
        var totalSkippedRows = 0
        var totalWarnings = 0
        var totalErrors = 0

        pendingFiles.forEachIndexed { fileIndex, file ->
            totalFilesProcessed++
            AppLogManager.info(context, "CSV import started: ${file.name}")
            onProgress(
                ImportProgress(
                    currentFileName = file.name,
                    currentFileIndex = fileIndex + 1,
                    totalFiles = pendingFiles.size,
                    stage = ImportStage.READING_FILE,
                )
            )

            var fileStats = FileImportStats()
            var totalRowsInFile = 0

            try {
                val content = decodeCsvBytes(file.bytes)
                val parsed = parseCsvContent(content)

                parsed.warnings.forEach { warning ->
                    totalWarnings++
                    AppLogManager.warn(context, "${file.name}: $warning")
                }

                if (parsed.error != null) {
                    totalErrors++
                    AppLogManager.error(context, "${file.name}: ${parsed.error}")
                } else if (parsed.rows.isEmpty()) {
                    totalWarnings++
                    AppLogManager.warn(context, "${file.name}: No 'data' rows found to import.")
                } else {
                    totalRowsInFile = parsed.rows.size
                    fileStats = importParsedRows(
                        fileName = file.name,
                        rows = parsed.rows,
                        allChecklists = allChecklists,
                        questionsCache = questionsCache,
                        submissionsById = submissionsById,
                        answersBySubmissionId = answersBySubmissionId,
                        preferredLanguage = settings.preferredLanguage,
                        inspector = settings.userName.ifBlank { null },
                        location = settings.pdfDefaultLocation.ifBlank { null },
                        todayIso = todayIso,
                        questionRepository = questionRepository,
                        submissionRepository = submissionRepository,
                        answerRepository = answerRepository,
                        onWarn = { msg -> AppLogManager.warn(context, msg) },
                        onRowProgress = { rowIdx, totalRows ->
                            onProgress(
                                ImportProgress(
                                    currentFileName = file.name,
                                    currentFileIndex = fileIndex + 1,
                                    totalFiles = pendingFiles.size,
                                    currentRowIndex = rowIdx,
                                    totalRowsInFile = totalRows,
                                    stage = ImportStage.IMPORTING_ROWS,
                                )
                            )
                        },
                    )
                    totalSubmissionsCreated += fileStats.submissionsCreated
                    totalSubmissionsUpdated += fileStats.submissionsUpdated
                    totalAnswers += fileStats.answersImported
                    totalSkippedRows += fileStats.skippedRows
                    totalWarnings += fileStats.warningsCount
                }
            } catch (e: Exception) {
                totalErrors++
                AppLogManager.error(context, "${file.name}: Unexpected error during import", e)
            }

            onProgress(
                ImportProgress(
                    currentFileName = file.name,
                    currentFileIndex = fileIndex + 1,
                    totalFiles = pendingFiles.size,
                    currentRowIndex = totalRowsInFile,
                    totalRowsInFile = totalRowsInFile,
                    stage = ImportStage.RENAMING_FILE,
                )
            )

            val detailSummary = "${fileStats.totalSubmissions} submissions " +
                    "(${fileStats.submissionsCreated} created, ${fileStats.submissionsUpdated} updated), " +
                    "${fileStats.answersImported} answers, ${fileStats.skippedRows} skipped"

            val renamed = AppStorageManager.markImportCsvFileDone(context, file)
            if (renamed) {
                AppLogManager.info(
                    context,
                    "CSV import finished: ${file.name} -> ${file.name}.done ($detailSummary)",
                )
            } else {
                totalWarnings++
                AppLogManager.warn(
                    context,
                    "CSV import finished: ${file.name} ($detailSummary), but renaming to ${file.name}.done failed!",
                )
            }
        }

        return ImportSummary(
            filesProcessed = totalFilesProcessed,
            submissionsImported = totalSubmissionsCreated + totalSubmissionsUpdated,
            submissionsCreated = totalSubmissionsCreated,
            submissionsUpdated = totalSubmissionsUpdated,
            answersImported = totalAnswers,
            skippedRows = totalSkippedRows,
            warningsCount = totalWarnings,
            errorsCount = totalErrors,
        )
    }

    internal suspend fun importParsedRows(
        fileName: String,
        rows: List<CsvDataRow>,
        allChecklists: List<ChecklistEntity>,
        questionsCache: MutableMap<String, List<ChecklistQuestionEntity>>,
        submissionsById: MutableMap<String, ChecklistSubmissionEntity>,
        answersBySubmissionId: MutableMap<String, MutableList<ChecklistAnswerEntity>>,
        preferredLanguage: String,
        inspector: String?,
        location: String?,
        todayIso: String,
        questionRepository: ChecklistQuestionRepository,
        submissionRepository: ChecklistSubmissionRepository,
        answerRepository: ChecklistAnswerRepository,
        onWarn: (String) -> Unit = {},
        onRowProgress: (currentRow: Int, totalRows: Int) -> Unit = { _, _ -> },
    ): FileImportStats {
        var submissionsCreated = 0
        var submissionsUpdated = 0
        var answersImported = 0
        var skippedRows = 0
        var warningsCount = 0

        val missingChecklistsLogged = mutableSetOf<String>()
        val unmatchedColumnsLogged = mutableSetOf<String>()
        val unmatchedKeyQuestionsLogged = mutableSetOf<String>()
        val baseTimestamp = System.currentTimeMillis()

        rows.forEachIndexed { rowIndex, row ->
            onRowProgress(rowIndex + 1, rows.size)

            val checklist = findMatchingChecklist(
                checklists = allChecklists,
                title = row.checklistTitle,
                preferredLanguage = preferredLanguage,
            )
            if (checklist == null) {
                skippedRows++
                val key = row.checklistTitle.lowercase()
                if (missingChecklistsLogged.add(key)) {
                    warningsCount++
                    onWarn(
                        "$fileName: Checklist '${row.checklistTitle}' not found in database (line ${row.rowNumber})."
                    )
                }
                return@forEachIndexed
            }

            val questions = questionsCache.getOrPut(checklist.id) {
                questionRepository.getQuestionsListByChecklistId(checklist.id)
            }
            val answerableQuestions = questions.filter {
                !it.type.equals("header", ignoreCase = true)
            }
            val questionsByLowerTitle = answerableQuestions.associateBy {
                it.title.trim().lowercase()
            }

            val matchedAnswersByQuestionId =
                LinkedHashMap<String, Pair<ChecklistQuestionEntity, String>>()
            val answeredQuestionIds = mutableSetOf<String>()

            for (entry in row.answersByQuestionTitle) {
                val colTitle = entry.first
                val rawValue = entry.second
                val question = questionsByLowerTitle[colTitle.trim().lowercase()]
                if (question == null) {
                    val warnKey = "${checklist.id}|${colTitle.trim().lowercase()}"
                    if (unmatchedColumnsLogged.add(warnKey)) {
                        warningsCount++
                        val availableTitles = answerableQuestions.joinToString(", ") {
                            "'${it.title.trim()}'"
                        }
                        onWarn(
                            "$fileName: Column '$colTitle' does not match any question in checklist '${checklist.title}'. Available questions: $availableTitles"
                        )
                    }
                    continue
                }

                val trimmedValue = rawValue.trim()
                if (trimmedValue.isNotEmpty()) {
                    matchedAnswersByQuestionId[question.id] = question to trimmedValue
                    answeredQuestionIds.add(question.id)
                }
            }

            val allRequiredAnswered = answerableQuestions.all { q ->
                !q.required || answeredQuestionIds.contains(q.id)
            }
            val autoStatus = if (allRequiredAnswered) "COMPLETED" else "IN_PROGRESS"
            val finalStatus = resolveSubmissionStatus(
                rawStatus = row.status,
                fallbackStatus = autoStatus,
                fileName = fileName,
                rowNumber = row.rowNumber,
                onWarn = { msg ->
                    warningsCount++
                    onWarn(msg)
                },
            )
            val resolvedDate = resolveSubmissionDate(
                rawDate = row.date,
                preferredLanguage = preferredLanguage,
                fallbackDateIso = todayIso,
                fileName = fileName,
                rowNumber = row.rowNumber,
                onWarn = { msg ->
                    warningsCount++
                    onWarn(msg)
                },
            )
            val rowTimestamp = baseTimestamp + rowIndex

            val existingSubmission = findExistingSubmissionByKey(
                fileName = fileName,
                row = row,
                checklist = checklist,
                questionsByLowerTitle = questionsByLowerTitle,
                matchedAnswersByQuestionId = matchedAnswersByQuestionId,
                submissionsById = submissionsById,
                answersBySubmissionId = answersBySubmissionId,
                unmatchedKeyQuestionsLogged = unmatchedKeyQuestionsLogged,
                onWarn = { msg ->
                    warningsCount++
                    onWarn(msg)
                },
            )

            if (existingSubmission != null) {
                val updatedSubmission = existingSubmission.copy(
                    status = finalStatus,
                    inspector = row.inspector ?: inspector ?: existingSubmission.inspector,
                    location = row.location ?: location ?: existingSubmission.location,
                    notes = row.notes ?: existingSubmission.notes,
                    date = resolvedDate,
                    timestamp = rowTimestamp,
                )
                submissionRepository.updateChecklistSubmission(updatedSubmission)
                submissionsById[updatedSubmission.id] = updatedSubmission
                submissionsUpdated++

                val existingAnswers = answersBySubmissionId[updatedSubmission.id].orEmpty()
                val existingAnswersByQuestionId = existingAnswers.associateBy { it.questionid }
                val updatedAnswerList = mutableListOf<ChecklistAnswerEntity>()

                // Delete old answers not present in the new CSV row (full overwrite)
                for (oldAnswer in existingAnswers) {
                    if (!matchedAnswersByQuestionId.containsKey(oldAnswer.questionid)) {
                        answerRepository.deleteChecklistAnswer(oldAnswer)
                    }
                }

                // Update existing answers or insert new ones for all matched CSV values
                for ((questionId, pair) in matchedAnswersByQuestionId) {
                    val value = pair.second
                    val previous = existingAnswersByQuestionId[questionId]
                    if (previous != null) {
                        val updatedAnswer = previous.copy(
                            value = value,
                            timestamp = rowTimestamp,
                        )
                        answerRepository.updateChecklistAnswer(updatedAnswer)
                        updatedAnswerList.add(updatedAnswer)
                    } else {
                        val newAnswer = ChecklistAnswerEntity(
                            submissionid = updatedSubmission.id,
                            questionid = questionId,
                            value = value,
                            notes = null,
                            timestamp = rowTimestamp,
                        )
                        answerRepository.insertChecklistAnswer(newAnswer)
                        updatedAnswerList.add(newAnswer)
                    }
                    answersImported++
                }
                answersBySubmissionId[updatedSubmission.id] = updatedAnswerList
            } else {
                val submission = ChecklistSubmissionEntity(
                    checklistid = checklist.id,
                    status = finalStatus,
                    inspector = row.inspector ?: inspector,
                    location = row.location ?: location,
                    notes = row.notes,
                    date = resolvedDate,
                    timestamp = rowTimestamp,
                )
                submissionRepository.insertChecklistSubmission(submission)
                submissionsById[submission.id] = submission
                submissionsCreated++

                val insertedAnswers = mutableListOf<ChecklistAnswerEntity>()
                for ((questionId, pair) in matchedAnswersByQuestionId) {
                    val answer = ChecklistAnswerEntity(
                        submissionid = submission.id,
                        questionid = questionId,
                        value = pair.second,
                        notes = null,
                        timestamp = rowTimestamp,
                    )
                    answerRepository.insertChecklistAnswer(answer)
                    insertedAnswers.add(answer)
                    answersImported++
                }
                answersBySubmissionId[submission.id] = insertedAnswers
            }
        }

        return FileImportStats(
            submissionsCreated = submissionsCreated,
            submissionsUpdated = submissionsUpdated,
            answersImported = answersImported,
            skippedRows = skippedRows,
            warningsCount = warningsCount,
        )
    }

    private fun findExistingSubmissionByKey(
        fileName: String,
        row: CsvDataRow,
        checklist: ChecklistEntity,
        questionsByLowerTitle: Map<String, ChecklistQuestionEntity>,
        matchedAnswersByQuestionId: Map<String, Pair<ChecklistQuestionEntity, String>>,
        submissionsById: Map<String, ChecklistSubmissionEntity>,
        answersBySubmissionId: Map<String, MutableList<ChecklistAnswerEntity>>,
        unmatchedKeyQuestionsLogged: MutableSet<String>,
        onWarn: (String) -> Unit,
    ): ChecklistSubmissionEntity? {
        val keyTitle = row.keyQuestionTitle ?: return null
        val keyQuestion = questionsByLowerTitle[keyTitle.trim().lowercase()]
        if (keyQuestion == null) {
            val warnKey = "${checklist.id}|${keyTitle.trim().lowercase()}"
            if (unmatchedKeyQuestionsLogged.add(warnKey)) {
                onWarn(
                    "$fileName: Key question '$keyTitle' does not match any question in checklist '${checklist.title}'. Creating new submission(s)."
                )
            }
            return null
        }

        val keyValue = matchedAnswersByQuestionId[keyQuestion.id]?.second?.trim().orEmpty()
        if (keyValue.isEmpty()) {
            onWarn(
                "$fileName: Line ${row.rowNumber}: Empty value for key question '$keyTitle'. Creating new submission."
            )
            return null
        }

        return submissionsById.values
            .asSequence()
            .filter { it.checklistid == checklist.id }
            .sortedByDescending { it.timestamp }
            .firstOrNull { submission ->
                answersBySubmissionId[submission.id]
                    ?.any { ans ->
                        ans.questionid == keyQuestion.id &&
                                ans.value.trim().equals(keyValue, ignoreCase = true)
                    } == true
            }
    }

    private fun resolveSubmissionDate(
        rawDate: String?,
        preferredLanguage: String,
        fallbackDateIso: String,
        fileName: String,
        rowNumber: Int,
        onWarn: (String) -> Unit,
    ): String {
        val cleaned = rawDate?.trim().orEmpty()
        if (cleaned.isEmpty()) return fallbackDateIso

        val converted = DateUtil.toIsoDate(cleaned, preferredLanguage).trim()
        val match = STRICT_ISO_DATE_REGEX.matchEntire(converted)
        if (match != null) {
            val month = match.groupValues[2].toIntOrNull() ?: 0
            val day = match.groupValues[3].toIntOrNull() ?: 0
            if (month in 1..12 && day in 1..31) {
                return converted
            }
        }
        onWarn(
            "$fileName: Line $rowNumber: Unrecognized date '$cleaned' in '**date**' column; using default date ($fallbackDateIso)."
        )
        return fallbackDateIso
    }

    private fun resolveSubmissionStatus(
        rawStatus: String?,
        fallbackStatus: String,
        fileName: String,
        rowNumber: Int,
        onWarn: (String) -> Unit,
    ): String {
        val cleaned = rawStatus?.trim().orEmpty()
        if (cleaned.isEmpty()) return fallbackStatus

        return when (cleaned.lowercase(Locale.ROOT).replace('-', '_').replace(' ', '_')) {
            "completed", "abgeschlossen", "completado", "terminé", "termine", "done" -> "COMPLETED"
            "in_progress", "in_bearbeitung", "en_progreso", "en_cours", "open", "offen" -> "IN_PROGRESS"
            "signed", "signiert", "firmado", "signé", "signe" -> "SIGNED"
            else -> {
                onWarn(
                    "$fileName: Line $rowNumber: Unrecognized status '$cleaned' in '**status**' column; using automatic status ($fallbackStatus)."
                )
                fallbackStatus
            }
        }
    }

    private fun findMatchingChecklist(
        checklists: List<ChecklistEntity>,
        title: String,
        preferredLanguage: String,
    ): ChecklistEntity? {
        val target = title.trim()
        val matches = checklists.filter { it.title.trim().equals(target, ignoreCase = true) }
        if (matches.isEmpty()) return null
        return matches.firstOrNull {
            it.language.equals(preferredLanguage, ignoreCase = true)
        } ?: matches.first()
    }
}
