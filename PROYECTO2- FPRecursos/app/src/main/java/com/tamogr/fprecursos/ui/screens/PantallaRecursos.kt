
package com.tamogr.fprecursos.ui.screens

// Importamos los modelos de ciclos, módulos y recursos.
import androidx.compose.foundation.background
import com.tamogr.fprecursos.data.Ciclo
import com.tamogr.fprecursos.data.Modulo
// Importamos los elementos necesarios de Jetpack Compose.
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tamogr.fprecursos.ui.theme.Blanco
import com.tamogr.fprecursos.ui.theme.VerdePetroleo
// Importamos el icono de flecha hacia atrás.
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
// Importamos los componentes del botón.
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.ui.text.font.FontWeight
// Importamos el icono de flecha hacia delante.
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.ui.graphics.Color
// Importamos los colores de nuestra aplicación.
import com.tamogr.fprecursos.ui.theme.TextoPrincipal
import com.tamogr.fprecursos.ui.theme.TextoSecundario
import com.tamogr.fprecursos.ui.theme.VerdeSeleccionado


// Mostramos los ciclos disponibles o los módulos del ciclo elegido.
@Composable
fun PantallaRecursos(
    // Recibimos la lista de ciclos formativos.
    ciclos: List<Ciclo>,

    // Recibimos el ciclo que el usuario ha seleccionado.
    cicloSeleccionado: Ciclo?,

    // Recibimos los módulos del ciclo seleccionado.
    modulos: List<Modulo>,

    // Avisamos cuando el usuario selecciona un ciclo.
    alSeleccionarCiclo: (Ciclo) -> Unit,

    // Permitimos volver a la lista de ciclos.
    alVolver: () -> Unit,

    // Avisamos cuando el usuario selecciona un módulo.
    alSeleccionarModulo: (Modulo) -> Unit
) {
    // Organizamos el contenido de la pantalla en vertical.
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        // Si todavía no se ha elegido un ciclo, mostramos los ciclos.
        if (cicloSeleccionado == null) {

            // Mostramos el título de la sección.
            Text(
                text = "Recursos educativos",
                fontSize = 24.sp,
                color = TextoPrincipal,
                fontWeight = FontWeight.Bold,
            )

            // Añadimos una pequeña separación.
            Spacer(modifier = Modifier.size(8.dp))

            // Indicamos qué debe hacer el usuario.
            Text(
                text = "Selecciona un ciclo formativo para consultar sus módulos y encontrar recursos educativos.",
                fontSize = 14.sp,
                color = TextoPrincipal,
                fontWeight = FontWeight.Medium
            )

            // Separamos la explicación de la lista.
            Spacer(modifier = Modifier.size(20.dp))

            // Mostramos los ciclos en una lista desplazable.
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Recorremos todos los ciclos disponibles.
                items(ciclos) { ciclo ->

                    // Creamos una tarjeta para cada ciclo.
                    Card(
                        onClick = {
                            // Enviamos el ciclo seleccionado.
                            alSeleccionarCiclo(ciclo)
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Blanco
                        )
                    ) {
                        // Organizamos el contenido de la tarjeta.
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {

                            // Agrupamos el nombre y el nivel del ciclo.
                            Column(
                                modifier = Modifier.weight(1f)
                            ) {

                                // Mostramos el nombre del ciclo formativo.
                                Text(
                                    text = ciclo.nombre,
                                    color = VerdePetroleo,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )

                                // Separamos el nombre del nivel.
                                Spacer(modifier = Modifier.size(6.dp))

                                // Mostramos el grado formativo.
                                Text(
                                    text = ciclo.nivel,
                                    color = Color(0xFF47766F),
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }

                            // Añadimos una flecha para indicar que se puede pulsar.
                            Icon(
                                imageVector = Icons.Default.ArrowForward,
                                contentDescription = "Consultar ciclo",
                                tint = VerdePetroleo
                            )
                        }

                    }
                }
            }

        } else {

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

                // Mostramos el título de la pantalla.
                Text(
                    text = "Volver a los ciclos",
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextoPrincipal
                )
            }

            // Mostramos el nombre del ciclo seleccionado.
            Text(
                text = cicloSeleccionado.nombre,
                fontSize = 24.sp,
                color = VerdePetroleo,
                style = MaterialTheme.typography.titleLarge
            )

            // Indicamos qué debe hacer el usuario.
            Text(
                text = "Selecciona un módulo para consultar sus recursos.",
                fontSize = 14.sp,
                color = TextoPrincipal,
                fontWeight = FontWeight.Medium
            )

            // Añadimos espacio antes de la lista de módulos.
            Spacer(modifier = Modifier.size(16.dp))

            // Mostramos los módulos del ciclo seleccionado.
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Recorremos todos los módulos recibidos.
                items(modulos) { modulo ->

                    // Creamos una tarjeta para cada módulo.
                    Card(
                        onClick = {
                            // Enviamos el módulo seleccionado.
                            alSeleccionarModulo(modulo)
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Blanco
                        )
                    ) {
                        // Organizamos los datos del módulo dentro de la tarjeta.
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp)
                        ) {

                            // Mostramos el curso en una etiqueta pequeña.
                            Text(
                                text = "${modulo.curso}º CURSO",
                                color = TextoSecundario,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold
                            )

                            // Dejamos espacio antes del nombre del módulo.
                            Spacer(modifier = Modifier.size(6.dp))

                            // Destacamos el nombre del módulo.
                            Text(
                                text = modulo.nombre,
                                color = VerdePetroleo,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )

                            // Separamos el título de la descripción.
                            Spacer(modifier = Modifier.size(10.dp))

                            // Mostramos una explicación breve del módulo.
                            Text(
                                text = modulo.descripcion,
                                color = TextoPrincipal,
                                style = MaterialTheme.typography.bodyMedium
                            )

                            // Separamos la descripción de los datos adicionales.
                            Spacer(modifier = Modifier.size(16.dp))

                            // Agrupamos las horas y los recursos en una misma fila.
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                // Mostramos las horas del módulo.
                                Text(
                                    text = "${modulo.horas} horas",
                                    color = TextoSecundario,
                                    style = MaterialTheme.typography.bodySmall
                                )

                                // Mostramos el número de recursos disponibles.
                                Text(
                                    text = when (modulo.numeroRecursos) {
                                        0 -> "Sin recursos"
                                        1 -> "1 recurso disponible"
                                        else -> "${modulo.numeroRecursos} recursos disponibles"
                                    },
                                    color = VerdePetroleo,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }

                            // Dejamos espacio antes de la indicación final.
                            Spacer(modifier = Modifier.size(12.dp))

                            // Dejamos espacio antes de la indicación final.
                            Spacer(modifier = Modifier.size(16.dp))

                            // Creamos una zona sombreada para indicar que se puede pulsar.
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        color = VerdeSeleccionado,
                                        shape = RoundedCornerShape(10.dp)
                                    )
                                    .padding(vertical = 10.dp),
                                contentAlignment = Alignment.Center
                            ) {

                                // Mostramos el texto centrado dentro de la zona sombreada.
                                Text(
                                    text = "Consultar recursos",
                                    color = VerdePetroleo,
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
