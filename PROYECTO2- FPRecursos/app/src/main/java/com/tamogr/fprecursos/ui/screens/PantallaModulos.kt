package com.tamogr.fprecursos.ui.screens

// Elementos para organizar la pantalla.
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState

// Componentes visuales de Compose.
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text

// Herramientas de diseño.
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Datos y colores de nuestra aplicación.
import com.tamogr.fprecursos.data.Ciclo
import com.tamogr.fprecursos.data.Modulo
import com.tamogr.fprecursos.ui.theme.FondoGeneral
import com.tamogr.fprecursos.ui.theme.TextoPrincipal
import com.tamogr.fprecursos.ui.theme.TextoSecundario
import com.tamogr.fprecursos.ui.theme.VerdePetroleo
// Componente para crear tarjetas.
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
// Forma de las esquinas de las tarjetas.
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.res.stringResource
// Color blanco para las tarjetas.
import com.tamogr.fprecursos.ui.theme.Blanco
import com.tamogr.fprecursos.R


// Creamos la pantalla que mostrará los módulos de un ciclo.
@Composable
fun PantallaModulos(
    // Recibimos el ciclo que ha seleccionado el usuario.
    ciclo: Ciclo,

    // Recibimos la lista de módulos de ese ciclo.
    modulos: List<Modulo>,

    // Indicamos qué hacer cuando el usuario quiera volver.
    alVolver: () -> Unit
) {

    // Organizamos los elementos de la pantalla en vertical.
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(FondoGeneral)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        // Creamos una fila para colocar el botón de volver y el título.
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Botón para regresar al listado de ciclos.
            IconButton(
                onClick = {
                    // Ejecutamos la acción de volver.
                    alVolver()
                }
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Volver a los ciclos",
                    tint = VerdePetroleo
                )
            }

            // Mostramos el nombre del ciclo seleccionado.
            Text(
                text = ciclo.nombre,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold,
                color = TextoPrincipal
            )
        }

        // Dejamos un espacio debajo de la cabecera.
        Spacer(modifier = Modifier.height(8.dp))

        // Explicamos qué información encontrará el usuario.
        Text(
            text = stringResource(R.string.descripcion_modulos),
            fontSize = 14.sp,
            color = TextoSecundario
        )

        // Separamos la descripción de los módulos.
        Spacer(modifier = Modifier.height(24.dp))

        // Mostramos el título del primer curso.
        Text(
            text = stringResource(R.string.titulo_primer_curso),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = VerdePetroleo
        )

        // Dejamos espacio antes de mostrar los módulos.
        Spacer(modifier = Modifier.height(12.dp))

        // Recorremos los módulos para mostrar solamente los de primero.
        modulos.filter { modulo -> modulo.curso == 1 }.forEach { modulo ->

            // Creamos una tarjeta para cada módulo.
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Blanco
                )
            ) {
                // Organizamos la información del módulo en vertical.
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    // Mostramos el nombre del módulo.
                    Text(
                        text = modulo.nombre,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextoPrincipal
                    )

                    // Separamos el nombre de la descripción.
                    Spacer(modifier = Modifier.height(6.dp))

                    // Explicamos qué se aprende en el módulo.
                    Text(
                        text = modulo.descripcion,
                        fontSize = 14.sp,
                        color = TextoSecundario
                    )

                    // Separamos la descripción de los datos adicionales.
                    Spacer(modifier = Modifier.height(10.dp))

                    // Mostramos las horas y los recursos disponibles.
                    Text(
                        text = "${modulo.horas} horas · ${modulo.numeroRecursos} recursos",
                        fontSize = 12.sp,
                        color = VerdePetroleo
                    )
                }
            }

            // Dejamos espacio entre las tarjetas.
            Spacer(modifier = Modifier.height(12.dp))
        }

        // Mostramos el título del segundo curso.
        Text(
            text = stringResource(R.string.titulo_segundo_curso),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = VerdePetroleo
        )

        // Dejamos espacio debajo del título.
        Spacer(modifier = Modifier.height(12.dp))

        // Recorremos los módulos para mostrar solamente los de segundo.
        modulos.filter { modulo -> modulo.curso == 2 }.forEach { modulo ->

            // Creamos una tarjeta para cada módulo.
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Blanco
                )
            ) {
                // Organizamos la información del módulo en vertical.
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    // Mostramos el nombre del módulo.
                    Text(
                        text = modulo.nombre,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextoPrincipal
                    )

                    // Separamos el nombre de la descripción.
                    Spacer(modifier = Modifier.height(6.dp))

                    // Mostramos la descripción del módulo.
                    Text(
                        text = modulo.descripcion,
                        fontSize = 14.sp,
                        color = TextoSecundario
                    )

                    // Separamos la descripción de los datos adicionales.
                    Spacer(modifier = Modifier.height(10.dp))

                    // Mostramos las horas y los recursos disponibles.
                    Text(
                        text = "${modulo.horas} horas · ${modulo.numeroRecursos} recursos",
                        fontSize = 12.sp,
                        color = VerdePetroleo
                    )
                }
            }

            // Dejamos espacio entre las tarjetas.
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

