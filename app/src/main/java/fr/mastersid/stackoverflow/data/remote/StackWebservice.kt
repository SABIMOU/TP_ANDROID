package fr.mastersid.stackoverflow.data.remote

import fr.mastersid.stackoverflow.domain.model.Question
import retrofit2.http.GET

/**
 * TP3 : Interface Retrofit pour l'API StackExchange
 * URL de base : https://api.stackexchange.com/2.3/
 * Pour récupérer le body, ajouter le paramètre filter=withbody
 */
fun interface StackWebservice {
    @GET("questions?pagesize=20&order=desc&sort=activity&site=stackoverflow")
    suspend fun getQuestions(): List<Question>
}
