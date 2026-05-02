package com.example.combustible.data

import androidx.room3.Database
import androidx.room3.RoomDatabase


@Database( entities = [ Precio::class], version = 1)
abstract class AppDatabase : RoomDatabase(){
    abstract fun  precioDao(): PrecioDao

}