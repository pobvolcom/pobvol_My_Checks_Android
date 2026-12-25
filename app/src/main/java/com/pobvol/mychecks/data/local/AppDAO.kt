/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface RecordDAO {

    /* table: records */
    @Query("SELECT * FROM records ORDER BY timestamp DESC")
    fun getAllRecords(): Flow<List<RecordEntity>>

    @Query("SELECT * FROM records WHERE id = :id")
    suspend fun getRecordById(id: Int): RecordEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecord(record: RecordEntity): Long

    @Update
    suspend fun updateRecord(record: RecordEntity)

    @Delete
    suspend fun deleteRecord(record: RecordEntity)
}

@Dao
interface DeviceDAO {
    @Query("SELECT * FROM device ORDER BY id ASC")
    fun getDeviceId(): Flow<List<DeviceEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDevice(device: DeviceEntity): Long
}

@Dao
interface LanguageDAO {

    @Query("SELECT * FROM languages ORDER BY language ASC")
    fun getAllLanguages(): Flow<List<LanguageEntity>>

    @Query("SELECT * FROM languages WHERE language = :lang")
    suspend fun getLanguageByLang(lang: String): LanguageEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLanguage(language: LanguageEntity): Long

}

@Dao
interface AnswerTypeDAO {

    @Query("SELECT * FROM answer_types ORDER BY type ASC")
    fun getAllAnswerTypes(): Flow<List<AnswerTypeEntity>>

    @Query("SELECT * FROM answer_types WHERE type = :type")
    suspend fun getAnswerType(type: String): AnswerTypeEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAnswerType(answertype: AnswerTypeEntity): Long

}

@Dao
interface TextBlockDAO {

    @Query("SELECT * FROM text_blocks ORDER BY sortno ASC")
    fun getAllTextBlocks(): Flow<List<TextBlockEntity>>

    @Query("SELECT * FROM text_blocks WHERE id = :id")
    suspend fun getTextBlockById(id: Int): TextBlockEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTextBlock(textblock: TextBlockEntity): Long

    @Update
    suspend fun updateTextBlock(textblock: TextBlockEntity)

    @Delete
    suspend fun deleteTextBlock(textblock: TextBlockEntity)

}

@Dao
interface CategoryDAO {

    @Query("SELECT * FROM categories ORDER BY title COLLATE NOCASE ASC")
    fun getAllCategories(): Flow<List<CategoryEntity>>

    @Query("SELECT * FROM categories WHERE LOWER(language) = LOWER(:language) ORDER BY title COLLATE NOCASE ASC")
    fun getCategoriesByLanguage(language: String): Flow<List<CategoryEntity>>

    @Query("SELECT * FROM categories WHERE category = :category AND LOWER(language) = LOWER(:language) LIMIT 1")
    suspend fun getCategory(category: String, language: String): CategoryEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCategory(category: CategoryEntity): Long

    @Delete
    suspend fun deleteCategory(category: CategoryEntity)

    @Query("DELETE FROM categories WHERE id = :id OR ((category = :name OR title = :name) AND LOWER(language) = LOWER(:language))")
    suspend fun deleteCategoryByName(id: Int, name: String, language: String)

}

@Dao
interface ChecklistDAO {

    @Query("SELECT * FROM checklists ORDER BY title ASC")
    fun getAllChecklists(): Flow<List<ChecklistEntity>>

    @Query("SELECT * FROM checklists WHERE id = :id")
    suspend fun getChecklistById(id: String): ChecklistEntity?

    @Upsert
    suspend fun insertChecklist(checklist: ChecklistEntity): Long

    @Update
    suspend fun updateChecklist(checklist: ChecklistEntity)

    @Delete
    suspend fun deleteChecklist(checklist: ChecklistEntity)

}

@Dao
interface ChecklistQuestionDAO {

    @Query("SELECT * FROM checklist_questions ORDER BY sortno ASC, id ASC")
    fun getAllChecklistQuestions(): Flow<List<ChecklistQuestionEntity>>

    @Query("SELECT * FROM checklist_questions WHERE id = :id")
    suspend fun getChecklistQuestionById(id: String): ChecklistQuestionEntity?

    @Query("SELECT * FROM checklist_questions WHERE checklistid = :checklistid ORDER BY sortno ASC, id ASC")
    fun getChecklistQuestionsByChecklistId(checklistid: String): Flow<List<ChecklistQuestionEntity>>

    @Query("SELECT * FROM checklist_questions WHERE checklistid = :checklistid ORDER BY sortno ASC, id ASC")
    suspend fun getQuestionsListByChecklistId(checklistid: String): List<ChecklistQuestionEntity>

    @Upsert
    suspend fun insertChecklistQuestion(question: ChecklistQuestionEntity): Long

    @Upsert
    suspend fun insertChecklistQuestions(questions: List<ChecklistQuestionEntity>)

    @Update
    suspend fun updateChecklistQuestion(question: ChecklistQuestionEntity)

    @Update
    suspend fun updateChecklistQuestions(questions: List<ChecklistQuestionEntity>)

    @Delete
    suspend fun deleteChecklistQuestion(question: ChecklistQuestionEntity)

}

@Dao
interface ChecklistSubmissionDAO {

    @Query("SELECT * FROM checklist_submissions ORDER BY timestamp DESC")
    fun getAllChecklistSubmissions(): Flow<List<ChecklistSubmissionEntity>>

    @Query("SELECT * FROM checklist_submissions WHERE id = :id")
    suspend fun getChecklistSubmissionById(id: String): ChecklistSubmissionEntity?

    @Query("SELECT * FROM checklist_submissions WHERE checklistid = :checklistid")
    suspend fun getChecklistSubmissionsByChecklistId(checklistid: String): ChecklistSubmissionEntity?

    @Upsert
    suspend fun insertChecklistSubmission(submission: ChecklistSubmissionEntity): Long

    @Update
    suspend fun updateChecklistSubmission(submission: ChecklistSubmissionEntity)

    @Delete
    suspend fun deleteChecklistSubmission(submission: ChecklistSubmissionEntity)

}

@Dao
interface ChecklistAnswerDAO {

    @Query("SELECT * FROM checklist_answers ORDER BY timestamp DESC")
    fun getAllChecklistAnswers(): Flow<List<ChecklistAnswerEntity>>

    @Query("SELECT * FROM checklist_answers WHERE id = :id")
    suspend fun getChecklistAnswerById(id: String): ChecklistAnswerEntity?

    @Query("SELECT * FROM checklist_answers WHERE questionid = :questionid")
    suspend fun getChecklistAnswerByQuestionId(questionid: String): ChecklistAnswerEntity?

    @Query("SELECT * FROM checklist_answers WHERE submissionid = :submissionid")
    suspend fun getChecklistAnswersBySubmissionId(submissionid: String): ChecklistAnswerEntity?

    @Query("SELECT * FROM checklist_answers WHERE submissionid = :submissionid")
    suspend fun getChecklistAnswersListBySubmissionId(submissionid: String): List<ChecklistAnswerEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChecklistAnswer(answer: ChecklistAnswerEntity): Long

    @Update
    suspend fun updateChecklistAnswer(answer: ChecklistAnswerEntity)

    @Delete
    suspend fun deleteChecklistAnswer(answer: ChecklistAnswerEntity)

}
