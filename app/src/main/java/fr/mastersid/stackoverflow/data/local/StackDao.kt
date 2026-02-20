package fr.mastersid.stackoverflow.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import fr.mastersid.stackoverflow.domain.model.Question
import kotlinx.coroutines.flow.Flow

/**
 * TP4 : Data Access Object pour Room
 */
@Dao
interface StackDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(list: List<Question>)

    @Query("SELECT * FROM question_table ORDER BY lastActivityDate DESC")
    fun getQuestionsFlow(): Flow<List<Question>>

    @Query("DELETE FROM question_table")
    suspend fun deleteAll()
}
