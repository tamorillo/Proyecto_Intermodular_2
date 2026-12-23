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
import androidx.compose.foundation.background

// Importamos el botón de Jetpack Compose.
import androidx.compose.material3.Button

// Nos permite acceder al contexto de Android.
import androidx.compose.ui.platform.LocalContext

// Mostramos los detalles del recurso educativo seleccionado.
// Importamos los elementos necesarios para organizar la pantalla.
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.graphics.Color
import com.tamogr.fprecursos.ui.theme.Blanco
import com.tamogr.fprecursos.ui.theme.TextoSecundario
import com.tamogr.fprecursos.ui.theme.VerdeSeleccionado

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
    alVolver: () -> Unit
) {
    // Obtenemos el contexto necesario para abrir enlaces externos.
    val contexto = LocalContext.current

    // Organizamos los elementos de la pantalla en vertical.
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        // Creamos la cabecera con el botón para volver.
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Botón para regresar a la lista de recursos.
            IconButton(onClick = { alVolver() }) {
                // Mostramos la flecha hacia atrás.
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Volver a los recursos",
                    tint = VerdePetroleo
                )
            }

            // Indicamos el nombre de la sección.
            Text(
                text = "Recursos",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = TextoPrincipal
            )
        }

        // Añadimos separación debajo de la cabecera.
        Spacer(modifier = Modifier.size(35.dp))

        // Creamos una tarjeta blanca para agrupar la información.
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = Blanco
            )
        ) {
            // Organizamos el contenido de la tarjeta en vertical.
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {

                // Mostramos el título del recurso.
                Text(
                    text = recurso.titulo,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = VerdePetroleo
                )

                // Mostramos el tipo de recurso en una etiqueta.
                Text(
                    text = recurso.tipo,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = VerdePetroleo,
                    modifier = Modifier
                        .background(
                            color = VerdeSeleccionado,
                            shape = RoundedCornerShape(50.dp)
                        )
                        .padding(
                            horizontal = 14.dp,
                            vertical = 6.dp
                        )
                )

                // Indicamos el apartado de descripción.
                Text(
                    text = "Descripción",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = VerdePetroleo
                )

                // Mostramos la explicación del recurso.
                Text(
                    text = recurso.descripcion,
                    fontSize = 16.sp,
                    color = TextoPrincipal
                )

                // Separamos la descripción de los datos académicos.
                Spacer(modifier = Modifier.size(4.dp))

                // Mostramos el módulo al que pertenece.
                Text(
                    text = "Módulo",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextoSecundario
                )

                Text(
                    text = nombreModulo,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TextoPrincipal
                )

                // Mostramos el ciclo formativo al que pertenece.
                Text(
                    text = "Ciclo formativo",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextoSecundario
                )

                Text(
                    text = nombreCiclo,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TextoPrincipal
                )
            }
        }

        // Añadimos separación antes del botón.
        Spacer(modifier = Modifier.size(24.dp))

        // Creamos un botón destacado para abrir el recurso.
        Button(
            onClick = {
                // Creamos una acción para abrir el enlace.
                val intent = Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse(recurso.enlace)
                )

                // Ejecutamos la acción para abrir el recurso.
                contexto.startActivity(intent)
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = VerdePetroleo
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            // Mostramos el texto del botón.
            Text(
                text = "Abrir recurso",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White
            )
        }
    }
}