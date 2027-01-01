/*
 *  Copyright © Volker Pobloth, pobvol Software Services. Developed with Google Android Studio and Gemini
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
