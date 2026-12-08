package com.tamogr.fprecursos.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tamogr.fprecursos.ui.theme.Blanco
import com.tamogr.fprecursos.ui.theme.TextoPrincipal
import com.tamogr.fprecursos.ui.theme.TextoSecundario
// Permite detectar cuando el usuario pulsa sobre la tarjeta.
import androidx.compose.foundation.clickable

// La tarjeta recibe también una función que se ejecuta al pulsarla.
@Composable
fun TarjetaCiclo(
    nivel: String,
    nombre: String,
    icono: ImageVector,
    colorIcono: Color,
    alSeleccionar: () -> Unit
) {

    // Creamos la tarjeta blanca con las esquinas redondeadas.
    // Creamos una tarjeta blanca que responde al pulsarla.
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                // Ejecutamos la función recibida cuando se pulsa la tarjeta.
                alSeleccionar()
            },
        color = Blanco,
        shape = RoundedCornerShape(16.dp)
    ) {

        // Colocamos todos los elementos en horizontal.
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Creamos un recuadro de color para el icono.
            Surface(
                color = colorIcono,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.size(44.dp)
            ) {

                // Mostramos el icono centrado dentro del recuadro.
                Icon(
                    imageVector = icono,
                    contentDescription = null,
                    modifier = Modifier.padding(11.dp),
                    tint = TextoPrincipal
                )
            }

            // Dejamos una separación entre el icono y los textos.
            Spacer(modifier = Modifier.size(12.dp))

            // Agrupamos el nivel y el nombre del ciclo.
            Column {

                // Mostramos el nivel formativo.
                Text(
                    text = nivel,
                    color = TextoSecundario,
                    fontSize = 10.sp
                )

                // Mostramos el nombre del ciclo.
                Text(
                    text = nombre,
                    color = TextoPrincipal,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            // Empujamos la flecha hacia el extremo derecho.
            Spacer(modifier = Modifier.weight(1f))

            // Mostramos una flecha para indicar que hay más información.
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = "Ver ciclo",
                tint = TextoSecundario
            )
        }
    }
}