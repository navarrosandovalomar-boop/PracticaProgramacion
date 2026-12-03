
package navarro.omar.practicaprogramacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import navarro.omar.practicaprogramacion.ui.theme.PracticaProgramacionTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            PracticaProgramacionTheme {

                var nombre by remember { mutableStateOf("") }
                var ciudad by remember { mutableStateOf("") }
                var edad by remember { mutableStateOf("") }

                FichaPersona(
                    nombre = nombre,
                    ciudad = ciudad,
                    edad = edad,
                    onNombreChange = { nombre = it },
                    onCiudadChange = { ciudad = it },
                    onEdadChange = { edad = it }
                )
            }
        }
    }
}



