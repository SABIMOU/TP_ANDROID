package fr.mastersid.stackoverflow.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import fr.mastersid.stackoverflow.domain.model.Question

/**
 * TP4 : Base de données Room
 */
@Database(
    entities = [Question::class],
    version = 1,
    exportSchema = false
)
abstract class StackDatabase : RoomDatabase() {
    abstract fun stackDao(): StackDao
}
