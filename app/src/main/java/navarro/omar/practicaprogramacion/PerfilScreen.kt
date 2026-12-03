package navarro.omar.practicaprogramacion


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PerfilScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3F4F6))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // Avatar del usuario
        Box(
            modifier = Modifier
                .size(110.dp)
                .background(
                    Color(0xFF315C81),
                    CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "ON",
                color = Color.White,
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Nombre
        Text(
            text = "Omar Navarro",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF222222)
        )

        Text(
            text = "Estudiante universitario",
            fontSize = 16.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(28.dp))

        // Información del perfil
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text(
                    text = "Información personal",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text("Correo electrónico")
                Text(
                    "omar.navarro@gmail.com",
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text("Ciudad")
                Text(
                    "Teuchitlán, Jalisco",
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text("Carrera")
                Text(
                    "Ingeniería en Electrónica y Computación",
                    color = Color.Gray
                )
            }
        }
    }
}
