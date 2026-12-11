package com.tamogr.fprecursos.ui.screens

// Importamos los elementos que necesitamos para organizar la pantalla.
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tamogr.fprecursos.ui.theme.FondoGeneral
// Importamos la lista de familias profesionales.
import com.tamogr.fprecursos.data.familiasProfesionales

// Importamos el componente que utilizaremos para mostrar las tarjetas.
import androidx.compose.material3.Card

// Permite que la tarjeta ocupe todo el ancho de la pantalla.
import androidx.compose.foundation.layout.fillMaxWidth
// Permite establecer el color de fondo.
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.tamogr.fprecursos.ui.theme.Blanco
import com.tamogr.fprecursos.ui.theme.TextoPrincipal
import com.tamogr.fprecursos.ui.theme.TextoSecundario
// Permite organizar elementos uno al lado del otro.
import androidx.compose.foundation.layout.Row
// Permite alinear los elementos verticalmente.
import androidx.compose.ui.Alignment
// Importamos el icono de una flecha hacia la derecha.
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
// Permite mostrar iconos en la pantalla.
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import com.tamogr.fprecursos.ui.theme.VerdePetroleo
// Importamos el modelo de datos de las familias profesionales.
import com.tamogr.fprecursos.data.Familia
// Importamos el botón y la fila para organizar la cabecera.
import androidx.compose.material3.IconButton
import androidx.compose.foundation.layout.Row

// Importamos el icono de volver.
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.ui.res.stringResource
import com.tamogr.fprecursos.R





// Creamos la pantalla que mostrará las familias profesionales.
@Composable
fun PantallaFamilias(alSeleccionarFamilia: (Familia) -> Unit,alVolver: () -> Unit) {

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

            // Creamos el botón para volver a la pantalla de Inicio.
            IconButton(
                onClick = {
                    // Ejecutamos la acción de volver.
                    alVolver()
                }
            ) {

                // Mostramos la flecha hacia atrás.
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Volver a Inicio",
                    tint = VerdePetroleo
                )
            }

            // Mostramos el título principal de la pantalla.
            Text(
                text = stringResource(R.string.titulo_familias),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = TextoPrincipal
            )
        }
        // Dejamos espacio entre el título y la descripción.
        Spacer(modifier = Modifier.height(8.dp))

        // Explicamos al usuario qué puede hacer en esta sección.
        Text(
            text = stringResource(R.string.descripcion_familias),
            fontSize = 14.sp,
            color = TextoSecundario
        )

        // Separamos la descripción de la tarjeta.
        Spacer(modifier = Modifier.height(20.dp))

        // Recorremos la lista para mostrar cada familia profesional.
        familiasProfesionales.forEach { familia ->

            // Creamos una tarjeta blanca con las esquinas redondeadas.
            Card(
                // Permitimos que el usuario pueda pulsar sobre la tarjeta.
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        // Comunicamos qué familia ha seleccionado el usuario.
                        alSeleccionarFamilia(familia)
                    },
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Blanco
                )
            ) {

                // Organizamos la información de la familia en vertical.
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    // Organizamos el nombre y la flecha en una misma fila.
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        // Mostramos el icono y el nombre de la familia.
                        Text(
                            text = "${familia.icono} ${familia.nombre}",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextoPrincipal,
                            modifier = Modifier.weight(1f)
                        )

                        // Mostramos una flecha para indicar que se puede acceder.
                        Icon(
                            imageVector = Icons.Default.ArrowForward,
                            contentDescription = "Consultar ciclos formativos",
                            tint = VerdePetroleo
                        )
                    }

                    // Mostramos una descripción con un tamaño más pequeño.
                    Text(
                        text = familia.descripcion,
                        fontSize = 14.sp,
                        color = TextoSecundario
                    )
                    // Separamos el nombre de la descripción.
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }

            // Dejamos espacio entre las tarjetas.
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}