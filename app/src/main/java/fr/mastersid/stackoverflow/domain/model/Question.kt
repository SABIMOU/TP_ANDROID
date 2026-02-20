package fr.mastersid.stackoverflow.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * TP1 : Data class Question
 * TP4 : Annotée @Entity pour Room
 */
@Entity(tableName = "question_table")
data class Question(
    @PrimaryKey val id: Int,
    val title: String,
    val answerCount: Int,
    val body: String = "",
    val link: String = "",
    val lastActivityDate: Long = 0L
)
