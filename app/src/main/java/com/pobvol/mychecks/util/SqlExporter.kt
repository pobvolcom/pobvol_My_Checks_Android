/*
 *  Copyright © Volker Pobloth, pobvol Software Services. Developed with Google Android Studio and Gemini
 */

package com.pobvol.mychecks.util

import android.content.ClipData
import android.content.Context
import android.content.Intent
import android.media.MediaScannerConnection
import android.net.Uri
import android.os.Environment
import androidx.core.content.FileProvider
import com.pobvol.mychecks.data.local.AppDatabase
import com.pobvol.mychecks.data.local.ChecklistAnswerEntity
import com.pobvol.mychecks.data.local.ChecklistEntity
import com.pobvol.mychecks.data.local.ChecklistQuestionEntity
import com.pobvol.mychecks.data.local.ChecklistSubmissionEntity
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import java.io.File
import java.io.InputStream
import java.security.MessageDigest
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class DatabaseValidationResult(
    val isValid: Boolean,
    val reason: String? = null,
)

object SqlExporter {

    private val SQLITE_MAGIC_HEADER = "SQLite format 3\u0000".toByteArray(Charsets.US_ASCII)
    private const val SQLITE_MIN_HEADER_BYTES = 100
    internal val REQUIRED_CORE_TABLES = setOf(
        "checklists",
        "checklist_questions",
        "checklist_submissions",
        "checklist_answers",
    )
    internal val FORBIDDEN_SCHEMA_TYPES = setOf("trigger", "view")

    fun getDeviceFolder(context: Context): String {
        val deviceId = try {
            val db = AppDatabase.getDatabase(context)
            runBlocking {
                db.deviceDao().getDeviceId().first().firstOrNull()?.id ?: "device_default"
            }
        } catch (_: Exception) {
            "device_default"
        }
        return "pobvolMyChecks/$deviceId"
    }

