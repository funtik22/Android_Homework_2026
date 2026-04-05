package com.aomikhailov.booklist

import android.app.Application
import com.aomikhailov.booklist.data.MainDB

class App : Application() {
    val database by lazy { MainDB.createDataBase(this) }
}