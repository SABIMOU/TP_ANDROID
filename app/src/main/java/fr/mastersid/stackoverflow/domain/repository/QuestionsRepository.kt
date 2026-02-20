package fr.mastersid.stackoverflow.domain.repository

import kotlinx.coroutines.flow.Flow

/**
 * TP2 : Interface du repository
 */
interface QuestionsRepository {
    val questionsResponse: Flow<QuestionsResponse>
    suspend fun updateQuestionsInfo()
}
