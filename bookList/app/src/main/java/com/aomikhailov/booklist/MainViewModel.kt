package com.aomikhailov.booklist

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.aomikhailov.booklist.data.Book
import com.aomikhailov.booklist.data.MainDB
import kotlinx.coroutines.launch

class MainViewModel(val database: MainDB) : ViewModel() {
    val itemsList = database.dao.getAllItems()

    val bookName = mutableStateOf("")
    val authorName = mutableStateOf("")
    var book: Book? = null

    fun insertItem() = viewModelScope.launch {
        val insertBook = book?.copy(name = bookName.value, authorName = authorName.value) ?:
                            Book(name = bookName.value, authorName = authorName.value, isRead = false)
        database.dao.insertItem(insertBook)
        book = null
        bookName.value = ""
        authorName.value = ""
    }

    fun deleteItem(item: Book) = viewModelScope.launch {
        database.dao.deleteItem(item)
    }

    fun updateStatus(item: Book, isRead: Boolean) = viewModelScope.launch{
        val insertBook = item.copy(isRead = isRead)
        database.dao.insertItem(insertBook)
    }

    companion object{
        val factory: ViewModelProvider.Factory = object : ViewModelProvider.Factory{
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(
                modelClass: Class<T>,
                extras: CreationExtras
            ): T {
                val database = (checkNotNull(extras[APPLICATION_KEY]) as App).database
                return MainViewModel(database) as T
            }
        }
    }
}