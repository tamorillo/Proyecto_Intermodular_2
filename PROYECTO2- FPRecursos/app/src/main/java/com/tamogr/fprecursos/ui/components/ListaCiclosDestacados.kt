package com.tamogr.fprecursos.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tamogr.fprecursos.data.Ciclo
// Permite mostrar textos en pantalla.
import androidx.compose.material3.Text
import androidx.compose.ui.res.stringResource
import com.tamogr.fprecursos.R

// Permite configurar el tamaño del texto.
import androidx.compose.ui.unit.sp


// Recibimos la lista de ciclos y una función para comunicar la selección.
@Composable
fun ListaCiclosDestacados(
    ciclos: List<Ciclo>,
    alSeleccionarCiclo: (Ciclo) -> Unit
) {

    // Comprobamos si la lista de ciclos está vacía.
    if (ciclos.isEmpty()) {

        // Mostramos un mensaje cuando no hay coincidencias.
        Text(
            text = stringResource(R.string.sin_ciclos_encontrados),
            color = com.tamogr.fprecursos.ui.theme.TextoSecundario,
            fontSize = 14.sp
        )

    } else {

        // Agrupamos todas las tarjetas en una columna.
        Column {

            // Recorremos la lista para mostrar cada ciclo.
            ciclos.forEach { ciclo ->

                // Mostramos la tarjeta y comunicamos qué ciclo se ha seleccionado.
                TarjetaCiclo(
                    nivel = ciclo.nivel,
                    nombre = ciclo.nombre,
                    icono = ciclo.icono,
                    colorIcono = ciclo.colorIcono,
                    alSeleccionar = {
                        alSeleccionarCiclo(ciclo)
                    }
                )

                // Dejamos una separación entre las tarjetas.
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}
