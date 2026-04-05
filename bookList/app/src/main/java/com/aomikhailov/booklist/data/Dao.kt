package com.aomikhailov.booklist.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface Dao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItem(book: Book)
    @Delete
    suspend fun deleteItem(book: Book)
    @Query("SELECT * FROM book")
    fun getAllItems(): Flow<List<Book>>
}