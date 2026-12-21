/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.util

import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.DocumentsContract
import android.provider.MediaStore
import androidx.core.content.edit
import androidx.core.net.toUri
import androidx.documentfile.provider.DocumentFile
import java.io.File

object AppStorageManager {

    const val DEFAULT_ROOT_FOLDER_NAME = "pobvolMyChecks"
    const val SUBFOLDER_PDF = "pdf"
    const val SUBFOLDER_SQL = "sql"
    const val SUBFOLDER_PICTURES = "pictures"
    const val SUBFOLDER_DOCUMENTS = "documents"
    const val SUBFOLDER_DB_BACKUP = "dbbackup"

    private const val PREFS_NAME = "my_checks_prefs"
    private const val KEY_EXPORT_FOLDER_URI = "saved_export_folder_uri"
    private const val FOLDER_MARKER_FILE = "README.txt"

    val ALL_SUBFOLDERS = listOf(
        SUBFOLDER_PDF,
        SUBFOLDER_SQL,
        SUBFOLDER_PICTURES,
        SUBFOLDER_DOCUMENTS,
        SUBFOLDER_DB_BACKUP,
    )

    fun getSavedTreeUri(context: Context): Uri? {
        val uriStr = try {
            context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .getString(KEY_EXPORT_FOLDER_URI, null)
        } catch (_: Exception) {
            null
        }
        return uriStr?.takeIf { it.isNotBlank() }?.toUri()
    }

    fun hasValidConfirmedFolder(context: Context, uriString: String? = null): Boolean {
        val uri = uriString?.takeIf { it.isNotBlank() }?.toUri() ?: getSavedTreeUri(context)
        ?: return false

        val hasPersistedGrant = try {
            context.contentResolver.persistedUriPermissions.any { perm ->
                perm.uri == uri && perm.isReadPermission && perm.isWritePermission
            }
        } catch (_: Exception) {
            false
        }
        return hasPersistedGrant && try {
            val root = DocumentFile.fromTreeUri(context, uri)
            root != null && root.exists() && root.isDirectory && root.canWrite()
        } catch (_: Exception) {
            false
        }
    }

    fun getDisplayFolderPath(context: Context, uriString: String? = null): String {
        val uri = uriString?.takeIf { it.isNotBlank() }?.toUri() ?: getSavedTreeUri(context)
        ?: return "${Environment.DIRECTORY_DOWNLOADS}/$DEFAULT_ROOT_FOLDER_NAME"

        return try {
            val docId = DocumentsContract.getTreeDocumentId(uri)
            when {
                docId.startsWith("primary:") -> docId.removePrefix("primary:").ifBlank {
                    "${Environment.DIRECTORY_DOWNLOADS}/$DEFAULT_ROOT_FOLDER_NAME"
                }

                docId.contains(":") -> docId.replace(":", "/")
                else -> DocumentFile.fromTreeUri(context, uri)?.name
                    ?: "${Environment.DIRECTORY_DOWNLOADS}/$DEFAULT_ROOT_FOLDER_NAME"
            }
        } catch (_: Exception) {
            DocumentFile.fromTreeUri(context, uri)?.name
                ?: "${Environment.DIRECTORY_DOWNLOADS}/$DEFAULT_ROOT_FOLDER_NAME"
        }
    }

