package com.example.combustible.data



import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.Query

@Dao
interface PrecioDao {
    @Insert
    suspend fun  insertar( precio : Precio)
    @Query(" SELECT * FROM precios ORDER BY id DESC")
    suspend fun  obtenerTodaS(): List<Precio>
    @Query( " SELECT * FROM precios WERE tipo = : tipo ORDER BY id DESC LIMIT 1")
    suspend fun  ultimoPrecio(tipo: String): Precio?

}