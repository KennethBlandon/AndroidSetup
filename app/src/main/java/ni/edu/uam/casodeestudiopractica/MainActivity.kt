package ni.edu.uam.casodeestudiopractica

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ni.edu.uam.casodeestudiopractica.ui.theme.CasodeEstudioPracticaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CasodeEstudioPracticaTheme {
                PerfilScreen()
            }
        }
    }
}

@Composable
fun PerfilScreen() {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color(0xFFACC0E6)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color(0xFFACC0E6))
                .padding(20.dp) // padding general
        ) {
            Text(
                text = "Tarjeta de Perfil",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1B2775)
            )

            Spacer(modifier = Modifier.size(50.dp))

            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center // centra la imagen horizontalmente
            ) {
                Image(
                    painter = painterResource(id = R.drawable.oip),
                    contentDescription = "Foto de perfil",
                    modifier = Modifier
                        .size(120.dp) // tamaño fijo
                        .clip(androidx.compose.foundation.shape.CircleShape),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.size(40.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp) // espacios pequeños
            ) {
                Row(
                    modifier = Modifier.wrapContentWidth(),
                    verticalAlignment = Alignment.CenterVertically, // centrado vertical
                    horizontalArrangement = Arrangement.spacedBy(8.dp) // espacio entre icono y nombre
                ) {
                    Icon(
                        imageVector = Icons.Filled.Person,
                        contentDescription = "Icono de usuario",
                        tint = Color.Black
                    )
                    Text(
                        text = "Kenneth Blandon",
                        color = Color.Black,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Text(
                    text = "Estudiante de Ingeniería en Sistemas",
                    color = Color.Black,
                    fontSize = 14.sp
                )
                Text(
                    text = "Interesado en desarrollo Android con Compose",
                    color = Color.Black,
                    fontSize = 14.sp
                )
            }

            Spacer(modifier = Modifier.size(24.dp))


            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly, // distribuye a lo ancho
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(onClick = { /* TODO */ }, colors = ButtonDefaults.buttonColors(Color(0xFFA6449F))) {
                    Text("Seguir")
                }
                Button(onClick = { /* TODO */ },colors = ButtonDefaults.buttonColors(Color(0xFFA6449F))) {
                    Text("Mensaje")
                }
                Button(onClick = { /* TODO */ },colors = ButtonDefaults.buttonColors(Color(0xFFA6449F))) {
                    Text("Compartir")
                }
            }
            Spacer(modifier = Modifier.size(24.dp))

            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.vac),
                    contentDescription = "Imagen vac",
                    modifier = Modifier.size(180.dp),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.size(8.dp))

            Text(
                text = "Me gusta la playa",
                color = Color.Black,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

        }
    }
}

@Preview(showBackground = true)
@Composable
fun PerfilScreenPreview() {
    CasodeEstudioPracticaTheme {
        PerfilScreen()
    }
}
