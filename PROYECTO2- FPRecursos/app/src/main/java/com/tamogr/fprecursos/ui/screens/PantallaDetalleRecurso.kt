package com.tamogr.fprecursos.ui.screens

// Importamos los elementos necesarios para organizar la pantalla.
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size

// Importamos los iconos y elementos visuales.
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text

// Importamos las herramientas de Jetpack Compose.
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Importamos el modelo de datos de los recursos.
import com.tamogr.fprecursos.data.Recurso

// Importamos los colores de la aplicación.
import com.tamogr.fprecursos.ui.theme.TextoPrincipal
import com.tamogr.fprecursos.ui.theme.VerdePetroleo

// Importamos la herramienta para abrir enlaces externos.
import android.content.Intent
import android.net.Uri

// Importamos el botón de Jetpack Compose.
import androidx.compose.material3.Button

// Nos permite acceder al contexto de Android.
import androidx.compose.ui.platform.LocalContext

// Mostramos los detalles del recurso educativo seleccionado.
@Composable
fun PantallaDetalleRecurso(
    // Recibimos el recurso que ha seleccionado el usuario.
    recurso: Recurso,

    // Recibimos el nombre del módulo al que pertenece.
    nombreModulo: String,

    // Recibimos el nombre del ciclo formativo.
    nombreCiclo: String,

    // Acción para volver a la lista de recursos.
    alVolver: () -> Unit,

) {
    // Obtenemos el contexto necesario para abrir enlaces externos.
    val contexto = LocalContext.current

    // Organizamos los elementos de la pantalla en vertical.
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        // Creamos una fila para colocar el botón de volver y el título.
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Botón para regresar a la lista de recursos.
            IconButton(
                onClick = {
                    // Ejecutamos la acción de volver.
                    alVolver()
                }
            ) {
                // Mostramos la flecha hacia atrás.
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Volver a los recursos",
                    tint = VerdePetroleo
                )
            }

            // Indicamos a qué pantalla podemos volver.
            Text(
                text = "Recursos",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = TextoPrincipal
            )
        }

        // Mostramos el título del recurso.
        Text(
            text = recurso.titulo,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = VerdePetroleo
        )

        // Añadimos separación.
        Spacer(modifier = Modifier.size(16.dp))

        // Mostramos el tipo de material.
        Text(
            text = "Tipo de recurso: ${recurso.tipo}",
            fontSize = 16.sp,
            color = TextoPrincipal
        )

        // Añadimos separación.
        Spacer(modifier = Modifier.size(12.dp))

        // Mostramos la descripción completa del recurso.
        Text(
            text = "Descripción",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = VerdePetroleo
        )

        Text(
            text = recurso.descripcion,
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        // Añadimos separación.
        Spacer(modifier = Modifier.size(20.dp))

        // Mostramos el módulo al que pertenece el recurso.
        Text(
            text = "Módulo: $nombreModulo",
            fontSize = 16.sp,
            color = TextoPrincipal
        )

        // Mostramos el ciclo formativo al que pertenece.
        Text(
            text = "Ciclo formativo: $nombreCiclo",
            fontSize = 16.sp,
            color = TextoPrincipal
        )
        // Añadimos separación antes del botón.
        Spacer(modifier = Modifier.size(24.dp))

        // Creamos un botón para abrir el recurso educativo.
        Button(
            onClick = {
                // Creamos una acción para abrir el enlace del recurso.
                val intent = Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse(recurso.enlace)
                )

                // Ejecutamos la acción para abrir el enlace.
                contexto.startActivity(intent)
            }
        ) {
            // Mostramos el texto del botón.
            Text(text = "Abrir recurso")
        }
    }
}