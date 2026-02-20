package fr.mastersid.stackoverflow.domain.repository

import fr.mastersid.stackoverflow.domain.model.Question

/**
 * TP2 : Sealed interface pour les réponses du repository
 * TP5 : Ajout de la modalité Error
 */
sealed interface QuestionsResponse {
    data object Pending : QuestionsResponse

    @JvmInline
    value class Success(val list: List<Question>) : QuestionsResponse

    data class Error(val message: String) : QuestionsResponse
}
