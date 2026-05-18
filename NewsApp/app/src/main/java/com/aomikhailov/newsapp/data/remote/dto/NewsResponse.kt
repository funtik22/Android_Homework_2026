package com.aomikhailov.newsapp.data.remote.dto

import com.aomikhailov.newsapp.domain.model.Article

data class NewsResponse(
    val articles: List<Article>,
    val status: String,
    val totalResults: Int
)