    /**
     * Ensures `/Download/pobvolMyChecks/` exists on disk before launching Android's
     * system folder picker so the user sees the folder immediately and only has to confirm it.
     */
    fun ensureDefaultDownloadFolderExists(context: Context) {
        try {
            val targetDir = File(
                Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS),
                DEFAULT_ROOT_FOLDER_NAME,
            )
            if (targetDir.exists() && targetDir.isDirectory) return

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                val resolver = context.contentResolver
                val relativePath = "${Environment.DIRECTORY_DOWNLOADS}/$DEFAULT_ROOT_FOLDER_NAME"
                val alreadyHasMarker = resolver.query(
                    MediaStore.Downloads.EXTERNAL_CONTENT_URI,
                    arrayOf(MediaStore.MediaColumns._ID),
                    "${MediaStore.MediaColumns.DISPLAY_NAME} = ? AND ${MediaStore.MediaColumns.RELATIVE_PATH} LIKE ?",
                    arrayOf(FOLDER_MARKER_FILE, "$relativePath%"),
                    null,
                )?.use { it.count > 0 } == true

                if (!alreadyHasMarker) {
                    val values = ContentValues().apply {
                        put(MediaStore.MediaColumns.DISPLAY_NAME, FOLDER_MARKER_FILE)
                        put(MediaStore.MediaColumns.MIME_TYPE, "text/plain")
                        put(MediaStore.MediaColumns.RELATIVE_PATH, relativePath)
                    }
                    val uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values)
                    if (uri != null) {
                        resolver.openOutputStream(uri)?.use { out ->
                            out.write(
                                "My Checks export folder (pdf, sql, pictures, documents, dbbackup).\n"
                                    .toByteArray()
                            )
                        }
                    }
                }
            } else {
                targetDir.mkdirs()
            }
        } catch (_: Exception) {
        }
    }

    fun buildDefaultInitialPickerUri(): Uri = DocumentsContract.buildDocumentUri(
        "com.android.externalstorage.documents",
        "primary:${Environment.DIRECTORY_DOWNLOADS}/$DEFAULT_ROOT_FOLDER_NAME",
    )

    fun persistAndPrepareConfirmedFolder(context: Context, treeUri: Uri): Boolean {
        return try {
            val flags = Intent.FLAG_GRANT_READ_URI_PERMISSION or
                    Intent.FLAG_GRANT_WRITE_URI_PERMISSION
            context.contentResolver.takePersistableUriPermission(treeUri, flags)

            val root = DocumentFile.fromTreeUri(context, treeUri) ?: return false
            if (!root.exists() || !root.isDirectory || !root.canWrite()) return false

            try {
                context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit {
                    putString(KEY_EXPORT_FOLDER_URI, treeUri.toString())
                }
            } catch (_: Exception) {
            }

            ensureAllSubfoldersExist(context, treeUri)
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    fun ensureAllSubfoldersExist(context: Context, treeUri: Uri? = null) {
        val uri = treeUri ?: getSavedTreeUri(context) ?: return
        val root = DocumentFile.fromTreeUri(context, uri) ?: return
        if (!root.exists() || !root.isDirectory || !root.canWrite()) return

        ALL_SUBFOLDERS.forEach { folderName ->
            getOrCreateSubfolder(context, folderName, uri)
        }
    }

    fun getOrCreateSubfolder(
        context: Context,
        subFolder: String,
        treeUri: Uri? = null,
    ): DocumentFile? {
        val uri = treeUri ?: getSavedTreeUri(context) ?: return null
        if (!hasValidConfirmedFolder(context, uri.toString())) return null

        val root = DocumentFile.fromTreeUri(context, uri) ?: return null
        val existing = root.listFiles().firstOrNull {
            it.isDirectory && it.name.equals(subFolder, ignoreCase = true)
        }
        return existing ?: root.createDirectory(subFolder)
    }

    /**
     * Writes [bytes] into [subFolder]/[fileName] inside the confirmed SAF tree,
     * overwriting an existing file in place (`"wt"`) and optionally removing stale duplicates.
     * Returns the written file's [Uri], or `null` if no confirmed SAF folder is active.
     */
    fun writeFile(
        context: Context,
        subFolder: String,
        fileName: String,
        mimeType: String,
        bytes: ByteArray,
        cleanDuplicatePredicate: ((String) -> Boolean)? = null,
    ): Uri? {
        val dir = getOrCreateSubfolder(context, subFolder) ?: return null
        return try {
            val existingFiles = dir.listFiles()

            if (cleanDuplicatePredicate != null) {
                existingFiles.forEach { doc ->
                    val name = doc.name ?: return@forEach
                    if (!name.equals(
                            fileName,
                            ignoreCase = true
                        ) && cleanDuplicatePredicate(name)
                    ) {
                        try {
                            doc.delete()
                        } catch (_: Exception) {
                        }
                    }
                }
            }

            val existing = existingFiles.firstOrNull {
                it.isFile && it.name.equals(fileName, ignoreCase = true)
            }

            val targetUri = if (existing != null) {
                val overwritten = try {
                    context.contentResolver.openOutputStream(existing.uri, "wt")?.use { out ->
                        out.write(bytes)
                        out.flush()
                        true
                    } ?: false
                } catch (_: Exception) {
                    false
                }
                if (overwritten) {
                    existing.uri
                } else {
                    try {
                        existing.delete()
                    } catch (_: Exception) {
                    }
                    createAndWriteDocument(context, dir, mimeType, fileName, bytes)
                }
            } else {
                createAndWriteDocument(context, dir, mimeType, fileName, bytes)
            }

            if (targetUri != null) {
                updateCacheMirror(context, subFolder, fileName, bytes)
            }
            targetUri
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    /**
     * Writes [bytes] directly into the root of the confirmed SAF export folder as [fileName],
     * overwriting an existing file in place (`"wt"`) and optionally removing stale duplicates.
     * Returns the written file's [Uri], or `null` if no confirmed SAF folder is active.
     */
    fun writeRootFile(
        context: Context,
        fileName: String,
        mimeType: String,
        bytes: ByteArray,
        cleanDuplicatePredicate: ((String) -> Boolean)? = null,
    ): Uri? {
        val uri = getSavedTreeUri(context) ?: return null
        if (!hasValidConfirmedFolder(context, uri.toString())) return null
        val root = DocumentFile.fromTreeUri(context, uri) ?: return null

        return try {
            val existingFiles = root.listFiles()

            if (cleanDuplicatePredicate != null) {
                existingFiles.forEach { doc ->
                    val name = doc.name ?: return@forEach
                    if (!name.equals(
                            fileName,
                            ignoreCase = true
                        ) && cleanDuplicatePredicate(name)
                    ) {
                        try {
                            doc.delete()
                        } catch (_: Exception) {
                        }
                    }
                }
            }

            val existing = existingFiles.firstOrNull {
                it.isFile && it.name.equals(fileName, ignoreCase = true)
            }

            if (existing != null) {
                val overwritten = try {
                    context.contentResolver.openOutputStream(existing.uri, "wt")?.use { out ->
                        out.write(bytes)
                        out.flush()
                        true
                    } ?: false
                } catch (_: Exception) {
                    false
                }
                if (overwritten) {
                    existing.uri
                } else {
                    try {
                        existing.delete()
                    } catch (_: Exception) {
                    }
                    createAndWriteDocument(context, root, mimeType, fileName, bytes)
                }
            } else {
                createAndWriteDocument(context, root, mimeType, fileName, bytes)
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    /**
     * Reads [fileName] directly from the root of the confirmed SAF export folder.
     * Returns `null` if no confirmed SAF folder is active or the file does not exist.
     */
    fun readRootFileBytes(
        context: Context,
        fileName: String,
    ): ByteArray? {
        val uri = getSavedTreeUri(context) ?: return null
        if (!hasValidConfirmedFolder(context, uri.toString())) return null
        val root = DocumentFile.fromTreeUri(context, uri) ?: return null

        return try {
            val doc = root.listFiles().firstOrNull {
                it.isFile && it.name.equals(fileName, ignoreCase = true)
            } ?: return null

            context.contentResolver.openInputStream(doc.uri)?.use { input ->
                input.readBytes()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    private fun createAndWriteDocument(
        context: Context,
        dir: DocumentFile,
        mimeType: String,
        fileName: String,
        bytes: ByteArray,
    ): Uri? {
        val created = dir.createFile(mimeType, fileName) ?: return null
        context.contentResolver.openOutputStream(created.uri, "wt")?.use { out ->
            out.write(bytes)
            out.flush()
        } ?: return null
        return created.uri
    }

    /**
     * Copies a file from the confirmed SAF subfolder into a local cache mirror so APIs
     * requiring a `java.io.File` (Coil, BitmapFactory, PdfRenderer, FileProvider) work seamlessly.
     */
    fun materializeToCacheFile(
        context: Context,
        subFolder: String,
        fileName: String,
    ): File? {
        val dir = getOrCreateSubfolder(context, subFolder) ?: return null
        return try {
            val doc = dir.listFiles().firstOrNull {
                it.isFile && it.name.equals(fileName, ignoreCase = true)
            } ?: return null

            val cacheFile = getCacheMirrorFile(context, subFolder, fileName)
            val docLen = doc.length()
            val docMod = doc.lastModified()
            if (cacheFile.exists() &&
                cacheFile.length() > 0 &&
                (docLen <= 0L || cacheFile.length() == docLen) &&
                (docMod <= 0L || cacheFile.lastModified() >= docMod)
            ) {
                return cacheFile
            }

            cacheFile.parentFile?.mkdirs()
            val copied = context.contentResolver.openInputStream(doc.uri)?.use { input ->
                cacheFile.outputStream().use { output ->
                    input.copyTo(output)
                }
                true
            } ?: false

            if (copied && cacheFile.exists() && cacheFile.length() > 0) {
                if (docMod > 0L) {
                    cacheFile.setLastModified(docMod)
                }
                cacheFile
            } else {
                null
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    fun listFileNamesInSubfolder(context: Context, subFolder: String): Set<String>? {
        val dir = getOrCreateSubfolder(context, subFolder) ?: return null
        return try {
            dir.listFiles()
                .filter { it.isFile && it.length() > 0L }
                .mapNotNull { it.name }
                .toSet()
        } catch (_: Exception) {
            null
        }
    }

    fun findLatestBackupToCache(context: Context): File? {
        val uri = getSavedTreeUri(context) ?: return null
        if (!hasValidConfirmedFolder(context, uri.toString())) return null
        val root = DocumentFile.fromTreeUri(context, uri) ?: return null

        return try {
            val candidates = mutableListOf<DocumentFile>()
            val dbBackupDir = root.listFiles().firstOrNull {
                it.isDirectory && it.name.equals(SUBFOLDER_DB_BACKUP, ignoreCase = true)
            }
            dbBackupDir?.listFiles()?.filter {
                it.isFile && it.name?.endsWith(".sqlite3", ignoreCase = true) == true
            }?.let { candidates.addAll(it) }

            root.listFiles().filter {
                it.isFile && it.name?.endsWith(".sqlite3", ignoreCase = true) == true
            }.let { candidates.addAll(it) }

            val latest = candidates.maxByOrNull { it.lastModified() } ?: return null
            val cacheFile = File(context.cacheDir, "saf_import_latest.sqlite3")
            val copied = context.contentResolver.openInputStream(latest.uri)?.use { input ->
                cacheFile.outputStream().use { output -> input.copyTo(output) }
                true
            } ?: false

            if (copied && cacheFile.exists() && cacheFile.length() > 0) cacheFile else null
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    fun clearSubfolderFiles(context: Context, subFolder: String): Boolean {
        val dir = getOrCreateSubfolder(context, subFolder) ?: return false
        return try {
            dir.listFiles().forEach { doc ->
                if (doc.isFile) {
                    try {
                        doc.delete()
                    } catch (_: Exception) {
                    }
                }
            }
            val mirrorDir = File(File(context.cacheDir, "saf_cache"), subFolder)
            if (mirrorDir.exists()) {
                mirrorDir.listFiles()?.forEach { it.delete() }
            }
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    private fun getCacheMirrorFile(context: Context, subFolder: String, fileName: String): File {
        return File(File(File(context.cacheDir, "saf_cache"), subFolder), fileName)
    }

    private fun updateCacheMirror(
        context: Context,
        subFolder: String,
        fileName: String,
        bytes: ByteArray,
    ) {
        try {
            val cacheFile = getCacheMirrorFile(context, subFolder, fileName)
            cacheFile.parentFile?.mkdirs()
            cacheFile.writeBytes(bytes)
        } catch (_: Exception) {
        }
    }
}
