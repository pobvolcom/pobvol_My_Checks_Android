/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        DeviceEntity::class,
        RecordEntity::class,
        LanguageEntity::class,
        CategoryEntity::class,
        AnswerTypeEntity::class,
        TextBlockEntity::class,
        ChecklistEntity::class,
        ChecklistQuestionEntity::class,
        ChecklistSubmissionEntity::class,
        ChecklistAnswerEntity::class,
    ],
    version = 15,
    exportSchema = false,
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun deviceDao(): DeviceDAO
    abstract fun recordDao(): RecordDAO
    abstract fun languageDao(): LanguageDAO
    abstract fun answertypeDao(): AnswerTypeDAO

    abstract fun textblockDao(): TextBlockDAO
    abstract fun categoryDao(): CategoryDAO
    abstract fun checklistDao(): ChecklistDAO
    abstract fun checklistquestionDao(): ChecklistQuestionDAO
    abstract fun checklistsubmissionDao(): ChecklistSubmissionDAO
    abstract fun checklistanswerDao(): ChecklistAnswerDAO

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null


        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = buildDatabase(context)
                INSTANCE = instance
                instance
            }
        }

        private fun buildDatabase(context: Context): AppDatabase {
            return Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "mychecksdb.sqlite3",
            )
                .addMigrations(
                    object : Migration(6, 7) {
                        override fun migrate(db: SupportSQLiteDatabase) {
                            db.execSQL("PRAGMA foreign_keys=OFF")
                            try {
                                val cursor = db.query("PRAGMA table_info(categories)")
                                var hasIcon = false
                                var hasColor = false
                                while (cursor.moveToNext()) {
                                    val nameCol = cursor.getColumnIndex("name")
                                    if (nameCol >= 0) {
                                        val colName = cursor.getString(nameCol)
                                        if (colName == "icon") hasIcon = true
                                        if (colName == "color") hasColor = true
                                    }
                                }
                                cursor.close()

                                if (!hasIcon) db.execSQL("ALTER TABLE categories ADD COLUMN icon TEXT DEFAULT NULL")
                                if (!hasColor) db.execSQL("ALTER TABLE categories ADD COLUMN color TEXT DEFAULT NULL")
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                            db.execSQL("PRAGMA foreign_keys=ON")
                        }
                    },
                    object : Migration(7, 8) {
                        override fun migrate(db: SupportSQLiteDatabase) {
                            db.execSQL("PRAGMA foreign_keys=OFF")
                            try {
                                val cursor = db.query("PRAGMA table_info(checklist_questions)")
                                var hasPos = false
                                while (cursor.moveToNext()) {
                                    val nameCol = cursor.getColumnIndex("name")
                                    if (nameCol >= 0 && cursor.getString(nameCol) == "pos") {
                                        hasPos = true
                                        break
                                    }
                                }
                                cursor.close()

                                if (!hasPos) {
                                    db.execSQL("ALTER TABLE checklist_questions ADD COLUMN pos TEXT DEFAULT NULL")
                                    db.execSQL("UPDATE checklist_questions SET pos = CAST(sortno AS TEXT) WHERE pos IS NULL OR pos = ''")
                                }
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                            db.execSQL("PRAGMA foreign_keys=ON")
                        }
                    },
                    object : Migration(8, 9) {
                        override fun migrate(db: SupportSQLiteDatabase) {
                            db.execSQL("PRAGMA foreign_keys=OFF")
                            try {
                                val cursor = db.query("PRAGMA table_info(checklist_questions)")
                                var hasCol = false
                                while (cursor.moveToNext()) {
                                    val nameIndex = cursor.getColumnIndex("name")
                                    if (nameIndex != -1 && cursor.getString(nameIndex) == "displayInOverview") {
                                        hasCol = true
                                        break
                                    }
                                }
                                cursor.close()

                                if (!hasCol) {
                                    db.execSQL("ALTER TABLE checklist_questions ADD COLUMN displayInOverview INTEGER NOT NULL DEFAULT 0")
                                }
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                            db.execSQL("PRAGMA foreign_keys=ON")
                        }
                    },
                    object : Migration(9, 10) {
                        override fun migrate(db: SupportSQLiteDatabase) {
                            db.execSQL("PRAGMA foreign_keys=OFF")
                            try {
                                db.execSQL("DROP INDEX IF EXISTS index_checklist_questions_checklistid")
                                db.execSQL("ALTER TABLE checklist_questions RENAME TO checklist_questions_old")
                                db.execSQL(
                                    """
                                    CREATE TABLE IF NOT EXISTS checklist_questions (
                                        id TEXT NOT NULL, 
                                        checklistid TEXT NOT NULL, 
                                        sortno INTEGER NOT NULL DEFAULT 0, 
                                        pos TEXT DEFAULT NULL, 
                                        title TEXT NOT NULL, 
                                        description TEXT DEFAULT NULL, 
                                        type TEXT NOT NULL, 
                                        options TEXT DEFAULT NULL, 
                                        required INTEGER NOT NULL DEFAULT 1, 
                                        minValue REAL DEFAULT NULL, 
                                        maxValue REAL DEFAULT NULL, 
                                        displayInOverview TEXT NOT NULL DEFAULT 'NO', 
                                        timestamp INTEGER NOT NULL DEFAULT 0, 
                                        PRIMARY KEY(id), 
                                        FOREIGN KEY(checklistid) REFERENCES checklists(id) ON UPDATE NO ACTION ON DELETE CASCADE
                                    )
                                    """.trimIndent()
                                )
                                db.execSQL("CREATE INDEX IF NOT EXISTS index_checklist_questions_checklistid ON checklist_questions (checklistid)")
                                db.execSQL(
                                    """
                                    INSERT INTO checklist_questions (id, checklistid, sortno, pos, title, description, type, options, required, minValue, maxValue, displayInOverview, timestamp)
                                    SELECT id, checklistid, sortno, pos, title, description, type, options, required, minValue, maxValue, 
                                    CASE WHEN displayInOverview = '1' OR displayInOverview = 1 OR displayInOverview = 'YES' THEN 'TITLE_VALUE' WHEN displayInOverview = 'VALUE' THEN 'VALUE' WHEN displayInOverview = 'TITLE_VALUE' THEN 'TITLE_VALUE' ELSE 'NO' END, 
                                    timestamp FROM checklist_questions_old
                                    """.trimIndent()
                                )
                                db.execSQL("DROP TABLE checklist_questions_old")
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                            db.execSQL("PRAGMA foreign_keys=ON")
                        }
                    },
                    object : Migration(10, 11) {
                        override fun migrate(db: SupportSQLiteDatabase) {
                            try {
                                val cursor = db.query("PRAGMA table_info(checklist_submissions)")
                                var hasLocation = false
                                while (cursor.moveToNext()) {
                                    val nameCol = cursor.getColumnIndex("name")
                                    if (nameCol >= 0 && cursor.getString(nameCol) == "location") {
                                        hasLocation = true
                                    }
                                }
                                cursor.close()
                                if (!hasLocation) {
                                    db.execSQL("ALTER TABLE checklist_submissions ADD COLUMN location TEXT DEFAULT NULL")
                                }
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                        }
                    },
                    object : Migration(11, 12) {
                        override fun migrate(db: SupportSQLiteDatabase) {
                            val existingCols = mutableSetOf<String>()
                            db.query("PRAGMA table_info(checklist_questions)").use { cursor ->
                                val nameCol = cursor.getColumnIndex("name")
                                while (cursor.moveToNext()) {
                                    if (nameCol >= 0) {
                                        existingCols.add(cursor.getString(nameCol))
                                    }
                                }
                            }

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
                                    `required`, `minValue`, `maxValue`, `displayInOverview`, `showInCharts`, `timestamp`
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
                                    COALESCE(`timestamp`, 0)
                                FROM `checklist_questions`
                                """.trimIndent()
                            )
                            db.execSQL("DROP TABLE `checklist_questions`")
                            db.execSQL("ALTER TABLE `checklist_questions_new` RENAME TO `checklist_questions`")
                            db.execSQL("CREATE INDEX IF NOT EXISTS `index_checklist_questions_checklistid` ON `checklist_questions` (`checklistid`)")
                        }
                    },
                    object : Migration(12, 13) {
                        override fun migrate(db: SupportSQLiteDatabase) {
                            db.execSQL("PRAGMA foreign_keys=OFF")
                            try {
                                val cursor = db.query("PRAGMA table_info(checklist_answers)")
                                var hasDocumentPath = false
                                while (cursor.moveToNext()) {
                                    val nameCol = cursor.getColumnIndex("name")
                                    if (nameCol >= 0 && cursor.getString(nameCol) == "documentPath") {
                                        hasDocumentPath = true
                                        break
                                    }
                                }
                                cursor.close()
                                if (!hasDocumentPath) {
                                    db.execSQL("ALTER TABLE checklist_answers ADD COLUMN documentPath TEXT DEFAULT NULL")
                                }
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                            db.execSQL("PRAGMA foreign_keys=ON")
                        }
                    },
                    object : Migration(13, 14) {
                        override fun migrate(db: SupportSQLiteDatabase) {
                            db.execSQL("PRAGMA foreign_keys=OFF")
                            try {
                                val cursor = db.query("PRAGMA table_info(checklist_questions)")
                                var hasSortInOverview = false
                                while (cursor.moveToNext()) {
                                    val nameCol = cursor.getColumnIndex("name")
                                    if (nameCol >= 0 && cursor.getString(nameCol) == "sortInOverview") {
                                        hasSortInOverview = true
                                        break
                                    }
                                }
                                cursor.close()
                                if (!hasSortInOverview) {
                                    db.execSQL("ALTER TABLE checklist_questions ADD COLUMN sortInOverview TEXT NOT NULL DEFAULT 'NONE'")
                                }
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                            db.execSQL("PRAGMA foreign_keys=ON")
                        }
                    },
                    object : Migration(14, 15) {
                        override fun migrate(db: SupportSQLiteDatabase) {
                            migrateCategoriesToLocalized(db)
                        }
                    }
                )
                .fallbackToDestructiveMigration(false)
                .fallbackToDestructiveMigrationOnDowngrade(true)
                .addCallback(
                    object : Callback() {
                        override fun onDestructiveMigration(db: SupportSQLiteDatabase) {
                            super.onDestructiveMigration(db)
                            try {
                                db.execSQL("PRAGMA foreign_keys=OFF")
                            } catch (_: Exception) {
                            }
                        }

                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)

                            db.execSQL("INSERT OR IGNORE INTO languages (language, title) VALUES ('de', 'Deutsch')")
                            db.execSQL("INSERT OR IGNORE INTO languages (language, title) VALUES ('en', 'English')")
                            db.execSQL("INSERT OR IGNORE INTO languages (language, title) VALUES ('es', 'Español')")
                            db.execSQL("INSERT OR IGNORE INTO languages (language, title) VALUES ('fr', 'French')")

                            db.execSQL("INSERT OR IGNORE INTO answer_types (id, type, title) VALUES (5, 'text', 'Text')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (id, type, title) VALUES (4, 'number', 'Number')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (id, type, title) VALUES (9, 'date', 'Date')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (id, type, title) VALUES (10, 'date_time', 'Date & Time')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (id, type, title) VALUES (1, 'checkbox', 'Checkbox')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (id, type, title) VALUES (2, 'combobox', 'Combobox')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (id, type, title) VALUES (3, 'multiselect', 'Multi-select')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (id, type, title) VALUES (6, 'nfc', 'NFC')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (id, type, title) VALUES (7, 'qr-code', 'QR-Code')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (id, type, title) VALUES (8, 'header', 'Section Header / Checkpoint')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (id, type, title) VALUES (11, 'gps', 'GPS Coordinates')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (id, type, title) VALUES (12, 'formula', 'Calculation')")

                            seedDefaultCategories(db)
                        }

                        override fun onOpen(db: SupportSQLiteDatabase) {
                            super.onOpen(db)
                            try {
                                db.execSQL("UPDATE checklist_questions SET pos = CAST(sortno AS TEXT) WHERE pos IS NULL OR pos = ''")
                                db.execSQL("INSERT OR IGNORE INTO answer_types (id, type, title) VALUES (11, 'gps', 'GPS Coordinates')")
                                db.execSQL("INSERT OR IGNORE INTO answer_types (id, type, title) VALUES (12, 'formula', 'Calculation')")
                            } catch (_: Exception) {
                            }
                        }
                    },
                )
                .build()
        }

        val SUPPORTED_CATEGORY_LANGUAGES = listOf("de", "en", "es", "fr")

        private val DEFAULT_LOCALIZED_CATEGORIES: List<Pair<String, Map<String, String>>> = listOf(
            "HEALTH" to mapOf(
                "de" to "Gesundheit",
                "en" to "Health",
                "es" to "Salud",
                "fr" to "Santé",
            ),
            "UVV" to mapOf(
                "de" to "UVV",
                "en" to "UVV",
                "es" to "UVV",
                "fr" to "UVV",
            ),
            "PERSONAL" to mapOf(
                "de" to "Persönlich",
                "en" to "Personal",
                "es" to "Personal",
                "fr" to "Personnel",
            ),
            "DEMO" to mapOf(
                "de" to "Demo",
                "en" to "Demo",
                "es" to "Demo",
                "fr" to "Démo",
            ),
            "MASTER_DATA" to mapOf(
                "de" to "Stammdaten",
                "en" to "Master Data",
                "es" to "Datos maestros",
                "fr" to "Données de base",
            ),
            "TASKS" to mapOf(
                "de" to "Tasks",
                "en" to "Tasks",
                "es" to "Tareas",
                "fr" to "Tâches",
            ),
        )

        fun normalizeCategoryLanguage(raw: String?): String {
            val trimmed = raw?.trim().orEmpty()
            return when {
                trimmed.isBlank() -> "en"
                trimmed.startsWith("de", ignoreCase = true) || trimmed.equals("german", ignoreCase = true) -> "de"
                trimmed.startsWith("en", ignoreCase = true) -> "en"
                trimmed.startsWith("es", ignoreCase = true) || trimmed.equals("spanish", ignoreCase = true) -> "es"
                trimmed.startsWith("fr", ignoreCase = true) -> "fr"
                else -> trimmed.lowercase()
            }
        }

        fun canonicalStandardCategoryKey(raw: String?): String? {
            return when (raw?.trim()?.lowercase()) {
                "health", "gesundheit", "salud", "santé", "sante" -> "HEALTH"
                "uvv" -> "UVV"
                "personal", "persönlich", "persoenlich", "personnel" -> "PERSONAL"
                "demo", "démo" -> "DEMO"
                "master_data", "master data", "stammdaten", "datos maestros", "données de base", "donnees de base" -> "MASTER_DATA"
                "tasks", "aufgaben", "tareas", "tâches", "taches" -> "TASKS"
                else -> null
            }
        }

        fun resolveCategoryDisplayTitle(
            rawCategory: String,
            localizedCategories: List<CategoryEntity>,
        ): String {
            val trimmed = rawCategory.trim()
            if (trimmed.isEmpty()) return rawCategory
            val rawCanonical = canonicalStandardCategoryKey(trimmed)
            val match = localizedCategories.firstOrNull { cat ->
                cat.title.equals(trimmed, ignoreCase = true) ||
                    cat.category.equals(trimmed, ignoreCase = true) ||
                    (rawCanonical != null && (
                        cat.category.equals(rawCanonical, ignoreCase = true) ||
                            canonicalStandardCategoryKey(cat.title) == rawCanonical
                        ))
            }
            return match?.let { it.title.ifBlank { it.category } } ?: trimmed
        }

        private fun seedDefaultCategories(db: SupportSQLiteDatabase) {
            DEFAULT_LOCALIZED_CATEGORIES.forEach { entry ->
                val categoryKey = entry.first
                val titlesByLang = entry.second
                SUPPORTED_CATEGORY_LANGUAGES.forEach { lang ->
                    val title = titlesByLang[lang] ?: titlesByLang["en"] ?: categoryKey
                    db.execSQL(
                        "INSERT OR IGNORE INTO `categories` (`category`, `title`, `language`, `icon`, `color`) VALUES (?, ?, ?, NULL, NULL)",
                        arrayOf(categoryKey, title, lang)
                    )
                }
            }
        }

        private data class LegacyCategoryRow(
            val category: String,
            val title: String,
            val language: String?,
            val icon: String?,
            val color: String?,
        )

        private fun migrateCategoriesToLocalized(db: SupportSQLiteDatabase) {
            db.execSQL("PRAGMA foreign_keys=OFF")
            try {
                val existingCols = mutableSetOf<String>()
                db.query("PRAGMA table_info(`categories`)").use { cursor ->
                    val nameCol = cursor.getColumnIndex("name")
                    while (cursor.moveToNext()) {
                        if (nameCol >= 0) existingCols.add(cursor.getString(nameCol))
                    }
                }

                val oldRows = mutableListOf<LegacyCategoryRow>()
                if (existingCols.isNotEmpty()) {
                    val hasLanguage = "language" in existingCols
                    val hasIcon = "icon" in existingCols
                    val hasColor = "color" in existingCols
                    val langExpr = if (hasLanguage) "`language`" else "NULL"
                    val iconExpr = if (hasIcon) "`icon`" else "NULL"
                    val colorExpr = if (hasColor) "`color`" else "NULL"
                    db.query(
                        "SELECT `category`, `title`, $langExpr, $iconExpr, $colorExpr FROM `categories`"
                    ).use { cursor ->
                        while (cursor.moveToNext()) {
                            val cat = cursor.getString(0)?.trim().orEmpty()
                            val title = cursor.getString(1)?.trim().orEmpty()
                            val lang = if (cursor.isNull(2)) null else cursor.getString(2)?.trim()
                            val icon = if (cursor.isNull(3)) null else cursor.getString(3)
                            val color = if (cursor.isNull(4)) null else cursor.getString(4)
                            if (cat.isNotBlank() || title.isNotBlank()) {
                                oldRows.add(
                                    LegacyCategoryRow(
                                        category = cat.ifBlank { title },
                                        title = title.ifBlank { cat },
                                        language = lang,
                                        icon = icon,
                                        color = color,
                                    )
                                )
                            }
                        }
                    }
                }

                val checklistUsedCategories = mutableListOf<Pair<String, String>>()
                val langsByUsedCategory = mutableMapOf<String, MutableSet<String>>()
                try {
                    db.query(
                        "SELECT DISTINCT `language`, `category` FROM `checklists` WHERE `category` IS NOT NULL AND TRIM(`category`) != ''"
                    ).use { cursor ->
                        while (cursor.moveToNext()) {
                            val lang = normalizeCategoryLanguage(if (cursor.isNull(0)) null else cursor.getString(0))
                            val cat = cursor.getString(1)?.trim().orEmpty()
                            if (cat.isNotBlank()) {
                                checklistUsedCategories.add(lang to cat)
                                langsByUsedCategory.getOrPut(cat.lowercase()) { mutableSetOf() }.add(lang)
                            }
                        }
                    }
                } catch (_: Exception) {
                }

                db.execSQL("DROP TABLE IF EXISTS `categories_new`")
                db.execSQL(
                    """
                    CREATE TABLE `categories_new` (
                        `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        `category` TEXT NOT NULL,
                        `title` TEXT NOT NULL,
                        `language` TEXT NOT NULL,
                        `icon` TEXT,
                        `color` TEXT
                    )
                    """.trimIndent()
                )

                val insertedKeys = mutableSetOf<Pair<String, String>>()
                val insertedLabelsLowerByLang = mutableMapOf<String, MutableSet<String>>()

                fun insertRow(
                    category: String,
                    title: String,
                    language: String,
                    icon: String?,
                    color: String?,
                ) {
                    val cleanCat = category.trim()
                    val cleanTitle = title.trim().ifBlank { cleanCat }
                    val cleanLang = normalizeCategoryLanguage(language)
                    if (cleanCat.isEmpty()) return
                    if (insertedKeys.add(cleanCat to cleanLang)) {
                        db.execSQL(
                            "INSERT INTO `categories_new` (`category`, `title`, `language`, `icon`, `color`) VALUES (?, ?, ?, ?, ?)",
                            arrayOf(cleanCat, cleanTitle, cleanLang, icon, color)
                        )
                        val labels = insertedLabelsLowerByLang.getOrPut(cleanLang) { mutableSetOf() }
                        labels.add(cleanCat.lowercase())
                        labels.add(cleanTitle.lowercase())
                    }
                }

                // 1. Seed all localized default categories (preserving any custom icon/color from legacy rows)
                DEFAULT_LOCALIZED_CATEGORIES.forEach { (categoryKey, titlesByLang) ->
                    val matchingOld = oldRows.filter { row ->
                        canonicalStandardCategoryKey(row.category) == categoryKey ||
                            canonicalStandardCategoryKey(row.title) == categoryKey
                    }
                    SUPPORTED_CATEGORY_LANGUAGES.forEach { lang ->
                        val preferredOld = matchingOld.firstOrNull {
                            !it.language.isNullOrBlank() && normalizeCategoryLanguage(it.language) == lang
                        } ?: matchingOld.firstOrNull { it.icon != null || it.color != null }
                            ?: matchingOld.firstOrNull()
                        val title = titlesByLang[lang] ?: titlesByLang["en"] ?: categoryKey
                        insertRow(
                            category = categoryKey,
                            title = title,
                            language = lang,
                            icon = preferredOld?.icon,
                            color = preferredOld?.color,
                        )
                    }
                }

                // 2. Preserve any non-standard existing rows from legacy categories table
                oldRows.forEach { row ->
                    val isStandard = canonicalStandardCategoryKey(row.category) != null ||
                        canonicalStandardCategoryKey(row.title) != null
                    if (isStandard) return@forEach

                    val targetLangs = when {
                        !row.language.isNullOrBlank() -> listOf(normalizeCategoryLanguage(row.language))
                        else -> {
                            val usedLangs = (
                                langsByUsedCategory[row.category.lowercase()].orEmpty() +
                                    langsByUsedCategory[row.title.lowercase()].orEmpty()
                                ).toList()
                            if (usedLangs.isNotEmpty()) usedLangs else SUPPORTED_CATEGORY_LANGUAGES
                        }
                    }
                    targetLangs.forEach { lang ->
                        insertRow(
                            category = row.category,
                            title = row.title,
                            language = lang,
                            icon = row.icon,
                            color = row.color,
                        )
                    }
                }

                // 3. Ensure every category currently used by checklists exists for that checklist's language
                checklistUsedCategories.forEach { (lang, rawCat) ->
                    val standardKey = canonicalStandardCategoryKey(rawCat)
                    if (standardKey != null) {
                        val titlesByLang = DEFAULT_LOCALIZED_CATEGORIES.firstOrNull { it.first == standardKey }?.second
                        val title = titlesByLang?.get(lang) ?: titlesByLang?.get("en") ?: rawCat
                        insertRow(
                            category = standardKey,
                            title = title,
                            language = lang,
                            icon = null,
                            color = null,
                        )
                    } else {
                        val existingLabels = insertedLabelsLowerByLang[lang].orEmpty()
                        if (rawCat.lowercase() !in existingLabels) {
                            insertRow(
                                category = rawCat,
                                title = rawCat,
                                language = lang,
                                icon = null,
                                color = null,
                            )
                        }
                    }
                }

                db.execSQL("DROP TABLE IF EXISTS `categories`")
                db.execSQL("ALTER TABLE `categories_new` RENAME TO `categories`")
                db.execSQL("DROP INDEX IF EXISTS `index_categories_category`")
                db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_categories_category_language` ON `categories` (`category`, `language`)")
            } finally {
                db.execSQL("PRAGMA foreign_keys=ON")
            }
        }

        fun resetDatabaseInstance() {
            synchronized(this) {
                try {
                    INSTANCE?.close()
                } catch (_: Exception) {
                }
                INSTANCE = null
            }
        }
    }
}
