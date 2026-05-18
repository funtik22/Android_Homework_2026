package com.aomikhailov.newsapp.data.remote

import com.aomikhailov.newsapp.data.remote.dto.NewsResponse
import com.aomikhailov.newsapp.util.Constants.API_KEY
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApi {

    @GET("everything")
    suspend fun getNews(
        @Query("page") page: Int,
        @Query("language") languages: String,
        @Query("q") query: String = "news",
        @Query("apiKey") apiKey: String = API_KEY
    ): NewsResponse

}