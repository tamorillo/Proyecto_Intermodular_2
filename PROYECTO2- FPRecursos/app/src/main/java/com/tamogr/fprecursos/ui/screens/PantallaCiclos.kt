package com.tamogr.fprecursos.ui.screens

// Importamos los elementos necesarios para organizar la pantalla.
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tamogr.fprecursos.data.Ciclo
// Importamos los colores que utilizaremos en la pantalla.
import com.tamogr.fprecursos.ui.theme.FondoGeneral
import com.tamogr.fprecursos.ui.theme.TextoPrincipal
import com.tamogr.fprecursos.ui.theme.TextoSecundario
// Importamos la lista de ciclos formativos que ya tenemos creada.
import com.tamogr.fprecursos.data.ciclosDestacados
// Importamos los elementos para organizar y mostrar las tarjetas.
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.ui.Alignment
import androidx.compose.foundation.shape.RoundedCornerShape

// Importamos los componentes visuales de Material 3.
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults

// Importamos los colores de las tarjetas.
import com.tamogr.fprecursos.ui.theme.Blanco
import com.tamogr.fprecursos.ui.theme.VerdePetroleo
// Importamos el componente que permite mostrar los iconos.
import androidx.compose.material3.Icon

// Importamos el icono de una flecha hacia atrás.
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack

// Importamos el componente de botón.
import androidx.compose.material3.IconButton
import androidx.compose.ui.res.stringResource
import com.tamogr.fprecursos.ui.theme.VerdeSeleccionado

// Permite acceder a los recursos de la aplicación.
import com.tamogr.fprecursos.R


@Composable
fun PantallaCiclos(ciclos: List<Ciclo>,cicloSeleccionado: Ciclo?,alVolver: () -> Unit,alSeleccionarCiclo: (Ciclo) -> Unit) {

    // Organizamos los elementos de la pantalla en vertical.
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FondoGeneral)
            .padding(20.dp)
    ) {

        // Organizamos el botón de volver y el título en una misma fila.
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Creamos el botón para regresar a las familias profesionales.
            IconButton(
                onClick = {
                    // Ejecutamos la acción de volver.
                    alVolver()
                }
            ) {

                // Mostramos la flecha hacia atrás.
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Volver a familias profesionales",
                    tint = VerdePetroleo
                )
            }

            // Mostramos el título principal de la pantalla.
            Text(
                text = stringResource(R.string.titulo_ciclos_formativos),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = TextoPrincipal
            )
        }

        // Dejamos espacio entre el título y la descripción.
        Spacer(modifier = Modifier.height(8.dp))

        // Explicamos al usuario qué encontrará en esta pantalla.
        Text(
            text = stringResource(R.string.descripcion_ciclos_formativos),
            fontSize = 14.sp,
            color = TextoSecundario
        )

        // Recorremos la lista para mostrar todos los ciclos recibidos.
        ciclos.forEach { ciclo ->

            // Creamos una tarjeta blanca para cada ciclo.
            Card(
                // Permitimos que el usuario pueda seleccionar el ciclo.
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        // Comunicamos qué ciclo ha seleccionado el usuario.
                        alSeleccionarCiclo(ciclo)
                    },
                shape = RoundedCornerShape(16.dp),
                // Cambiamos el fondo de la tarjeta si el ciclo está seleccionado.
                colors = CardDefaults.cardColors(
                    containerColor = if (cicloSeleccionado?.id == ciclo.id) {
                        VerdeSeleccionado
                    } else {
                        Blanco
                    }
                )
            ) {

                // Organizamos la información del ciclo en una fila.
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Creamos un recuadro para mostrar el icono del ciclo.
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .background(
                                color = ciclo.colorIcono,
                                shape = RoundedCornerShape(12.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {

                        // Mostramos el icono correspondiente al ciclo.
                        Icon(
                            imageVector = ciclo.icono,
                            contentDescription = null,
                            tint = VerdePetroleo,
                            modifier = Modifier.size(26.dp)
                        )
                    }

                    // Dejamos espacio entre el icono y la información del ciclo.
                    Spacer(modifier = Modifier.width(14.dp))

                    // Mostramos el nombre y el nivel del ciclo.
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {

                        // Mostramos el nombre completo del ciclo.
                        Text(
                            text = ciclo.nombre,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextoPrincipal
                        )

                        // Dejamos un pequeño espacio entre nombre y nivel.
                        Spacer(modifier = Modifier.height(6.dp))

                        // Mostramos el nivel formativo.
                        Text(
                            text = ciclo.nivel,
                            fontSize = 12.sp,
                            color = TextoSecundario
                        )
                    }
                }
            }

            // Separamos las tarjetas entre sí.
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

