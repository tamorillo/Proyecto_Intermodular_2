package com.tamogr.fprecursos.ui.components

// Importamos los elementos que necesitamos para organizar la barra.
import androidx.compose.foundation.background
// Permite detectar los toques del usuario.
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Folder
// Colores que utilizaremos en la barra.
import com.tamogr.fprecursos.ui.theme.Blanco
import com.tamogr.fprecursos.ui.theme.VerdeOscuro
import com.tamogr.fprecursos.ui.theme.TextoSecundario
// Permite colocar el icono dentro de un espacio.
import androidx.compose.foundation.layout.Box
// Permite definir el tamaño del espacio del icono.
import androidx.compose.foundation.layout.size
// Permite redondear las esquinas del fondo.
import androidx.compose.foundation.shape.RoundedCornerShape
// Permite centrar el icono dentro del espacio.
import androidx.compose.ui.Alignment
import com.tamogr.fprecursos.ui.theme.VerdeSeleccionado
// Permite guardar un estado que se mantiene mientras la pantalla está activa.
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
// Permite leer y modificar el valor del estado.
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue



// Composable que representa la barra de navegación inferior.
@Composable
fun BarraNavegacionInferior() {

    // Guardamos qué opción de navegación está seleccionada.
    // Al iniciar la aplicación, la opción seleccionada será Inicio.
    var opcionSeleccionada by remember {
        mutableStateOf("Inicio")
    }

    // Organizamos las tres opciones horizontalmente.
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Blanco)
            .padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {


        // Primera opción: Inicio.
        OpcionNavegacion(
            titulo = "Inicio",
            icono = Icons.Default.Home,
            seleccionada = opcionSeleccionada == "Inicio",
                    alPulsar = {
                // Marcamos Inicio como opción seleccionada.
                opcionSeleccionada = "Inicio"
            }
        )

        // Segunda opción: Módulos.
        OpcionNavegacion(
            titulo = "Módulos",
            icono = Icons.Default.School,
            seleccionada = opcionSeleccionada == "Módulos",
                    alPulsar = {
                // Marcamos Módulos como opción seleccionada.
                opcionSeleccionada = "Módulos"
            }
        )

        // Tercera opción: Recursos.
        OpcionNavegacion(
            titulo = "Recursos",
            icono = Icons.Default.Folder,
            seleccionada = opcionSeleccionada == "Recursos",
            alPulsar = {
                // Marcamos Recursos como opción seleccionada.
                opcionSeleccionada = "Recursos"
            }
        )
    }
}

// Composable reutilizable para representar cada opción.
@Composable
private fun OpcionNavegacion(
    titulo: String,
    icono: ImageVector,
    seleccionada: Boolean,

    // Recibe la acción que se ejecutará al pulsar la opción.
    alPulsar: () -> Unit
) {

    // Elegimos el color según si la opción está seleccionada.
    val color = if (seleccionada) VerdeOscuro else TextoSecundario

    // Colocamos el icono encima del texto.
    Column(
        modifier = Modifier.clickable {
            // Ejecutamos la acción recibida al pulsar.
            alPulsar()
        },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Creamos un espacio cuadrado para el icono.
        Box(
            modifier = Modifier
                .size(42.dp)
                .background(
                    // Aplicamos verde claro si está seleccionada.
                    color = if (seleccionada) VerdeSeleccionado else Color.Transparent,
                    shape = RoundedCornerShape(12.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            // Mostramos el icono centrado.
            Icon(
                imageVector = icono,
                contentDescription = titulo,
                tint = color
            )
        }

        // Mostramos el nombre debajo del icono.
        Text(
            text = titulo,
            color = color,
            fontSize = 12.sp
        )
    }
}