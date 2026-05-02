package com.example.combustible.data

import androidx.room3.Entity
import androidx.room3.PrimaryKey


@Entity(tableName = " precios")
data class Precio(
    @PrimaryKey(autoGenerate = true) val id:Int = 0,
    val tipo: String,
    val precio: Double,
    val fecha: String,
    val nota: String? = null
)