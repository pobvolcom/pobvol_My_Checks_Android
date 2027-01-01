/*
 *  Copyright © Volker Pobloth, pobvol Software Services. Developed with Google Android Studio and Gemini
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
