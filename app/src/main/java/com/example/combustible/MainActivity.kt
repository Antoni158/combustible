package com.example.combustible

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppCombustible()
        }
    }
}

/* 🎨 COLORES */
val VerdeOscuro = Color(0xFF0F3D2E)
val VerdeAccent = Color(0xFF38A169)
val Fondo = Color(0xFFF1F5F4)

/* 📊 MODELO */
data class Precio(val tipo: String, val precio: String, val fecha: String)

/* 🚀 APP */
@Composable
fun AppCombustible() {

    var pantalla by remember { mutableStateOf("home") }

    val lista = remember {
        mutableStateListOf(
            Precio("Regular", "Q31.90", "30 abril 2026"),
            Precio("Super", "Q34.50", "29 abril 2026"),
            Precio("Diesel", "Q31.05", "28 abril 2026")
        )
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { pantalla = "add" },
                containerColor = VerdeAccent
            ) {
                Icon(Icons.Default.Add, contentDescription = "Agregar")
            }
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = pantalla == "home",
                    onClick = { pantalla = "home" },
                    icon = { Icon(Icons.Default.Home, "Inicio") },
                    label = { Text("Inicio") }
                )
                NavigationBarItem(
                    selected = pantalla == "historial",
                    onClick = { pantalla = "historial" },
                    icon = { Icon(Icons.Default.History, "Historial") },
                    label = { Text("Historial") }
                )
            }
        },
        containerColor = Fondo
    ) { padding ->

        when (pantalla) {
            "home" -> HomeScreen(lista, Modifier.padding(padding))
            "historial" -> HistorialScreen(lista, Modifier.padding(padding))
            "add" -> AddScreen(lista, onBack = { pantalla = "home" }, Modifier.padding(padding))
        }
    }
}

/* 🏠 HOME */
@Composable
fun HomeScreen(lista: List<Precio>, modifier: Modifier = Modifier) {

    Column(modifier = modifier.padding(16.dp)) {

        Text("Combustible GT",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = VerdeOscuro)

        Spacer(modifier = Modifier.height(16.dp))

        val tipos = listOf("Regular", "Super", "Diesel")

        tipos.forEach { tipo ->
            val ultimo = lista.firstOrNull { it.tipo == tipo }

            CombustibleCard(tipo, ultimo?.precio ?: "--")
        }
    }
}

/* ➕ NUEVO PRECIO */
@Composable
fun AddScreen(
    lista: MutableList<Precio>,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {

    var tipo by remember { mutableStateOf("Regular") }
    var precio by remember { mutableStateOf("") }

    Column(modifier = modifier.padding(16.dp)) {

        Text("Nuevo precio",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(10.dp))

        Text("Tipo de combustible")

        Row {
            listOf("Regular", "Super", "Diesel").forEach {
                Button(
                    onClick = { tipo = it },
                    modifier = Modifier.padding(4.dp)
                ) {
                    Text(it)
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = precio,
            onValueChange = { precio = it },
            label = { Text("Precio Q") }
        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {
                if (precio.isNotEmpty()) {
                    lista.add(0, Precio(tipo, "Q$precio", "Hoy"))
                    onBack()
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = VerdeAccent)
        ) {
            Text("Guardar precio")
        }
    }
}

/* 📜 HISTORIAL */
@Composable
fun HistorialScreen(lista: List<Precio>, modifier: Modifier = Modifier) {

    Column(modifier = modifier.padding(16.dp)) {

        Text("Historial",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold)

        LazyColumn {
            items(lista) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(6.dp),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(item.tipo, fontWeight = FontWeight.Bold)
                        Text(item.precio, color = VerdeAccent)
                        Text(item.fecha, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

/* 🧩 TARJETA */
@Composable
fun CombustibleCard(tipo: String, precio: String) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(tipo, fontSize = 18.sp)

            Text(
                precio,
                fontSize = 18.sp,
                color = VerdeAccent,
                fontWeight = FontWeight.Bold
            )
        }
    }
}