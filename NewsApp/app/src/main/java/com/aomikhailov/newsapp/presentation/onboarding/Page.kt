package com.aomikhailov.newsapp.presentation.onboarding

import androidx.annotation.DrawableRes
import com.aomikhailov.newsapp.R

data class Page(
    val title: String,
    val description: String,
    @DrawableRes val image: Int
)

val pages = listOf(
    Page(
        title = "Новости",
        description = "Самые актуальные новости в твоём телефоне!",
        image = R.drawable.ic_onboarding
    )
)


