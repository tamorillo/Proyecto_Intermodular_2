package com.tamogr.fprecursos.ui.screens

// Importamos el modelo de los recursos educativos.
import com.tamogr.fprecursos.data.Recurso

// Importamos los elementos necesarios de Jetpack Compose.
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tamogr.fprecursos.ui.theme.Blanco
import com.tamogr.fprecursos.ui.theme.VerdePetroleo
// Importamos el icono de flecha hacia atrás.
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
// Importamos los componentes para crear el botón.
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.ui.text.font.FontWeight
import com.tamogr.fprecursos.ui.theme.TextoPrincipal
// Importamos los elementos para organizar la fila.
import androidx.compose.foundation.layout.Row
import androidx.compose.ui.Alignment
// Importamos los colores de nuestra aplicación.
import com.tamogr.fprecursos.ui.theme.TextoPrincipal



// Mostramos los recursos educativos de un módulo.
@Composable
fun PantallaListaRecursos(
    // Recibimos el nombre del módulo seleccionado.
    nombreModulo: String,

    // Recibimos los recursos relacionados con ese módulo.
    recursos: List<Recurso>,

    // Acción para volver a la lista de módulos.
    alVolver: () -> Unit,

    // Acción para seleccionar un recurso y consultar sus detalles.
    alSeleccionarRecurso: (Recurso) -> Unit
) {
    // Organizamos los elementos de la pantalla en vertical.
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {


// Creamos una fila para colocar el botón de volver y el texto.
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Botón para regresar a la lista de módulos.
            IconButton(
                onClick = {
                    // Ejecutamos la acción de volver.
                    alVolver()
                }
            ) {
                // Mostramos el icono de flecha hacia atrás.
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Volver a los módulos",
                    tint = VerdePetroleo
                )
            }

            // Mostramos el texto junto a la flecha.
            Text(
                text = "Módulos",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = TextoPrincipal
            )
        }



        // Mostramos el nombre del módulo.
        Text(
            text = nombreModulo,
            fontSize = 24.sp,
            color = VerdePetroleo,
            style = MaterialTheme.typography.titleLarge
        )

        // Explicamos el contenido de la pantalla.
        Text(
            text = "Recursos educativos disponibles",
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        // Añadimos separación antes de las tarjetas.
        Spacer(modifier = Modifier.size(20.dp))

        // Comprobamos si el módulo tiene recursos.
        if (recursos.isEmpty()) {

            // Informamos de que todavía no hay recursos disponibles.
            Text(
                text = "Todavía no hay recursos disponibles para este módulo.",
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

        } else {

            // Mostramos los recursos en una lista desplazable.
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Recorremos todos los recursos recibidos.
                items(recursos) { recurso ->

                    // Creamos una tarjeta para cada recurso.
                    Card(
                        onClick = {
                            // Enviamos el recurso seleccionado.
                            alSeleccionarRecurso(recurso)
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Blanco
                        )
                    ) {
                        // Organizamos la información del recurso.
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {
                            // Mostramos el título del recurso.
                            Text(
                                text = recurso.titulo,
                                color = VerdePetroleo,
                                style = MaterialTheme.typography.titleMedium
                            )

                            // Indicamos el tipo de material.
                            Text(
                                text = recurso.tipo,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                style = MaterialTheme.typography.labelMedium
                            )

                            // Mostramos una breve descripción.
                            Text(
                                text = recurso.descripcion,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }
        }
    }
}