package com.example.app_contador_cafeina



import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Usamos MaterialTheme directamente sin tema personalizado
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    PantallaCafe()
                }
            }
        }
    }
}

// Composable principal que aplica State Hoisting
@Composable
fun PantallaCafe() {
    // El estado se eleva a este nivel
    var contador by remember { mutableStateOf(0) }

    // Elevamos el estado y las funciones de evento
    ContenedorCafe(
        contador = contador,
        onIncrementar = { contador++ },
        onReiniciar = { contador = 0 }
    )
}

// Composable que recibe el estado como parametro (State Hoisting)
@Composable
fun ContenedorCafe(
    contador: Int,
    onIncrementar: () -> Unit,
    onReiniciar: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Titulo
        Text(
            text = "Contador de Cafe",
            fontSize = 28.sp,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Contador actual con color condicional (reto)
        Text(
            text = "Tazas: $contador",
            fontSize = 48.sp,
            color = if (contador > 10) Color.Red else Color.Unspecified
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Botones
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(onClick = onIncrementar) {
                Text("Anadir taza")
            }

            OutlinedButton(onClick = onReiniciar) {
                Text("Reiniciar")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Mensaje condicional cuando llega a 10 o mas
        if (contador >= 10) {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFFCDD2)
                ),
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "ATENCION: Demasiada cafeina!",
                    fontSize = 20.sp,
                    color = Color.Red,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }

        // Mensaje adicional si supera 10 (reto completado)
        if (contador > 10) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Has superado el limite recomendado",
                fontSize = 14.sp,
                color = Color.Red
            )
        }
    }
}