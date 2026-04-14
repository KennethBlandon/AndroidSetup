package ni.edu.uam.materialdesign3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ni.edu.uam.materialdesign3.ui.theme.MaterialDesign3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialDesign3Theme {
                MainScreen()
            }
        }
    }
}

enum class ActivityStatus(val label: String) {
    HECHO("Hecho"),
    PENDIENTE("Pendiente"),
    CANCELADO("Cancelado")
}

data class FutureActivity(
    val titulo: String,
    val fecha: String,
    val descripcion: String,
    val estado: ActivityStatus = ActivityStatus.PENDIENTE
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    var titulo by rememberSaveable { mutableStateOf("") }
    var fecha by rememberSaveable { mutableStateOf("") }
    var descripcion by rememberSaveable { mutableStateOf("") }
    var mensaje by rememberSaveable { mutableStateOf("Registra una actividad futura") }

    val actividades = remember { mutableStateListOf<FutureActivity>() }

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            color = Color.White

        ) {
           Column(
                modifier = Modifier
                     .fillMaxSize()
                     .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)

           ) {
               TopAppBar(
                   title = { Text("Registro de actividades") },
                   colors = TopAppBarDefaults.topAppBarColors(
                       containerColor = Color.White,
                       titleContentColor = MaterialTheme.colorScheme.primary
                   )
               )

               OutlinedTextField(
                   value = titulo,
                   onValueChange = { titulo = it },
                   label = { Text("Actividad") },
                   modifier = Modifier.fillMaxWidth(),
                   singleLine = true
               )

               OutlinedTextField(
                   value = fecha,
                   onValueChange = { fecha = it },
                   label = { Text("Fecha (ej: 30/04/2026)") },
                   modifier = Modifier.fillMaxWidth(),
                   singleLine = true
               )

               OutlinedTextField(
                   value = descripcion,
                   onValueChange = { descripcion = it },
                   label = { Text("Descripcion (opcional)") },
                   modifier = Modifier.fillMaxWidth()
               )

               Button(
                   onClick = {
                       if (titulo.isBlank()) {
                           mensaje = "La actividad es obligatoria"
                       } else {
                           actividades.add(
                               0,
                               FutureActivity(
                                   titulo = titulo.trim(),
                                   fecha = fecha.trim(),
                                   descripcion = descripcion.trim()
                               )
                           )
                           titulo = ""
                           fecha = ""
                           descripcion = ""
                           mensaje = "Actividad registrada"
                       }
                   },
                   modifier = Modifier.fillMaxWidth()
               ) {
                   Text("Agregar actividad")
               }

               Text(
                   text = mensaje,
                   style = MaterialTheme.typography.bodyMedium,
                   color = MaterialTheme.colorScheme.primary
               )

               if (actividades.isEmpty()) {
                   Text(
                       text = "No hay actividades registradas.",
                       style = MaterialTheme.typography.bodyLarge,
                       modifier = Modifier
                           .fillMaxWidth()
                           .padding(top = 12.dp),
                       textAlign = TextAlign.Center
                   )
               } else {
                   LazyColumn(
                       modifier = Modifier.fillMaxSize(),
                       verticalArrangement = Arrangement.spacedBy(10.dp)
                   ) {
                       itemsIndexed(actividades) { index, actividad ->
                           ActivityCard(
                               actividad = actividad,
                               onStatusChange = { nuevoEstado ->
                                   actividades[index] = actividad.copy(estado = nuevoEstado)
                               }
                           )
                       }
                   }
               }
           }
        }
    }
}

@Composable
fun ActivityCard(
    actividad: FutureActivity,
    onStatusChange: (ActivityStatus) -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(text = actividad.titulo, style = MaterialTheme.typography.titleMedium)
            if (actividad.fecha.isNotBlank()) {
                Text(text = "Fecha: ${actividad.fecha}", style = MaterialTheme.typography.bodyMedium)
            }
            if (actividad.descripcion.isNotBlank()) {
                Text(text = actividad.descripcion, style = MaterialTheme.typography.bodyMedium)
            }

            Text(text = "Estado:", style = MaterialTheme.typography.labelLarge)
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                ActivityStatus.entries.forEach { status ->
                    FilterChip(
                        selected = actividad.estado == status,
                        onClick = { onStatusChange(status) },
                        label = { Text(status.label) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(40.dp)
                    )
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    MaterialDesign3Theme {
        MainScreen()
    }
}