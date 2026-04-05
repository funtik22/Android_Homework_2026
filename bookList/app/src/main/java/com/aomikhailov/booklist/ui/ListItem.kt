package com.aomikhailov.booklist.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.aomikhailov.booklist.data.Book

@Composable
fun ListItem(item: Book,
             onClickInsert: (Book) -> Unit,
             onClickDelete: (Book) -> Unit,
             onClickCheckBox: (Book, Boolean) -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()
        .padding(5.dp)
        .clickable {
            onClickInsert(item)
        },
        ) {
        Row(modifier = Modifier
            .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically){
            Column(modifier = Modifier.weight(1f).padding(10.dp)) {

                Text(text = item.name, modifier = Modifier.fillMaxWidth(), style = if (item.isRead) {
                    TextStyle(textDecoration = TextDecoration.LineThrough)
                } else {
                    LocalTextStyle.current
                }
                )
                Text(text = item.authorName)
            }
            IconButton( onClick = {onClickDelete(item)}) {
                Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete")
            }
            Checkbox(checked = item.isRead, onCheckedChange = {
                onClickCheckBox(item, it)
            })
        }
    }
}