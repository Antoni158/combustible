package com.example.combustible.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardDefaults.cardColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.room3.util.TableInfo
import com.example.combustible.ViewModel.PrecioViewModel

@Composable
fun HomeScreen ( viewModel: PrecioViewModel){
    val lista by viewModel.lista.collectAsState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(fondo)
            .padding(16.dp)
    ) {
        Text (
            "Combustible GT",
            fontSize = 22.sp,

            color = VerdeOscuro
        )
        Spacer( modifier = Modifier.height(16.dp))
        val tipos = listOf("Regular, Super, Dieseel")
        tipos.forEach {tipo->
            val ultimo = lista.firstOrNull({ it.tipo == tipo })
            Card(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(vertical = 6.dp),
                colors = cardColors( containerColor = Color.White)

            ){
                Row (
                        modifier = Modifier.padding(6.dp),
                               horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(tipo, fontSize = 18.sp)
                    Text("Q${ultimo?.precio ?: "--"}",
                        color = VerdeAccent,
                        fontWeight = FontWeight.Bold
                    )
                }

            }
        }
    }
}