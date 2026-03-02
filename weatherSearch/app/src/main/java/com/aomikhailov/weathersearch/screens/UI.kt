package com.aomikhailov.weathersearch.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aomikhailov.weathersearch.data.City
import com.aomikhailov.weathersearch.data.Duration

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CityMenu(cities: List<City>,
             selectedCity: MutableState<City>) {
    var expanded by remember { mutableStateOf(false) }
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = {
                expanded = !expanded
            }
        ) {
            TextField(
                value = selectedCity.value.name,
                onValueChange = {},
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier.menuAnchor(type = MenuAnchorType.PrimaryNotEditable)
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                cities.forEach { item ->
                    DropdownMenuItem(
                        text = { Text(text = item.name) },
                        onClick = {
                            selectedCity.value = item
                            expanded = false
                        }
                    )
                }
            }
        }
}

@Composable
fun DurationChipGroup(
    items: List<Duration>,
    selectedDuration: MutableState<Duration>,
    onSelectChanged : (Int) -> Unit = {}
){

    LazyRow(userScrollEnabled = true){

        items(items.size){ index: Int ->
            FilterChip(
                modifier = Modifier.padding(end = 6.dp),
                selected = selectedDuration.value.id == items[index].id,
                onClick = {
                    selectedDuration.value = items[index]
                    onSelectChanged(index)
                },
                label = { Text(items[index].name)}
            )
        }
    }
}

@Composable
fun SearchButton(onClick: () -> Unit){
    Button(onClick = { onClick() }){
        Text(text = "Узнать погоду")
    }
}

@Preview
@Composable
fun PreviewCityMenu() {
    CityMenu(
        cities = City.defaultCities,
        selectedCity = remember { mutableStateOf(City.defaultCities[0]) })
}

@Preview
@Composable
fun PreviewDurationChipGroup(){
    DurationChipGroup(items = Duration.defaultDurations, selectedDuration = remember { mutableStateOf(Duration.defaultDurations[0]) }, onSelectChanged = {})
}

@Preview
@Composable
fun PreviewSearchButton(){
    SearchButton(onClick = {})
}