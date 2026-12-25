/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.util

import android.content.ClipData
import android.content.ContentUris
import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.graphics.pdf.PdfRenderer
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.os.ParcelFileDescriptor
import android.provider.MediaStore
import androidx.core.content.FileProvider
import androidx.core.graphics.createBitmap
import androidx.core.graphics.scale
import androidx.core.graphics.toColorInt
import androidx.core.net.toUri
import com.pobvol.mychecks.R
import com.pobvol.mychecks.data.local.ChecklistAnswerEntity
import com.pobvol.mychecks.data.local.ChecklistEntity
import com.pobvol.mychecks.data.local.ChecklistQuestionEntity
import com.pobvol.mychecks.data.local.ChecklistSubmissionEntity
import com.pobvol.mychecks.data.repository.UserSettings
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object PdfExporter {

    enum class HighlightColor {
        GREEN, YELLOW, RED, NONE
    }

    fun getPictureFile(context: Context, imagePath: String?): File? {
        if (imagePath.isNullOrBlank()) return null

        // 0. Check confirmed SAF export folder first
        AppStorageManager.materializeToCacheFile(
            context,
            AppStorageManager.SUBFOLDER_PICTURES,
            imagePath,
        )?.let { return it }
        AppStorageManager.materializeToCacheFile(
            context,
            AppStorageManager.SUBFOLDER_SQL,
            imagePath,
        )?.let { return it }

        // 1. Check primary pictures directory: /download/pobvolMyChecks/pictures
        val picturesDir = SqlExporter.getPicturesDir(context)
        val primaryFile = File(picturesDir, imagePath)
        if (primaryFile.exists()) return primaryFile

        val cacheFile = File(context.cacheDir, imagePath)
        if (cacheFile.exists()) return cacheFile

        // 2. Fallback to SQL export directory or root
        val sqlDir = SqlExporter.getSqlDir(context)
        val file = File(sqlDir, imagePath)
        if (file.exists()) return file

        val rootDir = SqlExporter.getPdfDir(context)
        val rootFile = File(rootDir, imagePath)
        if (rootFile.exists()) return rootFile

        val oldDir = File(
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS),
            "MyChecks"
        )
        val oldFile = File(oldDir, imagePath)
        if (oldFile.exists()) return oldFile

        return null
    }

    fun getDocumentFile(context: Context, documentPath: String?): File? {
        if (documentPath.isNullOrBlank()) return null

        // 0. Check confirmed SAF export folder first
        AppStorageManager.materializeToCacheFile(
            context,
            AppStorageManager.SUBFOLDER_DOCUMENTS,
            documentPath,
        )?.let { return it }
        AppStorageManager.materializeToCacheFile(
            context,
            AppStorageManager.SUBFOLDER_SQL,
            documentPath,
        )?.let { return it }

        // 1. Check primary documents directory: /download/pobvolMyChecks/documents
        val documentsDir = SqlExporter.getDocumentsDir(context)
        val primaryFile = File(documentsDir, documentPath)
        if (primaryFile.exists()) return primaryFile

        val cacheFile = File(context.cacheDir, documentPath)
        if (cacheFile.exists()) return cacheFile

        // 2. Fallback to SQL export directory or PDF directory
        val sqlDir = SqlExporter.getSqlDir(context)
        val sqlFile = File(sqlDir, documentPath)
        if (sqlFile.exists()) return sqlFile

        val pdfDir = SqlExporter.getPdfDir(context)
        val pdfFile = File(pdfDir, documentPath)
        if (pdfFile.exists()) return pdfFile

        return null
    }

    fun openPdfDocument(context: Context, documentPathOrUri: String): Boolean {
        val authority = "${context.packageName}.fileprovider"
        val contentUri = try {
            if (documentPathOrUri.startsWith("content://")) {
                val srcUri = documentPathOrUri.toUri()
                val previewFile = File(context.cacheDir, "preview_attachment.pdf")
                val copied = context.contentResolver.openInputStream(srcUri)?.use { input ->
                    previewFile.outputStream().use { output -> input.copyTo(output) }
                    true
                } ?: false
                if (copied && previewFile.exists() && previewFile.length() > 0) {
                    FileProvider.getUriForFile(context, authority, previewFile)
                } else {
                    srcUri
                }
            } else if (documentPathOrUri.startsWith("file://")) {
                val srcFile = File(documentPathOrUri.toUri().path ?: return false)
                if (!srcFile.exists()) return false
                val previewFile = File(context.cacheDir, srcFile.name)
                srcFile.copyTo(previewFile, overwrite = true)
                FileProvider.getUriForFile(context, authority, previewFile)
            } else {
                val existingFile = getDocumentFile(context, documentPathOrUri) ?: return false
                val previewFile = File(context.cacheDir, existingFile.name)
                existingFile.copyTo(previewFile, overwrite = true)
                FileProvider.getUriForFile(context, authority, previewFile)
            }
        } catch (e: Exception) {
            e.printStackTrace()
            return false
        }

        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(contentUri, "application/pdf")
            clipData = ClipData.newUri(context.contentResolver, "PDF Document", contentUri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }

        return try {
            context.startActivity(intent)
            true
        } catch (_: Exception) {
            try {
                val chooser =
                    Intent.createChooser(intent, context.getString(R.string.open_pdf_document))
                        .apply {
                            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                        }
                context.startActivity(chooser)
                true
            } catch (e: Exception) {
                e.printStackTrace()
                false
            }
        }
    }

    private fun truncateText(paint: Paint, text: String, maxWidth: Float): String {
        if (paint.measureText(text) <= maxWidth) return text
        var truncated = text
        while (truncated.isNotEmpty() && paint.measureText("$truncated...") > maxWidth) {
            truncated = truncated.dropLast(1)
        }
        return "$truncated..."
    }

    private fun getOrderedSelectedOptions(
        questionOptions: String?,
        answerValue: String
    ): List<String> {
        val selectedSet =
            answerValue.split(",").map { it.trim() }.filter { it.isNotBlank() }.toSet()
        val definedOptions =
            questionOptions?.split(",")?.map { it.trim() }?.filter { it.isNotBlank() }
                ?: emptyList()
        if (definedOptions.isNotEmpty()) {
            val ordered = definedOptions.filter { selectedSet.contains(it) }
            val remaining = selectedSet.filter { !definedOptions.contains(it) }
            return ordered + remaining
        }
        return selectedSet.toList()
    }

    private fun getComboboxHighlightColor(questionOptions: String?, answerValue: String): HighlightColor {
        if (questionOptions.isNullOrBlank()) {
            val lower = answerValue.lowercase()
            return when {
                lower.contains("ohne") || lower.contains("ok") || lower.contains("bestanden") -> HighlightColor.GREEN
                lower.contains("erforderlich") || lower.contains("danger") || lower.contains("schwer") -> HighlightColor.RED
                lower.contains("beseitigt") || lower.contains("minor") || lower.contains("gering") -> HighlightColor.YELLOW
                else -> HighlightColor.NONE
            }
        }

        val optionsList = questionOptions.split(",").map { it.trim() }
        val matchingOption = optionsList.find { 
            cleanOptionText(it).equals(answerValue, ignoreCase = true) || it.equals(answerValue, ignoreCase = true) 
        } ?: optionsList.firstOrNull() ?: ""

        val lowerOpt = matchingOption.lowercase()
        return when {
            lowerOpt.contains("[green]") || lowerOpt.contains("[grün]") || lowerOpt.contains("[gruen]") -> HighlightColor.GREEN
            lowerOpt.contains("[yellow]") || lowerOpt.contains("[gelb]") -> HighlightColor.YELLOW
            lowerOpt.contains("[red]") || lowerOpt.contains("[rot]") -> HighlightColor.RED
            else -> {
                val lowerVal = answerValue.lowercase()
                when {
                    lowerVal.contains("ohne") || lowerVal.contains("ok") || lowerVal.contains("bestanden") -> HighlightColor.GREEN
                    lowerVal.contains("erforderlich") || lowerVal.contains("danger") || lowerVal.contains("schwer") -> HighlightColor.RED
                    lowerVal.contains("beseitigt") || lowerVal.contains("minor") || lowerVal.contains("gering") -> HighlightColor.YELLOW
                    else -> HighlightColor.NONE
                }
            }
        }
    }

    private fun cleanOptionText(optionText: String): String {
        return optionText
            .replace(Regex("(?i)\\[green]"), "")
            .replace(Regex("(?i)\\[grün]"), "")
            .replace(Regex("(?i)\\[gruen]"), "")
            .replace(Regex("(?i)\\[yellow]"), "")
            .replace(Regex("(?i)\\[gelb]"), "")
            .replace(Regex("(?i)\\[red]"), "")
            .replace(Regex("(?i)\\[rot]"), "")
            .trim()
    }

    private fun calculateMultiLineHeight(
        text: String,
        paint: Paint,
        maxWidth: Float,
        lineHeight: Float
    ): Float {
        var lineCount = 0
        val paragraphs = text.replace("\r\n", "\n").split("\n")
        paragraphs.forEach { paragraph ->
            if (paragraph.isBlank()) {
                lineCount++
                return@forEach
            }
            val words = paragraph.split(" ")
            var currentLine = StringBuilder()
            for (word in words) {
                if (paint.measureText(word) > maxWidth) {
                    if (currentLine.isNotEmpty()) {
                        lineCount++
                        currentLine = StringBuilder()
                    }
                    var subWord = StringBuilder()
                    for (char in word) {
                        val testSub = subWord.toString() + char
                        if (paint.measureText(testSub) <= maxWidth) {
                            subWord.append(char)
                        } else {
                            lineCount++
                            subWord = StringBuilder(char.toString())
                        }
                    }
                    if (subWord.isNotEmpty()) {
                        currentLine = subWord
                    }
                } else {
                    val testLine = if (currentLine.isEmpty()) word else "$currentLine $word"
                    if (paint.measureText(testLine) <= maxWidth) {
                        currentLine.append(if (currentLine.isEmpty()) word else " $word")
                    } else {
                        lineCount++
                        currentLine = StringBuilder(word)
                    }
                }
            }
            if (currentLine.isNotEmpty()) {
                lineCount++
            }
        }
        return lineCount * lineHeight
    }

    private fun drawMultiLineText(
        getCanvas: () -> Canvas,
        text: String,
        startX: Float,
        startY: Float,
        paint: Paint,
        maxWidth: Float,
        lineHeight: Float = 16f,
        bottomLimit: Float = 760f,
        onPageOverflow: () -> Unit = {}
    ): Float {
        var currentY = startY
        val paragraphs = text.replace("\r\n", "\n").split("\n")

        paragraphs.forEach { paragraph ->
            if (paragraph.isBlank()) {
                currentY += lineHeight
                return@forEach
            }

            val words = paragraph.split(" ")
            var currentLine = StringBuilder()

            for (word in words) {
                if (paint.measureText(word) > maxWidth) {
                    if (currentLine.isNotEmpty()) {
                        if (currentY > bottomLimit) {
                            onPageOverflow()
                            currentY = 90f
                        }
                        getCanvas().drawText(currentLine.toString(), startX, currentY, paint)
                        currentY += lineHeight
                        currentLine = StringBuilder()
                    }

                    var subWord = StringBuilder()
                    for (char in word) {
                        val testSub = subWord.toString() + char
                        if (paint.measureText(testSub) <= maxWidth) {
                            subWord.append(char)
                        } else {
                            if (currentY > bottomLimit) {
                                onPageOverflow()
                                currentY = 90f
                            }
                            getCanvas().drawText(subWord.toString(), startX, currentY, paint)
                            currentY += lineHeight
                            subWord = StringBuilder(char.toString())
                        }
                    }
                    if (subWord.isNotEmpty()) {
                        currentLine = subWord
                    }
                } else {
                    val testLine = if (currentLine.isEmpty()) word else "$currentLine $word"
                    if (paint.measureText(testLine) <= maxWidth) {
                        currentLine.append(if (currentLine.isEmpty()) word else " $word")
                    } else {
                        if (currentY > bottomLimit) {
                            onPageOverflow()
                            currentY = 90f
                        }
                        getCanvas().drawText(currentLine.toString(), startX, currentY, paint)
                        currentY += lineHeight
                        currentLine = StringBuilder(word)
                    }
                }
            }

            if (currentLine.isNotEmpty()) {
                if (currentY > bottomLimit) {
                    onPageOverflow()
                    currentY = 90f
                }
                getCanvas().drawText(currentLine.toString(), startX, currentY, paint)
                currentY += lineHeight
            }
        }

        return currentY
    }

    fun createSubmissionPdfDocument(
        context: Context,
        submission: ChecklistSubmissionEntity,
        checklist: ChecklistEntity?,
        questions: List<ChecklistQuestionEntity>,
        answers: List<ChecklistAnswerEntity>,
        settings: UserSettings = UserSettings(),
    ): PdfDocument {
        return createSubmissionPdfDocumentV1(
            context,
            submission,
            checklist,
            questions,
            answers,
            settings
        )
    }

    private fun getLocalizedContext(context: Context, language: String): Context {
        val langTag = language.takeIf { it.isNotBlank() } ?: "en"
        val locale = Locale.forLanguageTag(langTag)
        val config = Configuration(context.resources.configuration)
        config.setLocale(locale)
        return context.createConfigurationContext(config)
    }

    private fun getLocalizedStatus(
        context: Context,
        status: String,
        preferredLang: String = ""
    ): String {
        val localizedContext =
            if (preferredLang.isNotBlank()) getLocalizedContext(context, preferredLang) else context
        val upper = status.uppercase()
        return when {
            upper == "SIGNED" || upper == "SIGNIERT" || upper == "UNTERSCHRIEBEN" || upper == "FIRMADO" || upper == "SIGNÉ" ->
                localizedContext.getString(R.string.status_signed)

            upper == "COMPLETED" || upper == "ABGESCHLOSSEN" || upper == "COMPLETADO" || upper == "TERMINÉ" ->
                localizedContext.getString(R.string.status_completed)

            upper == "IN_PROGRESS" || upper == "IN BEARBEITUNG" || upper == "EN PROGRESO" || upper == "EN COURS" || upper.contains(
                "BEARBEITUNG"
            ) || upper.contains("PROGRESO") || upper.contains("COURS") ->
                localizedContext.getString(R.string.status_in_progress)

            upper == "PENDING" || upper == "AUSSTEHEND" || upper == "PENDIENTE" || upper == "EN ATTENTE" ->
                localizedContext.getString(R.string.status_pending)

            else -> status
        }
    }

    private fun createSubmissionPdfDocumentV1(
        context: Context,
        submission: ChecklistSubmissionEntity,
        checklist: ChecklistEntity?,
        questions: List<ChecklistQuestionEntity>,
        answers: List<ChecklistAnswerEntity>,
        settings: UserSettings = UserSettings(),
    ): PdfDocument {
        val context = getLocalizedContext(context, settings.preferredLanguage)
        val answersMap = answers.filter { it.submissionid == submission.id }.associateBy { it.questionid }
        val pdfDocument = PdfDocument()

        val pageWidth = 595
        val pageHeight = 842
        val startX = 40f
        val endX = 555f
        val bottomLimit = 760f

        var pageNum = 1
        var pageInfo = PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNum).create()
        var page = pdfDocument.startPage(pageInfo)
        var canvas: Canvas = page.canvas

        val paint = Paint().apply {
            isAntiAlias = true
            color = Color.BLACK
        }

        val dividerPaint = Paint().apply {
            color = Color.LTGRAY
            strokeWidth = 0.5f
        }

        var y = 50f

        fun drawFooter() {
            paint.textSize = 9f
            paint.color = Color.GRAY
            var footerLine = ""
            if (settings.includeTimestamp) {
                val datePart = DateUtil.getCurrentDateForLanguage(settings.preferredLanguage)
                val timePattern = if (settings.preferredLanguage.startsWith(
                        "en",
                        ignoreCase = true
                    )
                ) "hh:mm a" else "HH:mm"
                val timePart = SimpleDateFormat(timePattern, Locale.getDefault()).format(Date())
                val formattedGenerated = "$datePart • $timePart"
                footerLine += context.getString(R.string.pdf_generated_on, formattedGenerated)
            }
            if (settings.pdfIncludePageNumber) {
                if (footerLine.isNotEmpty()) footerLine += "  •  "
                footerLine += context.getString(R.string.pdf_page_number, pageNum)
            }
            if (footerLine.isNotEmpty()) {
                canvas.drawText(footerLine, startX, 810f, paint)
            }
            if (settings.pdfFooterText.isNotBlank()) {
                canvas.drawText(settings.pdfFooterText, startX, 796f, paint)
            }
        }

        val blueBgPaint = Paint().apply {
            color = "#82CFFD".toColorInt()
            style = Paint.Style.FILL
            isAntiAlias = true
        }

        val tableHeaderPosText =
            settings.pdfTableHeaderPos.ifBlank { context.getString(R.string.pdf_pos) }
        val tableHeaderCheckpointText =
            settings.pdfTableHeaderCheckpoint.ifBlank { context.getString(R.string.pdf_checkpoint) }
        val tableHeaderResultText =
            settings.pdfTableHeaderResult.ifBlank { context.getString(R.string.pdf_status) }

        fun drawTableHeader() {
            val tableHeaderRect = RectF(startX, y, endX, y + 20f)
            canvas.drawRect(tableHeaderRect, blueBgPaint)

            paint.textSize = 10f
            paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            paint.color = Color.BLACK

            val posX = startX + 6f
            val resultRightX = endX - 12f
            val maxPosWidth = (endX - startX) * 0.25f
            val drawnPos = truncateText(paint, tableHeaderPosText, maxPosWidth)
            val maxResultWidth = (endX - startX) * 0.30f
            val drawnResult = truncateText(paint, tableHeaderResultText, maxResultWidth)

            val checkpointX = maxOf(startX + 40f, posX + paint.measureText(drawnPos) + 8f)
            val resultWidth = paint.measureText(drawnResult)
            val maxCheckpointWidth =
                (resultRightX - resultWidth - 8f - checkpointX).coerceAtLeast(40f)
            val drawnCheckpoint =
                truncateText(paint, tableHeaderCheckpointText, maxCheckpointWidth)

            canvas.drawText(drawnPos, posX, y + 14f, paint)
            canvas.drawText(drawnCheckpoint, checkpointX, y + 14f, paint)
            paint.textAlign = Paint.Align.RIGHT
            canvas.drawText(drawnResult, resultRightX, y + 14f, paint)
            paint.textAlign = Paint.Align.LEFT

            y += 24f
        }

        fun startNewPage(): Float {
            drawFooter()
            pdfDocument.finishPage(page)
            pageNum++
            pageInfo = PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNum).create()
            page = pdfDocument.startPage(pageInfo)
            canvas = page.canvas
            y = 50f

            if (settings.pdfHeaderTitle.isNotBlank()) {
                //hasHeaderContent = true
                paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
                paint.textSize = 16f
                paint.color = Color.BLACK
                canvas.drawText(settings.pdfHeaderTitle, startX, y, paint)
                y += 24f
            }

            // print Checklist title & Status
            val headerTitleParts = mutableListOf<String>()
            val headerDescriptionParts = mutableListOf<String>()
            if (checklist != null) {
                headerTitleParts.add(checklist.title)
                headerDescriptionParts.add(checklist.description)
            }

            if (settings.pdfIncludeStatus) {
                val translatedStatus =
                    getLocalizedStatus(context, submission.status, settings.preferredLanguage)
                headerTitleParts.add("(" + translatedStatus + ")")
            }

            if (settings.pdfIncludeChecklistTitle && headerTitleParts.isNotEmpty()) {
                paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
                paint.textSize = 14f
                paint.color = Color.BLACK
                canvas.drawText(headerTitleParts.joinToString(" "), startX, y, paint)
                y += 20f
            }

            val descriptionText = headerDescriptionParts.joinToString(" ").trim()
            if (settings.pdfIncludeChecklistDescription && descriptionText.isNotBlank()) {
                paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.NORMAL)
                paint.textSize = 11f
                paint.color = Color.DKGRAY
                y = drawMultiLineText(
                    getCanvas = { canvas },
                    text = descriptionText,
                    startX = startX,
                    startY = y,
                    paint = paint,
                    maxWidth = endX - startX,
                    lineHeight = 16f,
                    bottomLimit = bottomLimit,
                    onPageOverflow = {}
                )
                y += 6f
            }

            // Questions section
            y += 4f
            if (y + 100f > bottomLimit) {
                startNewPage()
                y += 4f
            }

            drawTableHeader()
            return y
        }

        // Inspection Header Details (Page 1)
        if (settings.pdfHeaderTitle.isNotBlank()) {
            paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            paint.textSize = 16f
            paint.color = Color.BLACK
            canvas.drawText(settings.pdfHeaderTitle, startX, y, paint)
            y += 24f
        }

        // print Checklist title & Status
        val headerTitleParts = mutableListOf<String>()
        val headerDescriptionParts = mutableListOf<String>()
        if (checklist != null) {
            headerTitleParts.add(checklist.title)
            headerDescriptionParts.add(checklist.description)
        }
        if (settings.pdfIncludeStatus) {
            val translatedStatus =
                getLocalizedStatus(context, submission.status, settings.preferredLanguage)
            headerTitleParts.add("($translatedStatus)")
        }

        if (settings.pdfIncludeChecklistTitle && headerTitleParts.isNotEmpty()) {
            paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            paint.textSize = 14f
            paint.color = Color.BLACK
            canvas.drawText(headerTitleParts.joinToString(" "), startX, y, paint)
            y += 20f
        }

        // print Checklist description
        paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.NORMAL)
        paint.textSize = 11f
        paint.color = Color.DKGRAY

        val descriptionText = headerDescriptionParts.joinToString(" ").trim()
        if (settings.pdfIncludeChecklistDescription && descriptionText.isNotBlank()) {
            y = drawMultiLineText(
                getCanvas = { canvas },
                text = descriptionText,
                startX = startX,
                startY = y,
                paint = paint,
                maxWidth = endX - startX,
                lineHeight = 16f,
                bottomLimit = bottomLimit,
                onPageOverflow = { startNewPage() }
            )
            y += 6f
        }

        // print Notes
        if (settings.pdfIncludeNotes && !submission.notes.isNullOrBlank()) {
            val cappedNotes =
                if (submission.notes.length > 1000) submission.notes.take(997) + "..." else submission.notes

            paint.typeface = Typeface.create(
                Typeface.DEFAULT,
                if (settings.pdfNotesBold) Typeface.BOLD else Typeface.NORMAL
            )
            paint.textSize = 11f
            paint.color = if (settings.pdfNotesBold) Color.BLACK else Color.DKGRAY

            y = drawMultiLineText(
                getCanvas = { canvas },
                text = cappedNotes,
                startX = startX,
                startY = y,
                paint = paint,
                maxWidth = endX - startX,
                lineHeight = 16f,
                bottomLimit = bottomLimit,
                onPageOverflow = { startNewPage() }
            )
        }

        //----------------------------------------------------------------------
        // Questions section
        y += 4f
        if (y + 100f > bottomLimit) {
            startNewPage()
            y += 4f
        }

        val greenLinePaint = Paint().apply {
            color = "#008000".toColorInt()
            strokeWidth = 3f
            isAntiAlias = true
        }

        drawTableHeader()

        val allSorted = questions.sortedWith(compareBy({ it.sortno }, { it.id }))

        fun questionQualifies(q: ChecklistQuestionEntity): Boolean {
            if (q.type.lowercase() == "header") return false
            val answerEntity = answersMap[q.id]
            val hasAnswer =
                !answerEntity?.value.isNullOrBlank() ||
                        !answerEntity?.imagePath.isNullOrBlank() ||
                        !answerEntity?.documentPath.isNullOrBlank()
            return settings.includeUnansweredQuestions || hasAnswer
        }

        val attachedDocuments = mutableListOf<Pair<String, File>>()

        val validHeaderIds = mutableSetOf<String>()
        var currentHeaderId: String? = null
        var currentHeaderHasQualifyingQuestion = false

        for (q in allSorted) {
            if (q.type.lowercase() == "header") {
                if (currentHeaderId != null && currentHeaderHasQualifyingQuestion) {
                    validHeaderIds.add(currentHeaderId)
                }
                currentHeaderId = q.id
                currentHeaderHasQualifyingQuestion = false
            } else {
                if (questionQualifies(q)) {
                    currentHeaderHasQualifyingQuestion = true
                }
            }
        }
        if (currentHeaderId != null && currentHeaderHasQualifyingQuestion) {
            validHeaderIds.add(currentHeaderId)
        }

        val sortedQuestions = allSorted.filter { q ->
            if (q.type.lowercase() == "header") {
                validHeaderIds.contains(q.id)
            } else {
                questionQualifies(q)
            }
        }

        val hasCheckpoints = sortedQuestions.any { it.type.lowercase() == "header" }
        var checkpointIndex = 0
        var questionIndex = 0

        sortedQuestions.forEachIndexed { qIndex, q ->

            val isHeader = q.type.lowercase() == "header"
            val computedPos: String
            if (isHeader) {
                checkpointIndex++
                questionIndex = 0
                computedPos = "$checkpointIndex."
            } else {
                questionIndex++
                if (hasCheckpoints) {
                    if (checkpointIndex > 0) {
                        computedPos = "$checkpointIndex.$questionIndex."
                    } else {
                        computedPos = "$questionIndex."
                    }
                } else {
                    computedPos = "$questionIndex."
                }
            }

            if (isHeader) {
                val headerText = "$computedPos ${q.title}"

                val headerHeight = if (!q.description.isNullOrBlank()) 36f else 24f

                // Orphan Checkpoint Header Prevention: Ensure Checkpoint Header + Next Question (and Signature) fit together
                var nextItemRequiredHeight = 35f
                if (qIndex + 1 <= sortedQuestions.lastIndex) {
                    val nextQ = sortedQuestions[qIndex + 1]
                    if (nextQ.type.lowercase() != "header") {
                        val nextAnsObj = answersMap[nextQ.id]
                        val nextAnsNotes = nextAnsObj?.notes ?: ""

                        var nextLeftH = 20f
                        if (!nextQ.description.isNullOrBlank()) {
                            nextLeftH += 20f
                        }
                        if (settings.pdfIncludeAnswerNotes && nextAnsNotes.isNotBlank()) {
                            nextLeftH += 16f
                        }
                        if (settings.pdfIncludeAnswerPicture && !nextAnsObj?.imagePath.isNullOrBlank()) {
                            nextLeftH += 100f
                        }
                        if (!nextAnsObj?.documentPath.isNullOrBlank()) {
                            nextLeftH += 20f
                        }

                        val nextIsLast = (qIndex + 1 == sortedQuestions.lastIndex)
                        val nextSigH = if (nextIsLast) 75f else 0f

                        nextItemRequiredHeight = maxOf(35f, nextLeftH) + 12f + nextSigH
                    }
                }

                val totalHeaderNeeded = headerHeight + nextItemRequiredHeight

                if (y + totalHeaderNeeded > bottomLimit) {
                    if (y > 140f) {
                        startNewPage()
                    }
                }

                val bgPaint = Paint().apply {
                    color = "#E8EEF5".toColorInt()
                    style = Paint.Style.FILL
                }
                canvas.drawRect(startX, y, endX, y + headerHeight + 4f, bgPaint)

                paint.textSize = 11f
                paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
                paint.color = "#1A365D".toColorInt()
                canvas.drawText(headerText, startX + 8f, y + 16f, paint)

                if (!q.description.isNullOrBlank()) {
                    paint.textSize = 9f
                    paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.ITALIC)
                    paint.color = Color.DKGRAY
                    canvas.drawText(q.description, startX + 8f, y + 28f, paint)
                }

                y += headerHeight + 8f
                return@forEachIndexed
            }

            val answerEntity = answersMap[q.id]
            val answerValueRaw = answerEntity?.value ?: context.getString(R.string.pdf_no_answer)
            val answerValueFormatted = when (q.type.lowercase()) {
                "checkbox" -> {
                    if (answerValueRaw.equals(
                            "true",
                            ignoreCase = true
                        ) || answerValueRaw.equals(
                            "yes",
                            ignoreCase = true
                        ) || answerValueRaw.equals("ja", ignoreCase = true)
                    ) {
                        context.getString(R.string.pdf_yes)
                    } else if (answerValueRaw.equals(
                            "false",
                            ignoreCase = true
                        ) || answerValueRaw.equals(
                            "no",
                            ignoreCase = true
                        ) || answerValueRaw.equals("nein", ignoreCase = true)
                    ) {
                        context.getString(R.string.pdf_no)
                    } else {
                        answerValueRaw
                    }
                }

                "number" -> DateUtil.formatNumberForPdf(answerValueRaw, settings.preferredLanguage)
                "date" -> DateUtil.formatDateForDisplay(answerValueRaw, settings.preferredLanguage)
                "date_time", "datetime" -> DateUtil.formatDateTimeForDisplay(
                    answerValueRaw,
                    settings.preferredLanguage
                )

                else -> answerValueRaw
            }
            val answerValue =
                if (answerValueFormatted.length > 1000) answerValueFormatted.take(997) + "..." else answerValueFormatted

            val linePadding = if (qIndex > 0) 6f else 0f
            val answerLineHeight = 16f
            val noteLineHeight = 14f
            val titleYOffset = 24f

            val hasTitle = settings.pdfIncludeQuestionTitle
            val hasDescription =
                settings.pdfIncludeQuestionDescription && !q.description.isNullOrBlank()
            val hasValue = settings.pdfIncludeAnswerValue
            val hasNotes = settings.pdfIncludeAnswerNotes && !answerEntity?.notes.isNullOrBlank()
            val qType = q.type.lowercase()

            val maxAvailableLineWidth = (endX - 12f) - (startX + 40f)
            val isShortTextOnRight = if (qType in listOf(
                    "text",
                    "qr-code",
                    "qrcode",
                    "nfc",
                    "gps",
                    "formula",
                    OverviewSummaryUtil.OTHER_CHECKLIST_TYPE,
                ) && hasValue && answerValue.isNotBlank()
            ) {
                val noNewLines = !answerValue.contains("\n") && !answerValue.contains("\r")
                if (noNewLines) {
                    paint.textSize = 10f
                    paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
                    val titleWidth = if (hasTitle) paint.measureText(q.title) else 0f
                    paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.NORMAL)
                    val ansWidth = paint.measureText(answerValue)
                    (titleWidth + ansWidth + 30f) <= maxAvailableLineWidth
                } else false
            } else false

            val isRightAlignedType =
                qType in listOf(
                    "number",
                    "combobox",
                    "multiselect",
                    "checkbox",
                    "date",
                    "date_time",
                    "datetime"
                ) || isShortTextOnRight


            // Calculate Left Block Height (Title + Description + Notes + Left Answer + Picture)
            var leftBlockHeight = 0f
            if (hasTitle) leftBlockHeight += 14f
            if (hasDescription) {
                paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.ITALIC)
                paint.textSize = 10f
                leftBlockHeight += calculateMultiLineHeight(
                    "    ${q.description}",
                    paint,
                    endX - startX,
                    noteLineHeight
                )
            }
            if (hasNotes) {
                paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.ITALIC)
                paint.textSize = 10f
                leftBlockHeight += calculateMultiLineHeight(
                    "    ${answerEntity.notes}",
                    paint,
                    endX - startX,
                    noteLineHeight
                )
            }
            if (hasValue && !isRightAlignedType) {
                paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.NORMAL)
                paint.textSize = 11f
                val answerContent = "    $answerValue"
                leftBlockHeight += calculateMultiLineHeight(
                    answerContent,
                    paint,
                    endX - startX,
                    answerLineHeight
                )
            }

            var picBitmap: Bitmap? = null
            var picHeight = 0f
            if (settings.pdfIncludeAnswerPicture && !answerEntity?.imagePath.isNullOrBlank()) {
                val picFile = getPictureFile(context, answerEntity.imagePath)
                if (picFile != null && picFile.exists()) {
                    try {
                        val maxAllowedWidthInt = when (answerEntity.pictureSize.lowercase()) {
                            "small", "s" -> settings.pdfPictureSizeSmall
                            "large", "l" -> settings.pdfPictureSizeLarge
                            else -> settings.pdfPictureSizeMedium
                        }
                        val options = BitmapFactory.Options().apply { inJustDecodeBounds = true }
                        BitmapFactory.decodeFile(picFile.absolutePath, options)
                        var sampleSize = 1
                        while ((options.outWidth / (sampleSize * 2)) >= maxAllowedWidthInt && (options.outHeight / (sampleSize * 2)) >= maxAllowedWidthInt) {
                            sampleSize *= 2
                        }
                        val decodeOpts = BitmapFactory.Options().apply { inSampleSize = sampleSize }
                        val decoded = BitmapFactory.decodeFile(picFile.absolutePath, decodeOpts)
                        if (decoded != null) {
                            val maxAllowedWidth = maxAllowedWidthInt.toFloat()
                            val targetWidth = minOf(decoded.width.toFloat(), maxAllowedWidth)
                            val targetHeight =
                                (decoded.height.toFloat() / decoded.width.toFloat()) * targetWidth
                            picBitmap = decoded.scale(
                                targetWidth.toInt().coerceAtLeast(1),
                                targetHeight.toInt().coerceAtLeast(1)
                            )
                            if (picBitmap != decoded) {
                                decoded.recycle()
                            }
                            picHeight = targetHeight + 8f
                            leftBlockHeight += picHeight
                        }
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
            }

            val attachedDocFile = getDocumentFile(context, answerEntity?.documentPath)
            val hasAttachedDocument = !answerEntity?.documentPath.isNullOrBlank()
            if (hasAttachedDocument) {
                paint.textSize = 9.5f
                paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.ITALIC)
                val docLabelText = "    " + context.getString(
                    R.string.pdf_document_attachment_label,
                    attachedDocFile?.name ?: answerEntity.documentPath.orEmpty()
                )
                leftBlockHeight += calculateMultiLineHeight(
                    docLabelText,
                    paint,
                    320f,
                    noteLineHeight
                ) + 4f
            }

            // Calculate Right Block Height
            var rightBlockHeight = 0f
            if (hasValue && isRightAlignedType) {
                if (qType == "multiselect") {
                    val optionsSelected = getOrderedSelectedOptions(q.options, answerValue)
                    rightBlockHeight += maxOf(1, optionsSelected.size) * answerLineHeight
                } else {
                    rightBlockHeight += answerLineHeight
                }
            }

            val questionRowContentHeight = maxOf(leftBlockHeight, rightBlockHeight)
            val blockHeight = questionRowContentHeight + linePadding

            val isLastQuestion = (qIndex == sortedQuestions.lastIndex)
            val signatureBlockHeight = 75f
            val totalRequiredHeight =
                if (isLastQuestion) blockHeight + signatureBlockHeight else blockHeight

            if (blockHeight > linePadding) {
                if (y + totalRequiredHeight > bottomLimit) {
                    if (y > 140f && totalRequiredHeight <= (bottomLimit - 50f)) {
                        startNewPage()
                    }
                }

                val startY = y
                var leftY = startY
                var rightY = startY


                //canvas.drawLine(endX - 2f, y - 4f, endX - 2f, y + blockHeight - 6f, greenLinePaint)

                // print POS
                paint.textSize = 10f
                paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
                paint.textAlign = Paint.Align.LEFT
                canvas.drawText(computedPos, 46f, y + 10f, paint)


                // LEFT BLOCK RENDERING (Title -> Left Answer -> Notes -> Picture)

                // TITLE
                if (hasTitle) {
                    paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
                    paint.textAlign = Paint.Align.LEFT
                    paint.color = Color.BLACK
                    val titleStr = truncateText(paint, q.title, 320f)
                    canvas.drawText(titleStr, startX + 40f, y + 10f, paint)
                    leftY = y + titleYOffset
                }

                // QUESTION DESCRIPTION
                if (hasDescription && q.description.isNotBlank()) {
                    paint.textSize = 10f
                    paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.ITALIC)
                    paint.color = Color.DKGRAY
                    val descContent = "    ${q.description}"
                    leftY = drawMultiLineText(
                        getCanvas = { canvas },
                        text = descContent,
                        startX = startX + 40f,
                        startY = leftY,
                        paint = paint,
                        maxWidth = 320f,
                        lineHeight = noteLineHeight,
                        bottomLimit = bottomLimit,
                        onPageOverflow = { startNewPage() }
                    )
                }

                // NOTES
                if (hasNotes) {
                    paint.textSize = 10f
                    paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.ITALIC)
                    paint.color = Color.DKGRAY
                    val notesRaw = answerEntity.notes
                    val notesText =
                        if (notesRaw.length > 1000) notesRaw.take(997) + "..." else notesRaw
                    val notesContent = "    $notesText"
                    leftY = drawMultiLineText(
                        getCanvas = { canvas },
                        text = notesContent,
                        startX = startX + 40f,
                        startY = leftY,
                        paint = paint,
                        maxWidth = 320f,
                        lineHeight = noteLineHeight,
                        bottomLimit = bottomLimit,
                        onPageOverflow = { startNewPage() }
                    )
                }

                // TEXT VALUE (Answer at last)
                if (hasValue && !isRightAlignedType) {
                    paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.NORMAL)
                    paint.color = Color.BLACK
                    val answerContent = "    $answerValue"
                    leftY = drawMultiLineText(
                        getCanvas = { canvas },
                        text = answerContent,
                        startX = startX + 40f,
                        startY = leftY,
                        paint = paint,
                        maxWidth = 320f,
                        lineHeight = answerLineHeight,
                        bottomLimit = bottomLimit,
                        onPageOverflow = { startNewPage() }
                    )
                }

                // PICTURES must be printed below of notes
                if (picBitmap != null && picHeight > 0f) {
                    try {
                        val maxAllowedWidth = when (answerEntity?.pictureSize?.lowercase()) {
                            "small", "s" -> settings.pdfPictureSizeSmall.toFloat()
                            "large", "l" -> settings.pdfPictureSizeLarge.toFloat()
                            else -> settings.pdfPictureSizeMedium.toFloat()
                        }
                        val targetWidth = minOf(picBitmap.width.toFloat(), maxAllowedWidth)
                        val targetHeight =
                            (picBitmap.height.toFloat() / picBitmap.width.toFloat()) * targetWidth
                        val destRect = RectF(
                            startX + 40f,
                            leftY,
                            startX + 40f + targetWidth,
                            leftY + targetHeight
                        )
                        val bitmapPaint = Paint().apply {
                            isAntiAlias = true
                            isFilterBitmap = true
                            isDither = true
                        }
                        canvas.drawBitmap(picBitmap, null, destRect, bitmapPaint)
                        leftY += targetHeight + 10f
                    } catch (e: Exception) {
                        e.printStackTrace()
                    } finally {
                        picBitmap.recycle()
                    }
                }

                // PDF DOCUMENT ATTACHMENT NOTE (and queue for appended pages)
                if (hasAttachedDocument) {
                    paint.textSize = 9.5f
                    paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.ITALIC)
                    paint.color = "#1F4E79".toColorInt()
                    val docLabelText = "    " + context.getString(
                        R.string.pdf_document_attachment_label,
                        attachedDocFile?.name ?: answerEntity.documentPath.orEmpty()
                    )
                    leftY = drawMultiLineText(
                        getCanvas = { canvas },
                        text = docLabelText,
                        startX = startX + 40f,
                        startY = leftY,
                        paint = paint,
                        maxWidth = 320f,
                        lineHeight = noteLineHeight,
                        bottomLimit = bottomLimit,
                        onPageOverflow = { startNewPage() }
                    )
                    leftY += 4f
                    if (attachedDocFile != null && attachedDocFile.exists()) {
                        attachedDocuments.add(q.title to attachedDocFile)
                    }
                }

                // RIGHT BLOCK RENDERING (Right-aligned values / multiselect options)

                // print "✓" instead of true, yes, ja, ok, completed,...
                val statusDisplay = if (answerValue.lowercase() in listOf(
                        "true",
                        "yes",
                        "ja",
                        "ok",
                        "completed"
                    )
                ) "✓" else answerValue


                if (hasValue && isRightAlignedType) {
                    val valX = startX + 280f
                    if (qType == "multiselect") {
                        val optionsSelected = getOrderedSelectedOptions(q.options, answerValue)
                        if (optionsSelected.isEmpty()) {
                            paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
                            paint.color = Color.BLACK
                            canvas.drawText(answerValue, valX, rightY, paint)
                            rightY += answerLineHeight
                        } else {
                            rightY += 10f
                            optionsSelected.forEachIndexed { optIndex, optVal ->
                                val optY = rightY + (optIndex * answerLineHeight)
                                val cleanedOpt = cleanOptionText(optVal)
                                val highlightColor = getComboboxHighlightColor(q.options, optVal)

                                paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
                                paint.color = Color.BLACK

                                if (highlightColor != HighlightColor.NONE) {
                                    val bgPaint = Paint().apply {
                                        color = when (highlightColor) {
                                            HighlightColor.GREEN -> "#D4EDDA".toColorInt()
                                            HighlightColor.YELLOW -> "#FFF3CD".toColorInt()
                                            HighlightColor.RED -> "#F8D7DA".toColorInt()
                                        }
                                        style = Paint.Style.FILL
                                    }
                                    val textWidth = paint.measureText(cleanedOpt)
                                    paint.textAlign = Paint.Align.RIGHT
                                    canvas.drawRect(
                                        endX - 12f - textWidth - 4f,
                                        optY - 11f,
                                        endX - 12f + 4f,
                                        optY + 4f,
                                        bgPaint
                                    )
                                    paint.textAlign = Paint.Align.LEFT

                                }

                                paint.textAlign = Paint.Align.RIGHT
                                canvas.drawText(cleanedOpt, endX - 12f, optY, paint)
                                paint.textAlign = Paint.Align.LEFT

                            }
                            rightY += optionsSelected.size * 16f
                        }
                    } else {
                        val cleanedVal = cleanOptionText(statusDisplay)
                        val highlightColor = getComboboxHighlightColor(q.options, answerValue)
                        //) else HighlightColor.NONE

                        paint.typeface = Typeface.create(
                            Typeface.DEFAULT,
                            if (hasTitle) Typeface.NORMAL else Typeface.BOLD
                        )
                        paint.color = Color.BLACK

                        if (highlightColor != HighlightColor.NONE) {
                            val bgPaint = Paint().apply {
                                color = when (highlightColor) {
                                    HighlightColor.GREEN -> "#D4EDDA".toColorInt()
                                    HighlightColor.YELLOW -> "#FFF3CD".toColorInt()
                                    HighlightColor.RED -> "#F8D7DA".toColorInt()
                                }
                                style = Paint.Style.FILL
                            }
                            val textWidth = paint.measureText(cleanedVal)
                            paint.textAlign = Paint.Align.RIGHT
                            canvas.drawRect(
                                endX - 12f - textWidth - 4f,
                                rightY + 10 - 11f,
                                endX - 12f + 4f,
                                rightY + 10 + 4f,
                                bgPaint
                            )
                            paint.textAlign = Paint.Align.LEFT

                        }

                        //canvas.drawText(cleanedVal, valX, rightY, paint)
                        paint.textAlign = Paint.Align.RIGHT
                        canvas.drawText(cleanedVal, endX - 12f, y + 10f, paint)
                        paint.textAlign = Paint.Align.LEFT
                        rightY += 16f
                    }
                }

                // print a line after position is printed
                y = maxOf(leftY, rightY) - 6f
                canvas.drawLine(startX, y, endX, y, dividerPaint)
                y += 6f
            }
        }
        //------------------------------------------------------------------

        //Print Date and Inspector Signature (Always included)
        if (true) {
            val signatureBlockHeight = 70f
            if (y + signatureBlockHeight > bottomLimit) {
                startNewPage()
            }
            y += 15f
            paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.NORMAL)
            paint.textAlign = Paint.Align.LEFT
            paint.color = Color.DKGRAY
            //----------------------------------------------
            //print Location and Date
            paint.textSize = 11f
            val footerX = 40f
            val formattedDisplayDate =
                DateUtil.formatDateForDisplay(submission.date, settings.preferredLanguage)

            val effectiveLocation = submission.location?.ifBlank { null }
                ?: settings.pdfDefaultLocation.ifBlank { null }
            val locationAndDateStr = if (effectiveLocation != null) {
                "$effectiveLocation, $formattedDisplayDate"
            } else {
                formattedDisplayDate
            }
            val locationAndDateLabel = if (effectiveLocation != null) {
                context.getString(R.string.location_date_label)
            } else {
                context.getString(R.string.date)
            }

            canvas.drawText(locationAndDateStr, footerX, y + 10f, paint)
            //print line
            canvas.drawLine(footerX, y + 16, footerX + 160f, y + 16, dividerPaint)
            //print label Location, Date
            paint.textSize = 8f
            canvas.drawText(locationAndDateLabel, footerX, y + 26f, paint)
            //----------------------------------------------
            //print Inspectors signature

            paint.textSize = 11f
            val inspX = footerX + 220f

            if (settings.signaturePath.isNotBlank() && submission.status.equals(
                    "SIGNED",
                    ignoreCase = true
                )
            ) {
                val sigFile = File(settings.signaturePath)
                if (sigFile.exists()) {
                    try {
                        val sigBitmap = BitmapFactory.decodeFile(sigFile.absolutePath)
                        if (sigBitmap != null) {
                            val sigWidth = 120f
                            val sigHeight =
                                (sigBitmap.height.toFloat() / sigBitmap.width.toFloat()) * sigWidth
                            val destRect = RectF(
                                inspX,
                                y + 16f - sigHeight - 4f,
                                inspX + sigWidth,
                                y + 16f - 4f
                            )
                            val bitmapPaint =
                                Paint().apply { isAntiAlias = true; isFilterBitmap = true }
                            canvas.drawBitmap(sigBitmap, null, destRect, bitmapPaint)
                            sigBitmap.recycle()
                        }
                    } catch (_: Exception) {
                    }
                }
            }

            //----------------------------------------------
            //print Inspectors name

            canvas.drawLine(inspX, y + 16, inspX + 160f, y + 16, dividerPaint)
            paint.textSize = 8f
            canvas.drawText(
                context.getString(R.string.inspector) + ": " + submission.inspector,
                inspX,
                y + 26f,
                paint
            )
            y += 40f

        }
        //----------------------------------------------
        // print Footer
        drawFooter()
        pdfDocument.finishPage(page)

        //----------------------------------------------
        // Append uploaded PDF documents as attachment pages
        attachedDocuments.forEach { (questionTitle, docFile) ->
            try {
                ParcelFileDescriptor.open(docFile, ParcelFileDescriptor.MODE_READ_ONLY).use { pfd ->
                    PdfRenderer(pfd).use { renderer ->
                        val totalDocPages = renderer.pageCount
                        for (docPageIdx in 0 until totalDocPages) {
                            renderer.openPage(docPageIdx).use { srcPage ->
                                pageNum++
                                pageInfo =
                                    PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNum)
                                        .create()
                                page = pdfDocument.startPage(pageInfo)
                                canvas = page.canvas

                                // Attachment Header Banner
                                paint.textAlign = Paint.Align.LEFT
                                paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
                                paint.textSize = 10f
                                paint.color = "#1F4E79".toColorInt()
                                val headerText = truncateText(
                                    paint,
                                    context.getString(
                                        R.string.pdf_attachment_page_header,
                                        questionTitle,
                                        docPageIdx + 1,
                                        totalDocPages
                                    ),
                                    endX - startX
                                )
                                canvas.drawText(headerText, startX, 38f, paint)
                                canvas.drawLine(startX, 46f, endX, 46f, dividerPaint)

                                // Render source PDF page onto white-backed bitmap
                                val availTop = 54f
                                val availBottom = 782f
                                val availWidth = endX - startX
                                val availHeight = availBottom - availTop

                                val srcW = srcPage.width.coerceAtLeast(1)
                                val srcH = srcPage.height.coerceAtLeast(1)
                                val fitScale =
                                    minOf(availWidth / srcW.toFloat(), availHeight / srcH.toFloat())
                                val drawWidth = srcW * fitScale
                                val drawHeight = srcH * fitScale
                                val drawLeft = startX + (availWidth - drawWidth) / 2f
                                val drawTop = availTop

                                // Render at ~2x PDF points (144 DPI), capped at 1600px on longest side
                                val maxRenderPx = 1600f
                                val renderScale =
                                    minOf(2f, maxRenderPx / maxOf(srcW, srcH).toFloat())
                                val bmpWidth = (srcW * renderScale).toInt().coerceAtLeast(1)
                                val bmpHeight = (srcH * renderScale).toInt().coerceAtLeast(1)
                                val renderedBitmap = createBitmap(bmpWidth, bmpHeight)
                                try {
                                    renderedBitmap.eraseColor(Color.WHITE)
                                    srcPage.render(
                                        renderedBitmap,
                                        null,
                                        null,
                                        PdfRenderer.Page.RENDER_MODE_FOR_PRINT
                                    )
                                    val bitmapPaint = Paint().apply {
                                        isAntiAlias = true
                                        isFilterBitmap = true
                                    }
                                    val destRect = RectF(
                                        drawLeft,
                                        drawTop,
                                        drawLeft + drawWidth,
                                        drawTop + drawHeight
                                    )
                                    canvas.drawBitmap(renderedBitmap, null, destRect, bitmapPaint)
                                } finally {
                                    renderedBitmap.recycle()
                                }

                                drawFooter()
                                pdfDocument.finishPage(page)
                            }
                        }
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        return pdfDocument
    }

    fun getSubmissionPdfFile(context: Context, submissionId: String): File? {
        val fileName = "Submission_${submissionId}_Report.pdf"
        AppStorageManager.materializeToCacheFile(
            context,
            AppStorageManager.SUBFOLDER_PDF,
            fileName,
        )?.let { return it }

        val dir = SqlExporter.getPdfDir(context)
        val file = File(dir, fileName)
        if (file.exists() && file.length() > 0) {
            return file
        }
        val rootDir = File(
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS),
            "pobvolMyChecks/pdf"
        )
        val rootFile = File(rootDir, fileName)
        if (rootFile.exists() && rootFile.length() > 0) {
            return rootFile
        }
        return null
    }

    fun doesSubmissionPdfExist(context: Context, submissionId: String): Boolean {
        return getSubmissionPdfFile(context, submissionId) != null
    }

    fun openExistingSubmissionPdf(context: Context, submissionId: String): Boolean {
        val existingFile = getSubmissionPdfFile(context, submissionId) ?: return false
        val cacheFile = File(context.cacheDir, existingFile.name)
        try {
            existingFile.copyTo(cacheFile, overwrite = true)
        } catch (_: Exception) {
        }

        val authority = "${context.packageName}.fileprovider"
        val contentUri = FileProvider.getUriForFile(context, authority, cacheFile)

        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(contentUri, "application/pdf")
            clipData = ClipData.newUri(context.contentResolver, "PDF Report", contentUri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }

        try {
            context.startActivity(intent)
            return true
        } catch (_: Exception) {
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "application/pdf"
                putExtra(Intent.EXTRA_STREAM, contentUri)
                clipData = ClipData.newUri(context.contentResolver, "PDF Report", contentUri)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            val chooser = Intent.createChooser(shareIntent, "Share Inspection PDF Report")
            chooser.clipData = ClipData.newUri(context.contentResolver, "PDF Report", contentUri)
            chooser.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(chooser)
            return true
        }
    }

    fun generateAndOpenSubmissionPdf(
        context: Context,
        submission: ChecklistSubmissionEntity,
        checklist: ChecklistEntity?,
        questions: List<ChecklistQuestionEntity>,
        answers: List<ChecklistAnswerEntity>,
        settings: UserSettings = UserSettings(),
    ) {
        val pdfFileName = "Submission_${submission.id}_Report.pdf"

        // 1. Ensure copy is saved in /download/pobvolMyChecks/<deviceid>/pdf
        savePdfToMyChecks(context, submission, checklist, questions, answers, settings)

        // 2. Generate/render into context.cacheDir so external PDF viewer apps can read it via FileProvider without URI permission crashes
        val pdfFile = File(context.cacheDir, pdfFileName)
        val pdfDocument = createSubmissionPdfDocument(
            context,
            submission,
            checklist,
            questions,
            answers,
            settings
        )
        try {
            val fos = FileOutputStream(pdfFile)
            pdfDocument.writeTo(fos)
            fos.close()
        } catch (e: Exception) {
            e.printStackTrace()
        } finally {
            pdfDocument.close()
        }

        val authority = "${context.packageName}.fileprovider"
        val contentUri = FileProvider.getUriForFile(context, authority, pdfFile)

        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(contentUri, "application/pdf")
            clipData = ClipData.newUri(context.contentResolver, "PDF Report", contentUri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }

        try {
            context.startActivity(intent)
        } catch (_: Exception) {
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "application/pdf"
                putExtra(Intent.EXTRA_STREAM, contentUri)
                clipData = ClipData.newUri(context.contentResolver, "PDF Report", contentUri)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            val chooser = Intent.createChooser(shareIntent, "Share Inspection PDF Report")
            chooser.clipData = ClipData.newUri(context.contentResolver, "PDF Report", contentUri)
            chooser.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(chooser)
        }
    }

    fun savePdfToMyChecks(
        context: Context,
        submission: ChecklistSubmissionEntity,
        checklist: ChecklistEntity?,
        questions: List<ChecklistQuestionEntity>,
        answers: List<ChecklistAnswerEntity>,
        settings: UserSettings = UserSettings(),
    ) {
        val pdfDocument = createSubmissionPdfDocument(
            context,
            submission,
            checklist,
            questions,
            answers,
            settings
        )
        val fileName = "Submission_${submission.id}_Report.pdf"
        val duplicatePrefix = "Submission_${submission.id}_Report ("
        val subFolderPath = "pobvolMyChecks/pdf"

        try {
            val baos = java.io.ByteArrayOutputStream()
            pdfDocument.writeTo(baos)
            val pdfBytes = baos.toByteArray()

            // 1. Prefer confirmed SAF folder (full overwrite-in-place & duplicate cleanup)
            val safUri = AppStorageManager.writeFile(
                context = context,
                subFolder = AppStorageManager.SUBFOLDER_PDF,
                fileName = fileName,
                mimeType = "application/pdf",
                bytes = pdfBytes,
                cleanDuplicatePredicate = { name ->
                    name.startsWith(duplicatePrefix, ignoreCase = true) &&
                            name.endsWith(".pdf", ignoreCase = true)
                },
            )

            if (safUri == null) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    val resolver = context.contentResolver
                    val relativePath = "${Environment.DIRECTORY_DOWNLOADS}/$subFolderPath"

                    val projection = arrayOf(
                        MediaStore.MediaColumns._ID,
                        MediaStore.MediaColumns.DISPLAY_NAME,
                    )
                    val selection =
                        "(${MediaStore.MediaColumns.DISPLAY_NAME} = ? OR ${MediaStore.MediaColumns.DISPLAY_NAME} LIKE ?) AND ${MediaStore.MediaColumns.RELATIVE_PATH} LIKE ?"
                    val selectionArgs = arrayOf(fileName, "$duplicatePrefix%.pdf", "$relativePath%")

                    var existingExactUri: Uri? = null
                    resolver.query(
                        MediaStore.Downloads.EXTERNAL_CONTENT_URI,
                        projection,
                        selection,
                        selectionArgs,
                        null
                    )?.use { queryCursor ->
                        val idCol = queryCursor.getColumnIndexOrThrow(MediaStore.MediaColumns._ID)
                        val nameCol =
                            queryCursor.getColumnIndexOrThrow(MediaStore.MediaColumns.DISPLAY_NAME)
                        while (queryCursor.moveToNext()) {
                            val id = queryCursor.getLong(idCol)
                            val name = queryCursor.getString(nameCol)
                            val rowUri = ContentUris.withAppendedId(
                                MediaStore.Downloads.EXTERNAL_CONTENT_URI,
                                id
                            )
                            if (name.equals(
                                    fileName,
                                    ignoreCase = true
                                ) && existingExactUri == null
                            ) {
                                existingExactUri = rowUri
                            } else {
                                try {
                                    resolver.delete(rowUri, null, null)
                                } catch (_: Exception) {
                                }
                            }
                        }
                    }

                    val overwrittenInPlace = existingExactUri?.let { uri ->
                        try {
                            resolver.openOutputStream(uri, "wt")?.use { fos ->
                                fos.write(pdfBytes)
                                fos.flush()
                                true
                            } ?: false
                        } catch (_: Exception) {
                            try {
                                resolver.delete(uri, null, null)
                            } catch (_: Exception) {
                            }
                            false
                        }
                    } ?: false

                    if (!overwrittenInPlace) {
                        val contentValues = ContentValues().apply {
                            put(MediaStore.MediaColumns.DISPLAY_NAME, fileName)
                            put(MediaStore.MediaColumns.MIME_TYPE, "application/pdf")
                            put(MediaStore.MediaColumns.RELATIVE_PATH, relativePath)
                        }
                        val uri =
                            resolver.insert(
                                MediaStore.Downloads.EXTERNAL_CONTENT_URI,
                                contentValues
                            )
                        if (uri != null) {
                            resolver.openOutputStream(uri)?.use { fos ->
                                fos.write(pdfBytes)
                            }
                        }
                    }
                } else {
                    val dir = SqlExporter.getPdfDir(context)
                    if (!dir.exists()) dir.mkdirs()
                    val file = File(dir, fileName)
                    file.writeBytes(pdfBytes)
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        pdfDocument.close()
    }

    internal fun savePdfBytesToMyChecks(
        context: Context,
        fileName: String,
        pdfBytes: ByteArray,
    ): Boolean {
        val safUri = AppStorageManager.writeFile(
            context = context,
            subFolder = AppStorageManager.SUBFOLDER_PDF,
            fileName = fileName,
            mimeType = "application/pdf",
            bytes = pdfBytes,
        )
        return safUri != null || try {
            val dir = SqlExporter.getPdfDir(context)
            if (!dir.exists()) dir.mkdirs()
            val file = File(dir, fileName)
            file.writeBytes(pdfBytes)
            true
        } catch (_: Exception) {
            false
        }
    }

    internal fun openPdfCacheFile(
        context: Context,
        cacheFile: File,
        shareTitle: String = "Share Inspection PDF Report",
    ): Boolean {
        if (!cacheFile.exists() || cacheFile.length() <= 0) return false

        val authority = "${context.packageName}.fileprovider"
        val contentUri = FileProvider.getUriForFile(context, authority, cacheFile)

        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(contentUri, "application/pdf")
            clipData = ClipData.newUri(context.contentResolver, "PDF Report", contentUri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }

        try {
            context.startActivity(intent)
            return true
        } catch (_: Exception) {
            try {
                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "application/pdf"
                    putExtra(Intent.EXTRA_STREAM, contentUri)
                    clipData = ClipData.newUri(context.contentResolver, "PDF Report", contentUri)
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                val chooser = Intent.createChooser(shareIntent, shareTitle)
                chooser.clipData =
                    ClipData.newUri(context.contentResolver, "PDF Report", contentUri)
                chooser.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(chooser)
                return true
            } catch (_: Exception) {
                return false
            }
        }
    }

    fun getExistingPdfSubmissionIds(
        context: Context,
        submissionIds: Collection<String>,
    ): Set<String> {
        val found = mutableSetOf<String>()
        val safFileNames =
            AppStorageManager.listFileNamesInSubfolder(context, AppStorageManager.SUBFOLDER_PDF)
        if (safFileNames != null) {
            submissionIds.forEach { id ->
                if ("Submission_${id}_Report.pdf" in safFileNames) {
                    found.add(id)
                }
            }
        }

        val dir = SqlExporter.getPdfDir(context)
        if (dir.exists() && dir.isDirectory) {
            submissionIds.forEach { id ->
                if (id !in found) {
                    val file = File(dir, "Submission_${id}_Report.pdf")
                    if (file.exists() && file.length() > 0) {
                        found.add(id)
                    }
                }
            }
        }
        return found
    }
}
