package com.aomikhailov.newsapp.domain.repository

import androidx.paging.PagingData
import com.aomikhailov.newsapp.domain.model.Article
import kotlinx.coroutines.flow.Flow

interface NewsRepository {

    fun getNews(languages: List<String>): Flow<PagingData<Article>>

}