    fun getPdfRootDir(context: Context): File {
        val dir = File(
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS),
            "pobvolMyChecks"
        )
        if (!dir.exists()) dir.mkdirs()
        return dir
    }

    fun getDeviceRootDir(context: Context): File {
        val dir = File(
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS),
            getDeviceFolder(context)
        )
        if (!dir.exists()) dir.mkdirs()
        return dir
    }

    fun getSqlDir(context: Context): File {
        val dir = File(
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS),
            "pobvolMyChecks/sql"
        )
        if (!dir.exists()) dir.mkdirs()
        return dir
    }

    fun getPdfDir(context: Context): File {
        val dir = File(
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS),
            "pobvolMyChecks/pdf"
        )
        if (!dir.exists()) dir.mkdirs()
        return dir
    }

    fun getPicturesDir(context: Context): File {
        val dir = File(
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS),
            "pobvolMyChecks/pictures"
        )
        if (!dir.exists()) dir.mkdirs()
        return dir
    }

    fun getDocumentsDir(context: Context): File {
        val dir = File(
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS),
            "pobvolMyChecks/documents"
        )
        if (!dir.exists()) dir.mkdirs()
        return dir
    }

    fun getDbBackupDir(context: Context): File {
        val dir = File(
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS),
            "pobvolMyChecks/dbbackup"
        )
        if (!dir.exists()) dir.mkdirs()
        return dir
    }

    fun writeSqlFileToStorage(
        context: Context,
        fileName: String,
        fileBytes: ByteArray,
        subFolder: String = "pobvolMyChecks/sql"
    ) {
        val baseName = fileName.removeSuffix(".sql").removeSuffix(".sha256")
        val safSubFolder =
            subFolder.substringAfterLast('/').ifBlank { AppStorageManager.SUBFOLDER_SQL }
        val safUri = AppStorageManager.writeFile(
            context = context,
            subFolder = safSubFolder,
            fileName = fileName,
            mimeType = "application/octet-stream",
            bytes = fileBytes,
            cleanDuplicatePredicate = { name ->
                name.startsWith(baseName) && (name.endsWith(".txt") || name.contains("("))
            },
        )
        if (safUri != null) return

        val dir = File(
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS),
            subFolder
        )
        if (!dir.exists()) dir.mkdirs()

        val targetFile = File(dir, fileName)
        if (targetFile.exists()) {
            try {
                targetFile.delete()
            } catch (_: Exception) {
            }
        }

        dir.listFiles()?.forEach { f ->
            if (f.name.startsWith(baseName) && (f.name.endsWith(".txt") || f.name.contains("("))) {
                try {
                    f.delete()
                } catch (_: Exception) {
                }
            }
        }

        try {
            targetFile.writeBytes(fileBytes)
            MediaScannerConnection.scanFile(
                context,
                arrayOf(targetFile.absolutePath),
                null,
                null
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun createSha256ChecksumFile(
        context: Context,
        targetFileName: String,
        fileBytes: ByteArray,
        targetDir: File = getSqlDir(context)
    ) {
        try {
            val digest = MessageDigest.getInstance("SHA-256")
            val hashBytes = digest.digest(fileBytes)
            val hexString = hashBytes.joinToString("") { "%02x".format(it) }
            val checksumContent = "$hexString  $targetFileName\n"
            val checksumFileName = "$targetFileName.sha256"

            writeSqlFileToStorage(
                context,
                checksumFileName,
                checksumContent.toByteArray(),
                "pobvolMyChecks/sql"
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun exportSubmissionAsSql(
        context: Context,
        submission: ChecklistSubmissionEntity,
        checklist: ChecklistEntity?,
        questions: List<ChecklistQuestionEntity>,
        answers: List<ChecklistAnswerEntity>,
    ) {
        val submissionAnswers = answers.filter { it.submissionid == submission.id }
        val sqlBuilder =
            buildSqlString(context, submission, checklist, questions, submissionAnswers)
        val safeSubmissionId = sanitizeFileNameSegment(submission.id)
        val fileName = "Submission_${safeSubmissionId}_Export.sql"
        var fileUri: Uri?

        try {
            val sqlBytes = sqlBuilder.toString().toByteArray()
            writeSqlFileToStorage(context, fileName, sqlBytes, "pobvolMyChecks/sql")
            createSha256ChecksumFile(context, fileName, sqlBytes)

            val file = AppStorageManager.materializeToCacheFile(
                context,
                AppStorageManager.SUBFOLDER_SQL,
                fileName,
            ) ?: File(getSqlDir(context), fileName)
            val authority = "${context.packageName}.fileprovider"
            fileUri = FileProvider.getUriForFile(context, authority, file)

            if (fileUri != null) {
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_STREAM, fileUri)
                    clipData = ClipData.newUri(context.contentResolver, "SQL Export", fileUri)
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                val chooser = Intent.createChooser(intent, "Send SQL Export File")
                chooser.clipData = ClipData.newUri(context.contentResolver, "SQL Export", fileUri)
                chooser.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(chooser)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun saveSqlToMyChecks(
        context: Context,
        submission: ChecklistSubmissionEntity,
        checklist: ChecklistEntity?,
        questions: List<ChecklistQuestionEntity>,
        answers: List<ChecklistAnswerEntity>,
    ) {
        val submissionAnswers = answers.filter { it.submissionid == submission.id }
        val sqlBuilder =
            buildSqlString(context, submission, checklist, questions, submissionAnswers)
        val safeSubmissionId = sanitizeFileNameSegment(submission.id)
        val fileName = "Submission_${safeSubmissionId}_Export.sql"

        try {
            val sqlBytes = sqlBuilder.toString().toByteArray()
            writeSqlFileToStorage(context, fileName, sqlBytes, "pobvolMyChecks/sql")
            createSha256ChecksumFile(context, fileName, sqlBytes)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun buildSqlString(
        context: Context,
        submission: ChecklistSubmissionEntity,
        checklist: ChecklistEntity?,
        questions: List<ChecklistQuestionEntity>,
        submissionAnswers: List<ChecklistAnswerEntity>,
    ): StringBuilder {
        return buildSqlContent(
            submission = submission,
            checklist = checklist,
            questions = questions,
            submissionAnswers = submissionAnswers,
            generatedAt = Date(),
        )
    }

    internal fun buildSqlContent(
        submission: ChecklistSubmissionEntity,
        checklist: ChecklistEntity?,
        questions: List<ChecklistQuestionEntity>,
        submissionAnswers: List<ChecklistAnswerEntity>,
        generatedAt: Date = Date(),
    ): StringBuilder {
        return StringBuilder().apply {
            append("-- pobvol Open Checklists SQL Export\n")
            append("-- Submission ID: ${sanitizeSqlComment(submission.id)}\n")
            append("-- Generated at: ${sanitizeSqlComment(generatedAt.toString())}\n\n")

            if (checklist != null) {
                append("INSERT OR REPLACE INTO `checklists` (`id`, `title`, `language`, `description`, `category`, `icon`, `timestamp`) VALUES (\n")
                append(
                    "  '${escapeSql(checklist.id)}', '${escapeSql(checklist.title)}', '${escapeSql(checklist.language)}', '${
                        escapeSql(
                            checklist.description
                        )
                    }', '${escapeSql(checklist.category)}', '${escapeSql(checklist.icon ?: "")}', ${checklist.timestamp}\n);\n\n"
                )
            }

            if (questions.isNotEmpty()) {
                append("-- Questions\n")
                questions.forEach { q ->
                    val posSql = q.pos?.let { "'${escapeSql(it)}'" } ?: "NULL"
                    // minValue, not min_value
                    append("INSERT OR REPLACE INTO `checklist_questions` (`id`, `checklistid`, `sortno`, `pos`, `title`, `description`, `type`, `options`, `required`, `minValue`, `maxValue`, `displayInOverview`, `showInCharts`, `sortInOverview`, `timestamp`) VALUES (\n")
                    append(
                        "  '${escapeSql(q.id)}', '${escapeSql(q.checklistid)}', ${q.sortno}, $posSql, '${escapeSql(q.title)}', '${escapeSql(q.description ?: "")}', '${
                            escapeSql(
                                q.type
                            )
                        }', '${escapeSql(q.options ?: "")}', ${if (q.required) 1 else 0}, ${formatSqlReal(q.minValue)}, ${formatSqlReal(q.maxValue)}, '${
                            escapeSql(
                                q.displayInOverview
                            )
                        }', ${if (q.showInCharts) 1 else 0}, '${escapeSql(q.sortInOverview)}', ${q.timestamp}\n);\n"
                    )
                }
                append("\n")
            }

            append("-- Submission\n")
            val locationSql = submission.location?.let { "'${escapeSql(it)}'" } ?: "NULL"
            append("INSERT OR REPLACE INTO `checklist_submissions` (`id`, `checklistid`, `status`, `inspector`, `location`, `notes`, `date`, `timestamp`) VALUES (\n")
            append(
                "  '${escapeSql(submission.id)}', '${escapeSql(submission.checklistid)}', '${escapeSql(submission.status)}', '${
                    escapeSql(
                        submission.inspector ?: ""
                    )
                }', $locationSql, '${escapeSql(submission.notes ?: "")}', '${
                    escapeSql(
                        DateUtil.toIsoDate(
                            submission.date,
                            "en"
                        )
                    )
                }', ${submission.timestamp}\n);\n\n"
            )

            if (submissionAnswers.isNotEmpty()) {
                append("-- Answers\n")
                submissionAnswers.forEach { a ->
                    append("INSERT OR REPLACE INTO `checklist_answers` (`id`, `submissionid`, `questionid`, `value`, `notes`, `imagePath`, `pictureSize`, `documentPath`, `timestamp`) VALUES (\n")
                    append(
                        "  '${escapeSql(a.id)}', '${escapeSql(a.submissionid)}', '${escapeSql(a.questionid)}', '${escapeSql(a.value)}', '${
                            escapeSql(
                                a.notes ?: ""
                            )
                        }', '${escapeSql(a.imagePath ?: "")}', '${escapeSql(a.pictureSize)}', '${
                            escapeSql(
                                a.documentPath ?: ""
                            )
                        }', ${a.timestamp}\n);\n"
                    )
                }
            }
        }
    }

    fun savePictureToMyChecks(
        context: Context,
        submissionId: String,
        answerId: String,
        sourceUri: Uri
    ): String? {
        val safeSubmissionId = sanitizeFileNameSegment(submissionId)
        val safeAnswerId = sanitizeFileNameSegment(answerId)
        val fileName = "Submission_${safeSubmissionId}_Answer_${safeAnswerId}_Picture.jpg"
        try {
            val picBytes =
                context.contentResolver.openInputStream(sourceUri)?.use { it.readBytes() }
                    ?: return null

            val safPicUri = AppStorageManager.writeFile(
                context = context,
                subFolder = AppStorageManager.SUBFOLDER_PICTURES,
                fileName = fileName,
                mimeType = "image/jpeg",
                bytes = picBytes,
            )
            val safSqlUri = AppStorageManager.writeFile(
                context = context,
                subFolder = AppStorageManager.SUBFOLDER_SQL,
                fileName = fileName,
                mimeType = "image/jpeg",
                bytes = picBytes,
            )
            if (safPicUri != null || safSqlUri != null) {
                return fileName
            }

            // 1. Save primary copy in /download/pobvolMyChecks/pictures
            val picturesDir = getPicturesDir(context)
            val primaryFile = File(picturesDir, fileName)
            primaryFile.writeBytes(picBytes)

            // 2. Save export copy in /download/pobvolMyChecks/sql for data exchange
            val sqlDir = getSqlDir(context)
            val targetFile = File(sqlDir, fileName)
            targetFile.writeBytes(picBytes)

            return fileName
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return null
    }

    fun saveDocumentToMyChecks(
        context: Context,
        submissionId: String,
        answerId: String,
        sourceUri: Uri
    ): String? {
        val safeSubmissionId = sanitizeFileNameSegment(submissionId)
        val safeAnswerId = sanitizeFileNameSegment(answerId)
        val fileName = "Submission_${safeSubmissionId}_Answer_${safeAnswerId}_Document.pdf"
        try {
            val docBytes =
                context.contentResolver.openInputStream(sourceUri)?.use { it.readBytes() }
                    ?: return null
            if (docBytes.isEmpty()) return null

            val safDocUri = AppStorageManager.writeFile(
                context = context,
                subFolder = AppStorageManager.SUBFOLDER_DOCUMENTS,
                fileName = fileName,
                mimeType = "application/pdf",
                bytes = docBytes,
            )
            val safSqlUri = AppStorageManager.writeFile(
                context = context,
                subFolder = AppStorageManager.SUBFOLDER_SQL,
                fileName = fileName,
                mimeType = "application/pdf",
                bytes = docBytes,
            )
            if (safDocUri != null || safSqlUri != null) {
                return fileName
            }

            // 1. Save primary copy in /download/pobvolMyChecks/documents
            val documentsDir = getDocumentsDir(context)
            val primaryFile = File(documentsDir, fileName)
            primaryFile.writeBytes(docBytes)

            // 2. Save export copy in /download/pobvolMyChecks/sql for data exchange
            val sqlDir = getSqlDir(context)
            val targetFile = File(sqlDir, fileName)
            targetFile.writeBytes(docBytes)

            return fileName
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return null
    }

    fun exportDatabaseCopy(context: Context): Boolean {
        try {
            // Flush SQLite WAL checkpoint before copying db bytes
            try {
                val db = AppDatabase.getDatabase(context).openHelper.writableDatabase
                val cursor = db.query("PRAGMA wal_checkpoint(FULL)")
                cursor.moveToFirst()
                cursor.close()
            } catch (e: Exception) {
                e.printStackTrace()
            }

            val dbFile = context.getDatabasePath("mychecksdb.sqlite3")
            if (!dbFile.exists()) return false

            val timeStamp =
                SimpleDateFormat("yyyy-MM-dd-HHmmss", Locale.getDefault()).format(Date())
            val fileName = "$timeStamp-mychecks-dbbackup.sqlite3"
            val dbBytes = dbFile.readBytes()

            val safBackupUri = AppStorageManager.writeFile(
                context = context,
                subFolder = AppStorageManager.SUBFOLDER_DB_BACKUP,
                fileName = fileName,
                mimeType = "application/octet-stream",
                bytes = dbBytes,
            )
            if (safBackupUri != null) return true

            val backupDir = getDbBackupDir(context)
            val targetFile = File(backupDir, fileName)
            targetFile.writeBytes(dbBytes)
            return true
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return false
    }

    fun importDatabase(context: Context): Boolean {
        try {
            val backupFiles = mutableListOf<File>()

            AppStorageManager.findLatestBackupToCache(context)?.let { backupFiles.add(it) }

            val dbBackupDir = getDbBackupDir(context)
            if (dbBackupDir.exists()) {
                dbBackupDir.listFiles { _, name -> name.endsWith(".sqlite3") }?.let {
                    backupFiles.addAll(it)
                }
            }

            val downloadsDir =
                Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
            val pobvolDir = File(downloadsDir, "pobvolMyChecks")
            if (pobvolDir.exists()) {
                pobvolDir.walkTopDown().forEach { file ->
                    if (file.isFile && file.name.endsWith(".sqlite3")) {
                        backupFiles.add(file)
                    }
                }
            }
            val oldDir = File(downloadsDir, "MyChecks")
            if (oldDir.exists()) {
                oldDir.listFiles { _, name -> name.endsWith(".sqlite3") }?.let {
                    backupFiles.addAll(it)
                }
            }

            val latestBackup = backupFiles.maxByOrNull { it.lastModified() } ?: return false
            return latestBackup.inputStream().use { input ->
                importDatabaseFromStream(context, input)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return false
    }

    /**
     * Stages an untrusted SQLite database stream into a temporary file, validates its SQLite
     * header, integrity, and schema (rejecting any embedded triggers or views and verifying
     * required core tables), patches legacy schemas on the staged copy, and only then replaces
     * the live database. If validation fails, the existing live database remains untouched.
     */
    fun importDatabaseFromStream(context: Context, inputStream: InputStream): Boolean {
        val stagingFile = File(
            context.cacheDir,
            "mychecks_import_staging_${System.currentTimeMillis()}.sqlite3",
        )
        try {
            stagingFile.outputStream().use { output ->
                inputStream.copyTo(output)
            }

            val validation = validateStagedDatabase(stagingFile)
            if (!validation.isValid) {
                android.util.Log.w(
                    "SqlExporter",
                    "Rejected database import: ${validation.reason}",
                )
                return false
            }

            patchImportedDatabase(stagingFile)

            // Re-verify integrity & schema safety after patching before touching the live DB
            val postPatchValidation = validateStagedDatabase(stagingFile)
            if (!postPatchValidation.isValid) {
                android.util.Log.w(
                    "SqlExporter",
                    "Rejected database import after patch: ${postPatchValidation.reason}",
                )
                return false
            }

            val dbFile = context.getDatabasePath("mychecksdb.sqlite3")
            dbFile.parentFile?.mkdirs()

            // Close Room database connections and reset instance only after validation passed
            AppDatabase.resetDatabaseInstance()

            val walFile = context.getDatabasePath("mychecksdb.sqlite3-wal")
            if (walFile.exists()) walFile.delete()
            val shmFile = context.getDatabasePath("mychecksdb.sqlite3-shm")
            if (shmFile.exists()) shmFile.delete()

            stagingFile.inputStream().use { input ->
                dbFile.outputStream().use { output ->
                    input.copyTo(output)
                }
            }
            return true
        } catch (e: Exception) {
            e.printStackTrace()
            return false
        } finally {
            stagingFile.delete()
            File("${stagingFile.absolutePath}-wal").delete()
            File("${stagingFile.absolutePath}-shm").delete()
            File("${stagingFile.absolutePath}-journal").delete()
        }
    }

    internal fun hasValidSqliteHeader(file: File): Boolean {
        if (!file.exists() || !file.isFile || file.length() < SQLITE_MIN_HEADER_BYTES) {
            return false
        }
        return try {
            val header = ByteArray(SQLITE_MAGIC_HEADER.size)
            val read = file.inputStream().use { it.read(header) }
            read == SQLITE_MAGIC_HEADER.size && header.contentEquals(SQLITE_MAGIC_HEADER)
        } catch (_: Exception) {
            false
        }
    }

    internal fun validateSchemaEntries(entries: List<Pair<String, String>>): DatabaseValidationResult {
        val tableNames = mutableSetOf<String>()
        for (entry in entries) {
            val type = entry.first.trim().lowercase(Locale.ROOT)
            val name = entry.second.trim().lowercase(Locale.ROOT)
            if (name.startsWith("sqlite_")) continue
            if (type in FORBIDDEN_SCHEMA_TYPES) {
                return DatabaseValidationResult(
                    isValid = false,
                    reason = "Database contains disallowed SQLite $type '$name'",
                )
            }
            if (type == "table") {
                tableNames.add(name)
            }
        }
        val missingTables = REQUIRED_CORE_TABLES - tableNames
        if (missingTables.isNotEmpty()) {
            return DatabaseValidationResult(
                isValid = false,
                reason = "Missing required tables: ${missingTables.sorted().joinToString(", ")}",
            )
        }
        return DatabaseValidationResult(isValid = true)
    }

    private fun validateStagedDatabase(dbFile: File): DatabaseValidationResult {
        if (!hasValidSqliteHeader(dbFile)) {
            return DatabaseValidationResult(
                isValid = false,
                reason = "File does not have a valid SQLite 3 header",
            )
        }
        var db: android.database.sqlite.SQLiteDatabase? = null
        return try {
            db = android.database.sqlite.SQLiteDatabase.openDatabase(
                dbFile.absolutePath,
                null,
                android.database.sqlite.SQLiteDatabase.OPEN_READONLY,
            )

            val checkResult = db.rawQuery("PRAGMA quick_check", null).use { cursor ->
                if (cursor.moveToFirst()) cursor.getString(0) else null
            }
            if (!"ok".equals(checkResult, ignoreCase = true)) {
                return DatabaseValidationResult(
                    isValid = false,
                    reason = "SQLite integrity check failed: $checkResult",
                )
            }

            val schemaEntries = mutableListOf<Pair<String, String>>()
            db.rawQuery(
                "SELECT type, name FROM sqlite_master WHERE type IS NOT NULL AND name IS NOT NULL",
                null,
            ).use { cursor ->
                while (cursor.moveToNext()) {
                    schemaEntries.add(cursor.getString(0) to cursor.getString(1))
                }
            }
            validateSchemaEntries(schemaEntries)
        } catch (e: Exception) {
            DatabaseValidationResult(
                isValid = false,
                reason = "Failed to open or validate SQLite file: ${e.message}",
            )
        } finally {
            try {
                db?.close()
            } catch (_: Exception) {
            }
        }
    }

    fun patchImportedDatabase(dbFile: File) {
        if (!dbFile.exists() || dbFile.length() == 0L) return
        try {
            val db = android.database.sqlite.SQLiteDatabase.openDatabase(
                dbFile.absolutePath,
                null,
                android.database.sqlite.SQLiteDatabase.OPEN_READWRITE
            )
            val currentVersion = try {
                db.rawQuery("PRAGMA user_version", null).use { cursor ->
                    if (cursor.moveToFirst()) cursor.getInt(0) else 0
                }
            } catch (_: Exception) {
                0
            }
            if (currentVersion >= 15) {
                db.close()
                return
            }
            try {
                db.execSQL("PRAGMA foreign_keys = OFF")
            } catch (_: Exception) {
            }
            try {
                db.execSQL("ALTER TABLE categories ADD COLUMN icon TEXT DEFAULT NULL")
            } catch (_: Exception) {
            }
            try {
                db.execSQL("ALTER TABLE categories ADD COLUMN color TEXT DEFAULT NULL")
            } catch (_: Exception) {
            }
            try {
                val existingCols = mutableSetOf<String>()
                db.rawQuery("PRAGMA table_info(checklist_questions)", null).use { cursor ->
                    val nameCol = cursor.getColumnIndex("name")
                    while (cursor.moveToNext()) {
                        if (nameCol >= 0) existingCols.add(cursor.getString(nameCol))
                    }
                }
                if (existingCols.isNotEmpty()) {
                    val posExpr = if ("pos" in existingCols) {
                        "COALESCE(NULLIF(pos, ''), CAST(sortno AS TEXT))"
                    } else {
                        "CAST(sortno AS TEXT)"
                    }
                    val displayExpr = if ("displayInOverview" in existingCols) {
                        """
                        CASE
                            WHEN UPPER(CAST(displayInOverview AS TEXT)) IN ('1', 'YES', 'TITLE_VALUE') THEN 'TITLE_VALUE'
                            WHEN UPPER(CAST(displayInOverview AS TEXT)) IN ('VALUE', 'VALUE_ONLY') THEN 'VALUE'
                            WHEN UPPER(CAST(displayInOverview AS TEXT)) = 'NEWLINE_TITLE_VALUE' THEN 'NEWLINE_TITLE_VALUE'
                            WHEN UPPER(CAST(displayInOverview AS TEXT)) = 'NEWLINE_VALUE' THEN 'NEWLINE_VALUE'
                            ELSE 'NO'
                        END
                        """.trimIndent()
                    } else {
                        "'NO'"
                    }
                    val showInChartsExpr = if ("showInCharts" in existingCols) {
                        "COALESCE(showInCharts, 1)"
                    } else {
                        "1"
                    }
                    val sortInOverviewExpr = if ("sortInOverview" in existingCols) {
                        """
                        CASE
                            WHEN UPPER(CAST(sortInOverview AS TEXT)) IN ('ASC', 'DESC') THEN UPPER(CAST(sortInOverview AS TEXT))
                            ELSE 'NONE'
                        END
                        """.trimIndent()
                    } else {
                        "'NONE'"
                    }
                    db.execSQL("DROP TABLE IF EXISTS `checklist_questions_new`")
                    db.execSQL(
                        """
                        CREATE TABLE `checklist_questions_new` (
                            `id` TEXT NOT NULL,
                            `checklistid` TEXT NOT NULL,
                            `sortno` INTEGER NOT NULL,
                            `pos` TEXT,
                            `title` TEXT NOT NULL,
                            `description` TEXT,
                            `type` TEXT NOT NULL,
                            `options` TEXT,
                            `required` INTEGER NOT NULL,
                            `minValue` REAL,
                            `maxValue` REAL,
                            `displayInOverview` TEXT NOT NULL,
                            `showInCharts` INTEGER NOT NULL,
                            `sortInOverview` TEXT NOT NULL,
                            `timestamp` INTEGER NOT NULL,
                            PRIMARY KEY(`id`),
                            FOREIGN KEY(`checklistid`) REFERENCES `checklists`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE
                        )
                        """.trimIndent()
                    )
                    db.execSQL(
                        """
                        INSERT INTO `checklist_questions_new` (
                            `id`, `checklistid`, `sortno`, `pos`, `title`, `description`, `type`, `options`,
                            `required`, `minValue`, `maxValue`, `displayInOverview`, `showInCharts`, `sortInOverview`, `timestamp`
                        )
                        SELECT
                            `id`,
                            `checklistid`,
                            COALESCE(`sortno`, 0),
                            $posExpr,
                            `title`,
                            `description`,
                            `type`,
                            `options`,
                            COALESCE(`required`, 1),
                            `minValue`,
                            `maxValue`,
                            $displayExpr,
                            $showInChartsExpr,
                            $sortInOverviewExpr,
                            COALESCE(`timestamp`, 0)
                        FROM `checklist_questions`
                        """.trimIndent()
                    )
                    db.execSQL("DROP TABLE `checklist_questions`")
                    db.execSQL("ALTER TABLE `checklist_questions_new` RENAME TO `checklist_questions`")
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
            try {
                db.execSQL("ALTER TABLE checklist_submissions ADD COLUMN location TEXT DEFAULT NULL")
            } catch (_: Exception) {
            }
            try {
                db.execSQL("CREATE INDEX IF NOT EXISTS index_checklist_questions_checklistid ON checklist_questions (checklistid)")
            } catch (_: Exception) {
            }
            try {
                db.execSQL("CREATE INDEX IF NOT EXISTS index_checklist_answers_submissionid ON checklist_answers (submissionid)")
            } catch (_: Exception) {
            }
            try {
                db.execSQL("CREATE INDEX IF NOT EXISTS index_checklist_answers_questionid ON checklist_answers (questionid)")
            } catch (_: Exception) {
            }
            try {
                db.execSQL("CREATE INDEX IF NOT EXISTS index_categories_category ON categories (category)")
            } catch (_: Exception) {
            }
            try {
                db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)")
                db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '81f64b2462bb35865ec137cd33bd3ac1')")
            } catch (_: Exception) {
            }
            try {
                db.execSQL("PRAGMA user_version = 12")
            } catch (_: Exception) {
            }
            db.close()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun generateDemoDbAsset(context: Context): Boolean {
        try {
            val db = AppDatabase.getDatabase(context).openHelper.writableDatabase
            db.query("PRAGMA wal_checkpoint(FULL)").close()

            val dbFile = context.getDatabasePath("mychecksdb.sqlite3")
            if (!dbFile.exists()) return false

            val dbBytes = dbFile.readBytes()
            val targetAssetFile =
                File("C:/Users/Volker/AndroidStudioProjects/MyChecks/app/src/main/assets/demo_db.sqlite3")
            targetAssetFile.parentFile?.mkdirs()
            targetAssetFile.writeBytes(dbBytes)
            return true
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return false
    }

    internal fun escapeSql(input: String): String {
        return input
            .replace("\u0000", "")
            .replace("'", "''")
    }

    internal fun sanitizeSqlComment(input: String): String {
        return input
            .replace("\u0000", "")
            .replace('\r', ' ')
            .replace('\n', ' ')
            .trim()
    }

    internal fun formatSqlReal(value: Double?): String {
        return if (value == null || !value.isFinite()) "NULL" else value.toString()
    }

    internal fun sanitizeFileNameSegment(raw: String): String {
        val cleaned = raw
            .replace("\u0000", "")
            .replace(Regex("[^A-Za-z0-9._-]"), "_")
            .replace(Regex("\\.{2,}"), "_")
            .trim('.', '_')
        return cleaned.ifEmpty { "unknown" }
    }
}
