/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.data.repository

import com.pobvol.mychecks.data.local.ChecklistQuestionEntity
import kotlinx.coroutines.flow.Flow

interface ChecklistQuestionRepository {

    fun getAllChecklistQuestions(): Flow<List<ChecklistQuestionEntity>>
    suspend fun getChecklistQuestionById(id: String): ChecklistQuestionEntity?
    fun getChecklistQuestionsByChecklistId(checklistid: String): Flow<List<ChecklistQuestionEntity>>
    suspend fun getQuestionsListByChecklistId(checklistid: String): List<ChecklistQuestionEntity>
    suspend fun insertChecklistQuestion(question: ChecklistQuestionEntity): Long
    suspend fun insertChecklistQuestions(questions: List<ChecklistQuestionEntity>)
    suspend fun updateChecklistQuestion(question: ChecklistQuestionEntity)
    suspend fun updateChecklistQuestions(questions: List<ChecklistQuestionEntity>)
    suspend fun deleteChecklistQuestion(question: ChecklistQuestionEntity)

}
