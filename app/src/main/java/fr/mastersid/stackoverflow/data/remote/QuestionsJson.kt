package fr.mastersid.stackoverflow.data.remote

/**
 * TP3 : Data classes pour la désérialisation JSON de l'API StackExchange
 */
data class QuestionsListJson(
    val items: List<QuestionJson>
)

data class QuestionJson(
    val question_id: Int,
    val title: String,
    val answer_count: Int,
    val body: String? = null,
    val link: String? = null,
    val last_activity_date: Long = 0L
)
