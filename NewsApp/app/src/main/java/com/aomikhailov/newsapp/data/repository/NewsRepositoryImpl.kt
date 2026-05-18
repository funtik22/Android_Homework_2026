package com.aomikhailov.newsapp.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.aomikhailov.newsapp.data.remote.NewsApi
import com.aomikhailov.newsapp.data.remote.NewsPagingSource
import com.aomikhailov.newsapp.domain.model.Article
import com.aomikhailov.newsapp.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow

class NewsRepositoryImpl(
    private val newsApi: NewsApi
): NewsRepository {
    override fun getNews(languages: List<String>): Flow<PagingData<Article>> {
        return Pager(
            config = PagingConfig(pageSize = 10),
            pagingSourceFactory = {
                NewsPagingSource(
                    newsApi = newsApi,
                    languages = languages.joinToString(separator = ",")
                )
            }
        ).flow
    }

}
