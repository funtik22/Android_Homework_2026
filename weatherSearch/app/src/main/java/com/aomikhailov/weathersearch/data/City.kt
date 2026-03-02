package com.aomikhailov.weathersearch.data

data class City(
    val id: String,
    val name: String
){
    companion object {
        val defaultCities = listOf(
            City("weather-nizhny-novgorod-4355", "Нижний Новгород"),
            City("weather-izhevsk-4508", "Ижевск"),
            City("weather-moscow-4368", "Москва")
        )
    }
}


