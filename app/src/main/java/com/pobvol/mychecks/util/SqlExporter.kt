/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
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
import java.security.MessageDigest
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object SqlExporter {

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
        val fileName = "Submission_${submission.id}_Export.sql"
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
        val fileName = "Submission_${submission.id}_Export.sql"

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
        val devices = try {
            val db = AppDatabase.getDatabase(context)
            runBlocking {
                db.deviceDao().getDeviceId().first()
            }
        } catch (_: Exception) {
            emptyList()
        }

        return StringBuilder().apply {
            append("-- pobvol Open Checklists SQL Export\n")
            append("-- Submission ID: ${submission.id}\n")
            append("-- Generated at: ${Date()}\n\n")

            // We don't need the device id at the moment
            /*
            if (devices.isNotEmpty()) {
                append("-- Device\n")
                devices.forEach { d ->
                    append("INSERT OR REPLACE INTO `device` (`id`, `notes`) VALUES (\n")
                    append("  '${d.id}', '${escapeSql(d.notes ?: "")}'\n);\n\n")
                }
            }
            */

            if (checklist != null) {
                append("INSERT OR REPLACE INTO `checklists` (`id`, `title`, `language`, `description`, `category`, `icon`, `timestamp`) VALUES (\n")
                append(
                    "  '${checklist.id}', '${escapeSql(checklist.title)}', '${escapeSql(checklist.language)}', '${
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
                        "  '${q.id}', '${q.checklistid}', ${q.sortno}, $posSql, '${escapeSql(q.title)}', '${escapeSql(q.description ?: "")}', '${
                            escapeSql(
                                q.type
                            )
                        }', '${escapeSql(q.options ?: "")}', ${if (q.required) 1 else 0}, ${q.minValue ?: "NULL"}, ${q.maxValue ?: "NULL"}, '${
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
                "  '${submission.id}', '${submission.checklistid}', '${escapeSql(submission.status)}', '${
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
                        "  '${a.id}', '${a.submissionid}', '${a.questionid}', '${escapeSql(a.value)}', '${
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
        val fileName = "Submission_${submissionId}_Answer_${answerId}_Picture.jpg"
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
        val fileName = "Submission_${submissionId}_Answer_${answerId}_Document.pdf"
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
            val dbFile = context.getDatabasePath("mychecksdb.sqlite3")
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

            // Close Room database connections and reset instance
            AppDatabase.resetDatabaseInstance()

            // Delete SQLite WAL and SHM cache files if present
            val walFile = context.getDatabasePath("mychecksdb.sqlite3-wal")
            if (walFile.exists()) walFile.delete()
            val shmFile = context.getDatabasePath("mychecksdb.sqlite3-shm")
            if (shmFile.exists()) shmFile.delete()

            latestBackup.inputStream().use { input ->
                dbFile.outputStream().use { output ->
                    input.copyTo(output)
                }
            }
            patchImportedDatabase(dbFile)
            return true
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return false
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

    private fun escapeSql(input: String): String {
        return input.replace("'", "''")
    }
}
