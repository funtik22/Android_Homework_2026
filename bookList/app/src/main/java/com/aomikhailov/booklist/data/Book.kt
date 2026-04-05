package com.aomikhailov.booklist.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "book")
data class Book(
    @PrimaryKey(autoGenerate = true)
    val id: Int? = null,
    val name: String,
    @ColumnInfo(name = "author_name")
    val authorName: String,
    @ColumnInfo(name = "is_read")
    val isRead: Boolean
)
