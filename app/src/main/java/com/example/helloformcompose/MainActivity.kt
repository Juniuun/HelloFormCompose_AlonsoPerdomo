package com.example.helloformcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.helloformcompose.ui.theme.HelloFormComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HelloFormComposeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    HelloForm()
                }
            }
        }
    }
}

@Composable
fun HelloForm() {
    var nombre by rememberSaveable { mutableStateOf("") }
    var mensaje by rememberSaveable { mutableStateOf("") }
    var mostrarImagen by rememberSaveable { mutableStateOf(false)

    }

    val kb = LocalSoftwareKeyboardController.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding( start = 24.dp, end = 24.dp, top = 80.dp, bottom = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        OutlinedTextField(
            value = nombre,
            onValueChange = { nuevoTexto ->
                if (nuevoTexto.length <= 20) {
                    nombre = nuevoTexto
                }
                // Si tiene más de 20 caracteres, no se actualiza 'nombre'
                // por lo que el texto en pantalla no cambia
            },
            label = { Text("Escribe tu nombre", fontSize = 20.sp) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            // Opcional: Cambiar color del borde cuando llega al límite
            isError = nombre.length == 20
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                kb?.hide()
                when {
                    nombre.isBlank() -> {
                        mensaje = "Introduce tu nombre"
                        mostrarImagen = false
                    }
                    nombre.equals("leon", ignoreCase = true) -> {
                        mensaje = "Ay! >_< Hola, $nombre~"
                        mostrarImagen = true
                    }
                    else -> {
                        mensaje = "Hola, $nombre"
                        mostrarImagen = false
                    }
                }
            },
            enabled = nombre.isNotBlank()
        ){
            Text("Saludar", fontSize = 25.sp)
        }

        Spacer(modifier = Modifier.height(24.dp))


        if (mostrarImagen) {
            Image(
                painter = painterResource(id = R.drawable.leon_image),
                contentDescription = "Imagen de Leon",
                modifier = Modifier
                    .size(200.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
        }


        Text(
            text = mensaje,
            fontSize = 25.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

@Preview(showBackground = true)
@Composable
fun HelloFormPreview() {
    HelloFormComposeTheme {
        HelloForm()
    }
}