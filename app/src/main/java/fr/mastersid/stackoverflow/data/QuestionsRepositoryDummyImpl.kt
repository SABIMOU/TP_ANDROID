package fr.mastersid.stackoverflow.data

import fr.mastersid.stackoverflow.domain.model.Question
import fr.mastersid.stackoverflow.domain.repository.QuestionsRepository
import fr.mastersid.stackoverflow.domain.repository.QuestionsResponse
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import javax.inject.Inject

/**
 * TP2 : Implémentation stupide du repository (sans webservice)
 * Utilisée pour tester l'architecture MVVM avant le TP3
 * Remplacée par QuestionsRepositoryImpl au TP3
 */
class QuestionsRepositoryDummyImpl @Inject constructor() : QuestionsRepository {

    override val questionsResponse = MutableSharedFlow<QuestionsResponse>()

    override suspend fun updateQuestionsInfo() {
        questionsResponse.emit(QuestionsResponse.Pending)
        delay(5000)
        questionsResponse.emit(
            QuestionsResponse.Success(
                listOf(
                    Question(1, "How to use Jetpack Compose with MVVM?", (0..5).random()),
                    Question(2, "What is the difference between Flow and LiveData?", (0..5).random()),
                    Question(3, "Room database with coroutines best practices", (0..5).random()),
                    Question(4, "Hilt dependency injection in Android", (0..5).random()),
                    Question(5, "How to handle network errors in Retrofit?", 0),
                )
            )
        )
    }
}
