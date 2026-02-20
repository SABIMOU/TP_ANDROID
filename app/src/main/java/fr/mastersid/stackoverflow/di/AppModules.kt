package fr.mastersid.stackoverflow.di

import android.content.Context
import androidx.room.Room
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import fr.mastersid.stackoverflow.data.QuestionsRepositoryImpl
import fr.mastersid.stackoverflow.data.local.StackDao
import fr.mastersid.stackoverflow.data.local.StackDatabase
import fr.mastersid.stackoverflow.data.remote.QuestionMoshiAdapter
import fr.mastersid.stackoverflow.data.remote.StackWebservice
import fr.mastersid.stackoverflow.domain.repository.QuestionsRepository
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Singleton

private const val BASE_URL = "https://api.stackexchange.com/2.3/"

// ============================================================
// TP3 : Module Retrofit + Moshi
// ============================================================
@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    fun provideMoshi(): Moshi {
        return Moshi.Builder()
            .add(KotlinJsonAdapterFactory())
            .add(QuestionMoshiAdapter())
            .build()
    }

    @Provides
    fun provideRetrofit(moshi: Moshi): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
    }

    @Provides
    fun provideStackWebservice(retrofit: Retrofit): StackWebservice {
        return retrofit.create(StackWebservice::class.java)
    }
}

// ============================================================
// TP4 : Module Room
// ============================================================
@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideStackDatabase(@ApplicationContext context: Context): StackDatabase {
        return Room.databaseBuilder(
            context,
            StackDatabase::class.java,
            "stack_database"
        ).build()
    }

    @Provides
    fun provideStackDao(db: StackDatabase): StackDao {
        return db.stackDao()
    }
}

// ============================================================
// TP2/TP3/TP4 : Module Repository
// Pour passer du dummy au réel :
//   - TP2 : utiliser QuestionsRepositoryDummyImpl
//   - TP3+ : utiliser QuestionsRepositoryImpl
// ============================================================
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindQuestionsRepository(
        impl: QuestionsRepositoryImpl   // <-- changer en QuestionsRepositoryDummyImpl pour TP2
    ): QuestionsRepository
}
