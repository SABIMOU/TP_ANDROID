package fr.mastersid.stackoverflow

import fr.mastersid.stackoverflow.di.NetworkModule
import com.squareup.moshi.Types
import fr.mastersid.stackoverflow.domain.model.Question
import org.junit.Assert.assertEquals
import org.junit.Test

class QuestionMoshiAdapterTest {

    private val adapter = NetworkModule.provideMoshi().adapter<List<Question>>(
        Types.newParameterizedType(List::class.java, Question::class.java)
    )

    @Test
    fun `la reponse StackExchange devient une liste de questions sans HTML`() {
        val questions = adapter.fromJson(
            """{"items":[{"question_id":42,"title":"Why &quot;val&quot; &amp; not &#39;var&#39;?",
               "answer_count":3,"body":"<p>Hello <b>world</b></p>","link":"https://so/42",
               "last_activity_date":1700000000,"champ_inconnu":true}],"has_more":true}"""
        )
        assertEquals(
            listOf(Question(42, "Why \"val\" & not 'var'?", 3, "Hello world", "https://so/42", 1700000000)),
            questions
        )
    }

    @Test
    fun `les champs facultatifs absents ont une valeur par defaut`() {
        val question = adapter.fromJson("""{"items":[{"question_id":1,"title":"T","answer_count":0}]}""")!!.single()
        assertEquals("", question.body)
        assertEquals(0L, question.lastActivityDate)
    }
}
