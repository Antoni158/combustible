package com.example.combustible.ui.theme

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.combustible.ViewModel.PrecioViewModel


@Composable
fun HistorialScreen(viewModel: PrecioViewModel) {

    val lista by viewModel.lista.collectAsState()

    LazyColumn {
        items(lista) { item ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Text(item.tipo, fontWeight = FontWeight.Bold)
                    Text("Q${item.precio}")
                    Text(item.fecha)
                }
            }
        }
    }
}