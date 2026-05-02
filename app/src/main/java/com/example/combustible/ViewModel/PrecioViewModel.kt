package com.example.combustible.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.combustible.data.Precio
import com.example.combustible.data.PrecioDao
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PrecioViewModel( private val dao: PrecioDao) : ViewModel(){
    private val  _lista = MutableStateFlow<List<Precio>>(emptyList())
    val lista: StateFlow<List<Precio>> = _lista
    fun carga(){
        viewModelScope.launch {
            _lista.value = dao.obtenerTodaS()
        }
    }
    fun guardar ( precio: Precio){
        viewModelScope.launch{
             dao.insertar(precio)
            carga()
        }
    }
}