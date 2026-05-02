package com.example.combustible.ui.theme

import com.example.combustible.data.Precio
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AddScreen(
    lista: MutableList<Precio>,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {

    var tipo by remember { mutableStateOf("Regular") }
    var precioInput by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    Column(modifier = modifier.padding(16.dp)) {

        Text(
            "Nuevo precio",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        // 🔥 INDICADOR DE SELECCIÓN
        Text(
            text = "Estás modificando: $tipo",
            color = VerdeAccent,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text("Tipo de combustible")

        Row {
            listOf("Regular", "Super", "Diesel").forEach { opcion ->

                val seleccionado = tipo == opcion

                Button(
                    onClick = { tipo = opcion },
                    modifier = Modifier.padding(4.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (tipo == opcion) VerdeAccent else Color.LightGray,
                        contentColor = Color.White
                    )
                ) {

                    Text(
                        opcion,
                        color = Color.White,
                        fontWeight = if (seleccionado) FontWeight.Bold else FontWeight.Normal
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = precioInput,
            onValueChange = { input ->

                // 🔒 SOLO NÚMEROS Y UN PUNTO
                if (input.matches(Regex("^\\d*\\.?\\d*\$"))) {
                    precioInput = input
                    error = ""
                } else {
                    error = "❌ Solo se permiten números"
                }
            },
            label = { Text("Precio Q") },
            isError = error.isNotEmpty(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        if (error.isNotEmpty()) {
            Text(
                text = error,
                color = Color.Red,
                fontSize = 12.sp
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                val numero = precioInput.toDoubleOrNull()

                if (numero == null) {
                    error = "Ingrese un número válido"
                } else {
                    lista.add(
                        0,
                        Precio(
                            tipo = tipo,
                            precio = numero,
                            fecha = "Hoy",
                            nota = null
                        )
                    )
                    onBack()
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = VerdeAccent)
        ) {
            Text("Guardar precio", color = Color.White)
        }
    }
}