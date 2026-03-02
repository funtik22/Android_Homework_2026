package com.aomikhailov.weathersearch.data

data class Duration(
    val id: String,
    val name: String
){
    companion object{
        val defaultDurations = listOf(
            Duration("now", "Сейчас"),
            Duration("tomorrow", "Завтра"),
            Duration("3-days", "3 дня"),
            Duration("10-days", "10 дней"),
        )
    }
}