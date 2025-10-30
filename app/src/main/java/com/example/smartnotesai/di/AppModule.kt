package com.example.smartnotesai.di

import android.content.Context
import androidx.room.Room
import com.example.smartnotesai.data.local.AppDatabase
import com.example.smartnotesai.data.local.NoteDao
import com.example.smartnotesai.data.remote.AIService
import com.example.smartnotesai.data.repository.NoteRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    // ✅ Provide Room Database
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext app: Context): AppDatabase =
        Room.databaseBuilder(
            app,
            AppDatabase::class.java,
            "note_db"
        ).fallbackToDestructiveMigration()
            .build()


    // ✅ Provide DAO
    @Provides
    fun provideNoteDao(db: AppDatabase): NoteDao = db.getNoteDao()

    // ✅ Provide Retrofit API Service
    @Provides
    @Singleton
    fun provideAIService(): AIService =
        Retrofit.Builder()
            .baseUrl("https://api.openai.com/v1/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(AIService::class.java)

    @Provides
    @Singleton
    fun getAPIKey(): String
    {
        return ""
    }


    // ✅ Provide Repository (your combined Room + API repository)
    @Provides
    @Singleton
    fun provideNoteRepository(
        aiService: AIService,
        dao: NoteDao
    ): NoteRepository = NoteRepository(aiService, dao)
}
