package com.aomikhailov.newsapp.di

import android.app.Application
import com.aomikhailov.newsapp.data.manager.LocalUserManagerImpl
import com.aomikhailov.newsapp.data.remote.NewsApi
import com.aomikhailov.newsapp.data.repository.NewsRepositoryImpl
import com.aomikhailov.newsapp.domain.manager.LocalUserManager
import com.aomikhailov.newsapp.domain.repository.NewsRepository
import com.aomikhailov.newsapp.domain.usecases.app_entry.AppEntryUseCases
import com.aomikhailov.newsapp.domain.usecases.app_entry.ReadAppEntry
import com.aomikhailov.newsapp.domain.usecases.app_entry.SaveAppEntry
import com.aomikhailov.newsapp.domain.usecases.news.GetNews
import com.aomikhailov.newsapp.domain.usecases.news.NewsUseCases
import com.aomikhailov.newsapp.util.Constants.BASE_URL
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideLocalUserManager(
        application: Application
    ): LocalUserManager = LocalUserManagerImpl(application)


    @Provides
    @Singleton
    fun provideAppEntryUseCases(
        localUserManager: LocalUserManager
    ) = AppEntryUseCases(
        readAppEntry = ReadAppEntry(localUserManager),
        saveAppEntry = SaveAppEntry(localUserManager)
    )

    @Provides
    @Singleton
    fun provideNewsApi(): NewsApi {
        val client = okhttp3.OkHttpClient.Builder()
            .addInterceptor { chain ->
                val request = chain.request()
                android.util.Log.d("API_URL", "URL: ${request.url}")
                chain.proceed(request)
            }
            .build()

        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
            .create(NewsApi::class.java)
    }

    @Provides
    @Singleton
    fun provideNewsRepository(
        newsApi: NewsApi
    ): NewsRepository = NewsRepositoryImpl(newsApi)

    @Provides
    @Singleton
    fun provideNewsUseCases(
        newsRepository: NewsRepository
    ): NewsUseCases{
        return NewsUseCases(
            getNews = GetNews(newsRepository)
        )
    }

}