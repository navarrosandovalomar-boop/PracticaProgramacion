package navarro.omar.practicaprogramacion

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun EstudianteScreen() {

    var nombre by remember { mutableStateOf("Omar Navarro") }
    var codigo by remember { mutableStateOf("223359766") }
    var carrera by remember { mutableStateOf("Ingeniería en Electronica y Computación") }
    var semestre by remember { mutableStateOf("8° semestre") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3F4F6))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Ficha de estudiante",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp))

        FichaEstudiante(
            nombre = nombre,
            codigo = codigo,
            carrera = carrera,
            semestre = semestre
        )
    }
}

@Composable
fun FichaEstudiante(
    nombre: String,
    codigo: String,
    carrera: String,
    semestre: String
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Column(
            modifier = Modifier.padding(24.dp)
        ) {

            Text(
                text = "Información académica",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text("Nombre")
            Text(nombre, color = Color.Gray)

            Spacer(modifier = Modifier.height(16.dp))

            Text("Código")
            Text(codigo, color = Color.Gray)

            Spacer(modifier = Modifier.height(16.dp))

            Text("Carrera")
            Text(carrera, color = Color.Gray)

            Spacer(modifier = Modifier.height(16.dp))

            Text("Semestre")
            Text(semestre, color = Color.Gray)
        }
    }
}
