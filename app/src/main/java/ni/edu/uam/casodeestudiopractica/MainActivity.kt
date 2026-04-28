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
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import ni.edu.uam.casodeestudiopractica.ui.theme.CasodeEstudioPracticaTheme
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.Dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Mantener inmersive (opcional)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        val controller = WindowInsetsControllerCompat(window, window.decorView)
        controller.hide(WindowInsetsCompat.Type.navigationBars())
        controller.systemBarsBehavior =
            WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE

        setContent {
            CasodeEstudioPracticaTheme {
                MainScreen()
            }
        }
    }

    override fun onResume() {
        super.onResume()
        WindowCompat.setDecorFitsSystemWindows(window, false)
        val controller = WindowInsetsControllerCompat(window, window.decorView)
        controller.hide(WindowInsetsCompat.Type.navigationBars())
        controller.systemBarsBehavior =
            WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
    }
}

@Composable
fun MainScreen() {
    // 0 = Home, 1 = Perfil
    var selectedIndex by remember { mutableStateOf(1) } // por defecto mostramos Perfil

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color(0xFFACC0E6),
        bottomBar = {
            NavigationBar(
                containerColor = Color(0xFF59599C)
            ) {
                NavigationBarItem(
                    selected = selectedIndex == 0,
                    onClick = { selectedIndex = 0 },
                    icon = {
                        Icon(
                            painter = painterResource(id = R.drawable.casa1),
                            contentDescription = "Casa",
                            modifier = Modifier.size(28.dp),
                            tint = Color.Unspecified // usa los colores del drawable
                        )
                    },
                    label = { Text("Casa") }
                )

                NavigationBarItem(
                    selected = selectedIndex == 1,
                    onClick = { selectedIndex = 1 },
                    icon = {
                        Icon(
                            imageVector = Icons.Filled.Person,
                            contentDescription = "Perfil",
                            modifier = Modifier.size(28.dp),
                            tint = Color.White
                        )
                    },
                    label = { Text("Perfil") }
                )
            }
        }
    ) { innerPadding ->
        when (selectedIndex) {
            0 -> HomeScreen(innerPadding)    // pantalla en blanco
            1 -> PerfilContent(innerPadding) // tarjeta de perfil
        }
    }
}

@Composable
fun HomeScreen(innerPadding: PaddingValues) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding) // evita solapamiento con la bottom bar
            .verticalScroll(scrollState)
            .padding(16.dp) // padding general del contenido
    ) {
        // Contenedor 1
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(Color.White)
                .padding(16.dp)
        ) {
            Column {
                // Fila superior: nombre y foto de perfil al lado
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Kenneth Blandon",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.Black
                    )

                    Image(
                        painter = painterResource(id = R.drawable.oip),
                        contentDescription = "Perfil",
                        modifier = Modifier
                            .size(48.dp)
                            .clip(androidx.compose.foundation.shape.CircleShape),
                        contentScale = ContentScale.Crop
                    )
                }

                Spacer(modifier = Modifier.size(12.dp))

                // Imagen de vacaciones + descripción
                Image(
                    painter = painterResource(id = R.drawable.vacaciones1),
                    contentDescription = "Vacaciones 1",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.size(8.dp))

                Text(
                    text = "Felices vacaciones",
                    fontSize = 14.sp,
                    color = Color.Black
                )
            }
        }

        Spacer(modifier = Modifier.size(16.dp))

        // Contenedor 2
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(Color.White)
                .padding(16.dp)
        ) {
            Column {
                // Fila superior: nombre y foto de perfil al lado
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Kenneth Blandon",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.Black
                    )

                    Image(
                        painter = painterResource(id = R.drawable.oip),
                        contentDescription = "Perfil",
                        modifier = Modifier
                            .size(48.dp)
                            .clip(androidx.compose.foundation.shape.CircleShape),
                        contentScale = ContentScale.Crop
                    )
                }

                Spacer(modifier = Modifier.size(12.dp))

                // Segunda imagen de vacaciones + descripción
                Image(
                    painter = painterResource(id = R.drawable.vacaciones2),
                    contentDescription = "Vacaciones 2",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.size(8.dp))

                Text(
                    text = "Yey, al fin",
                    fontSize = 14.sp,
                    color = Color.Black
                )
            }
        }

        Spacer(modifier = Modifier.size(32.dp)) // espacio final
    }
}

@Composable
fun PerfilContent(innerPadding: PaddingValues) {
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
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(6.dp) // espacios pequeños
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {
                Icon(
                    imageVector = Icons.Filled.Person,
                    contentDescription = "Icono de usuario",
                    tint = Color.Black
                )

                Spacer(modifier = Modifier.size(8.dp))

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
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(Color(0xFFA6449F))
            ) {
                Text("Seguir")
            }
            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(Color(0xFFA6449F))
            ) {
                Text("Mensaje")
            }
            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(Color(0xFFA6449F))
            ) {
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

@Preview(showBackground = true)
@Composable
fun PerfilScreenPreview() {
    CasodeEstudioPracticaTheme {
        MainScreen()
    }
}