package com.aomikhailov.booklist.ui

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.aomikhailov.booklist.MainViewModel

@Composable
fun MainScreen(
    mainViewModel: MainViewModel = viewModel(factory = MainViewModel.factory)
) {
    val itemsList = mainViewModel.itemsList.collectAsState(initial = emptyList())
    val context = LocalContext.current
    Column(modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(start = 5.dp, top = 25.dp)) {
        Row(modifier = Modifier
            .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically){
            Column(modifier = Modifier.weight(1f)) {
                TextField(
                    modifier = Modifier.fillMaxWidth(),
                    value = mainViewModel.bookName.value,
                    onValueChange = {mainViewModel.bookName.value = it},
                    label = { Text(text = "Название")})
                TextField(
                    modifier = Modifier.fillMaxWidth(),
                    value = mainViewModel.authorName.value,
                    onValueChange = {mainViewModel.authorName.value = it},
                    label = { Text(text = "ФИ автора")})
            }
            IconButton( onClick = {
                if (!mainViewModel.bookName.value.isEmpty() && !mainViewModel.authorName.value.isEmpty()) {
                    mainViewModel.insertItem()
                }else {
                    Toast.makeText(context,"Заполните поля", Toast.LENGTH_LONG).show()
                }
            }) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Add")
            }
        }
        Spacer(modifier = Modifier.height(5.dp))
        LazyColumn(modifier = Modifier.fillMaxWidth()) {
            items(itemsList.value){ item ->
                ListItem(item,
                    onClickInsert = {
                    mainViewModel.book = it
                    mainViewModel.bookName.value = it.name
                    mainViewModel.authorName.value = it.authorName
                },
                    onClickDelete = {
                        mainViewModel.deleteItem(it)
                    },
                    onClickCheckBox = { book, isChecked ->
                        mainViewModel.updateStatus(book, isChecked)
                    }
                )
            }
        }
    }
}