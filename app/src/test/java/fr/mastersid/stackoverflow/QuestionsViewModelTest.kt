package fr.mastersid.stackoverflow

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import fr.mastersid.stackoverflow.domain.model.Question
import fr.mastersid.stackoverflow.domain.repository.QuestionsRepository
import fr.mastersid.stackoverflow.domain.repository.QuestionsResponse
import fr.mastersid.stackoverflow.ui.QuestionsViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class QuestionsViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private class FakeRepository : QuestionsRepository {
        override val questionsResponse = MutableSharedFlow<QuestionsResponse>()
        override suspend fun updateQuestionsInfo() = Unit
    }

    private val repository = FakeRepository()

    @Before
    fun setUp() = Dispatchers.setMain(UnconfinedTestDispatcher())

    @After
    fun tearDown() = Dispatchers.resetMain()

    @Test
    fun `chargement puis succes`() = runTest {
        val viewModel = QuestionsViewModel(repository)
        repository.questionsResponse.emit(QuestionsResponse.Pending)
        assertEquals(true, viewModel.isUpdating.value)

        val questions = listOf(Question(1, "Titre", 0))
        repository.questionsResponse.emit(QuestionsResponse.Success(questions))
        assertEquals(false, viewModel.isUpdating.value)
        assertEquals(questions, viewModel.questions.value)
    }

    @Test
    fun `une erreur garde la liste et peut etre effacee`() = runTest {
        val viewModel = QuestionsViewModel(repository)
        val questions = listOf(Question(1, "Titre", 0))
        repository.questionsResponse.emit(QuestionsResponse.Success(questions))
        repository.questionsResponse.emit(QuestionsResponse.Error("Network error"))
        assertEquals("Network error", viewModel.errorMessage.value)
        assertEquals(questions, viewModel.questions.value)

        viewModel.clearError()
        assertNull(viewModel.errorMessage.value)
    }
}
