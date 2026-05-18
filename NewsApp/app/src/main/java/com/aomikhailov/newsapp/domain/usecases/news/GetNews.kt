package com.aomikhailov.newsapp.domain.usecases.news

import androidx.paging.PagingData
import com.aomikhailov.newsapp.domain.model.Article
import com.aomikhailov.newsapp.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow

class GetNews (
    private val newsRepository: NewsRepository
){
    operator fun invoke(languages: List<String>): Flow<PagingData<Article>>{
        return newsRepository.getNews(languages = languages)
    }
}