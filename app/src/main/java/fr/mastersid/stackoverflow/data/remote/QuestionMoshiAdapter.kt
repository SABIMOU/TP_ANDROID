package fr.mastersid.stackoverflow.data.remote

import com.squareup.moshi.FromJson
import com.squareup.moshi.ToJson
import fr.mastersid.stackoverflow.domain.model.Question
import org.jsoup.Jsoup

/**
 * TP3 : Adapter Moshi pour convertir la réponse JSON en List<Question>
 */
class QuestionMoshiAdapter {

    @FromJson
    fun fromJson(listJson: QuestionsListJson): List<Question> {
        return listJson.items.map { item ->
            Question(
                id = item.question_id,
                title = Jsoup.parse(item.title).text(),
                answerCount = item.answer_count,
                body = item.body?.let { Jsoup.parse(it).text() } ?: "",
                link = item.link ?: "",
                lastActivityDate = item.last_activity_date
            )
        }
    }

    @ToJson
    fun toJson(list: List<Question>): QuestionsListJson {
        return QuestionsListJson(
            list.map { q ->
                QuestionJson(
                    question_id = q.id,
                    title = q.title,
                    answer_count = q.answerCount,
                    body = q.body,
                    link = q.link,
                    last_activity_date = q.lastActivityDate
                )
            }
        )
    }
}
