package com.aomikhailov.weathersearch.screens

import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import com.aomikhailov.weathersearch.R
import com.aomikhailov.weathersearch.data.City
import com.aomikhailov.weathersearch.data.Duration

@Preview(showBackground = true)
@Composable
fun Background() {
    Image(painter = painterResource(id = R.drawable.weather_bg),
        contentDescription = "background",
        modifier = Modifier
            .fillMaxSize()
            .alpha(0.5f),
        contentScale = ContentScale.FillBounds)
}


@Preview
@Composable
fun MainScreen(){

    val context = LocalContext.current

    val selectedCity = remember { mutableStateOf(City.defaultCities[0]) }
    val selectedDuration = remember { mutableStateOf(Duration.defaultDurations[0]) }

    Background()
    Column(modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(32.dp, Alignment.CenterVertically)) {
        CityMenu(City.defaultCities, selectedCity)
        DurationChipGroup(items = Duration.defaultDurations, selectedDuration, onSelectChanged = {})
        SearchButton(onClick =
            {
                openGismeteo(context = context,selectedCity.value.id, selectedDuration.value.id)
            })
    }
}

fun openGismeteo(context: Context, city: String, duration: String){
    val url = "https://www.gismeteo.ru/${city}/${duration}/"
    val intent = Intent(Intent.ACTION_VIEW, url.toUri())
    if (intent.resolveActivity(context.packageManager) != null){
        context.startActivity(intent)
    } else {
        Toast.makeText(context, "Нет браузера для открытия ссылки", Toast.LENGTH_LONG).show()
    }
}


