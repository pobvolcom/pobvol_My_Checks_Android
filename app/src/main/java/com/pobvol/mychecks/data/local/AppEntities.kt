/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.data.local

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.UUID

/* table: device */
@Entity(tableName = "device")
data class DeviceEntity(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val notes: String?
)

/* table: records */
@Entity(tableName = "records")
data class RecordEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val description: String,
    val category: String = "General",
    val timestamp: Long = System.currentTimeMillis()
)

/*
table: languages
de          Deutsch
en          English
es          Español
fr          French
*/
@Entity(tableName = "languages")
data class LanguageEntity(
    @PrimaryKey val language: String = "de",
    val title: String = "Deutsch"
)

/*
table: answer_types
checkbox    Checkbox
combobox    Combobox
number      Number
text        Text
NFC         NFC
qr-code     QR-Code
gps         GPS Coordinates
formula     Calculation

If answer type "combobox" is used for a question, it can also be used as status feedback.
Options: OK, minor defects, significant defects, dangerous defects

 */
@Entity(
    tableName = "answer_types",
    indices = [Index(value = ["type"], unique = true)]
)
data class AnswerTypeEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val type: String,
    val title: String
)

@Entity(
    tableName = "text_blocks",
)
data class TextBlockEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val sortno: Int = 0,
    val text: String,
    val language: String = "de"
)

/*
table: categories
HEALTH      Health        en
HEALTH      Gesundheit    de
UVV         UVV           de
PERSONAL    Persönlich    de
DEMO        Demo          de
MASTER_DATA Stammdaten    de
TASKS       Tasks         de
*/
@Entity(
    tableName = "categories",
    indices = [Index(value = ["category", "language"], unique = true)]
)
data class CategoryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val category: String,
    val title: String,
    val language: String = "en",
    val icon: String? = null,
    val color: String? = null
)


/* table: checklists */
@Entity(tableName = "checklists")
data class ChecklistEntity(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val language: String = "en", // NOT NULL
    val description: String = "",
    val category: String = "UVV",
    val icon: String?, // OPTIONAL
    val timestamp: Long = System.currentTimeMillis()
)

/* table: checklist_questions */
@Entity(
    tableName = "checklist_questions",
    foreignKeys = [
        ForeignKey(
            entity = ChecklistEntity::class,
            parentColumns = ["id"],
            childColumns = ["checklistid"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["checklistid"])
    ]
)
data class ChecklistQuestionEntity(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val checklistid: String,
    val sortno: Int = 0,
    val pos: String? = null,
    val title: String,
    val description: String?,
    val type: String,
    val options: String?,
    val required: Boolean = true,
    val minValue: Double? = null,
    val maxValue: Double? = null,
    val displayInOverview: String = "NO",
    val showInCharts: Boolean = true,
    val sortInOverview: String = "NONE",
    val timestamp: Long = System.currentTimeMillis()
)

/* table: checklist_submissions */
@Entity(
    tableName = "checklist_submissions",
    foreignKeys = [
        ForeignKey(
            entity = ChecklistEntity::class,
            parentColumns = ["id"],
            childColumns = ["checklistid"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["checklistid"])
    ]
)
data class ChecklistSubmissionEntity(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val checklistid: String,
    val status: String,
    val inspector: String?,
    val location: String? = null,
    val notes: String?,
    val date: String,
    val timestamp: Long = System.currentTimeMillis()
)

/* table: checklist_answers */
@Entity(
    tableName = "checklist_answers",
    foreignKeys = [
        ForeignKey(
            entity = ChecklistSubmissionEntity::class,
            parentColumns = ["id"],
            childColumns = ["submissionid"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = ChecklistQuestionEntity::class,
            parentColumns = ["id"],
            childColumns = ["questionid"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["submissionid"]),
        Index(value = ["questionid"])
    ]
)
data class ChecklistAnswerEntity(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val submissionid: String,
    val questionid: String,
    val value: String,
    val notes: String? = null,
    val imagePath: String? = null,
    val pictureSize: String = "medium",
    val documentPath: String? = null,
    val timestamp: Long = System.currentTimeMillis()
)
