/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.data.repository

import com.pobvol.mychecks.data.local.ChecklistQuestionDAO
import com.pobvol.mychecks.data.local.ChecklistQuestionEntity
import kotlinx.coroutines.flow.Flow

class ChecklistQuestionRepositoryImpl(
    private val checklistquestionDao: ChecklistQuestionDAO
) : ChecklistQuestionRepository {
    override fun getAllChecklistQuestions(): Flow<List<ChecklistQuestionEntity>> = checklistquestionDao.getAllChecklistQuestions()
    override suspend fun getChecklistQuestionById(id: String): ChecklistQuestionEntity? =
        checklistquestionDao.getChecklistQuestionById(id)

    override fun getChecklistQuestionsByChecklistId(checklistid: String): Flow<List<ChecklistQuestionEntity>> =
        checklistquestionDao.getChecklistQuestionsByChecklistId(checklistid)
    override suspend fun getQuestionsListByChecklistId(checklistid: String): List<ChecklistQuestionEntity> =
        checklistquestionDao.getQuestionsListByChecklistId(checklistid)
    override suspend fun insertChecklistQuestion(question: ChecklistQuestionEntity): Long = checklistquestionDao.insertChecklistQuestion(question)
    override suspend fun insertChecklistQuestions(questions: List<ChecklistQuestionEntity>) =
        checklistquestionDao.insertChecklistQuestions(questions)
    override suspend fun updateChecklistQuestion(question: ChecklistQuestionEntity) = checklistquestionDao.updateChecklistQuestion(question)
    override suspend fun updateChecklistQuestions(questions: List<ChecklistQuestionEntity>) =
        checklistquestionDao.updateChecklistQuestions(questions)
    override suspend fun deleteChecklistQuestion(question: ChecklistQuestionEntity) = checklistquestionDao.deleteChecklistQuestion(question)
}
