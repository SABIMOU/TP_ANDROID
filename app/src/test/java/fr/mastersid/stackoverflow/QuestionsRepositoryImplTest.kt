package fr.mastersid.stackoverflow

import fr.mastersid.stackoverflow.data.QuestionsRepositoryImpl
import fr.mastersid.stackoverflow.data.local.StackDao
import fr.mastersid.stackoverflow.data.remote.StackWebservice
import fr.mastersid.stackoverflow.domain.model.Question
import fr.mastersid.stackoverflow.domain.repository.QuestionsResponse
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import java.io.IOException

@OptIn(ExperimentalCoroutinesApi::class)
class QuestionsRepositoryImplTest {

    private class FakeDao : StackDao {
        val table = MutableStateFlow<List<Question>>(emptyList())
        override suspend fun insertAll(list: List<Question>) { table.value = list }
        override fun getQuestionsFlow() = table
        override suspend fun deleteAll() { table.value = emptyList() }
    }

    private fun responses(webservice: StackWebservice): List<QuestionsResponse> {
        val received = mutableListOf<QuestionsResponse>()
        runTest {
            val repository = QuestionsRepositoryImpl(webservice, FakeDao())
            backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) {
                repository.questionsResponse.toList(received)
            }
            repository.updateQuestionsInfo()
        }
        return received
    }

    @Test
    fun `les questions telechargees passent par la base`() {
        val questions = listOf(Question(1, "Titre", 0))
        assertEquals(
            listOf(
                QuestionsResponse.Success(emptyList()),
                QuestionsResponse.Pending,
                QuestionsResponse.Success(questions)
            ),
            responses { questions }
        )
    }

    @Test
    fun `une coupure reseau donne une erreur et non un plantage`() {
        assertEquals(
            QuestionsResponse.Error("Network error"),
            responses { throw IOException() }.last()
        )
    }
}
