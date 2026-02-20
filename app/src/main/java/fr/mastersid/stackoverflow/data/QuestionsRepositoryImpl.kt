package fr.mastersid.stackoverflow.data

import fr.mastersid.stackoverflow.data.local.StackDao
import fr.mastersid.stackoverflow.data.remote.StackWebservice
import fr.mastersid.stackoverflow.domain.repository.QuestionsRepository
import fr.mastersid.stackoverflow.domain.repository.QuestionsResponse
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.merge
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

/**
 * TP3 : Implémentation avec Retrofit
 * TP4 : Ajout Room - single source of truth
 * TP5 : Gestion des erreurs IOException et HttpException
 */
@Singleton
class QuestionsRepositoryImpl @Inject constructor(
    private val webservice: StackWebservice,
    private val dao: StackDao
) : QuestionsRepository {

    private val pendingFlow = MutableSharedFlow<QuestionsResponse>()

    // TP4 : fusion du flux pending et du flux Room
    override val questionsResponse = listOf(
        pendingFlow,
        dao.getQuestionsFlow().map { list -> QuestionsResponse.Success(list) }
    ).merge()

    override suspend fun updateQuestionsInfo() {
        try {
            pendingFlow.emit(QuestionsResponse.Pending)
            val list = webservice.getQuestions()
            // TP4 : insertion en base de données (single source of truth)
            dao.insertAll(list)
        } catch (e: IOException) {
            // TP5 : erreur réseau (mode avion, pas de connexion)
            pendingFlow.emit(QuestionsResponse.Error("Network error"))
        } catch (e: HttpException) {
            // TP5 : erreur HTTP (mauvaise URL, 404, 500, etc.)
            pendingFlow.emit(QuestionsResponse.Error("Request error"))
        }
    }
}
