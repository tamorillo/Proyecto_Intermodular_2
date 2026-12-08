package com.tamogr.fprecursos.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tamogr.fprecursos.data.Ciclo

@Composable
fun ListaCiclosDestacados(
    ciclos: List<Ciclo>
) {

    // Agrupamos todas las tarjetas en una columna.
    Column {

        // Recorremos la lista para mostrar cada ciclo.
        ciclos.forEach { ciclo ->

            // Creamos una tarjeta utilizando los datos del ciclo actual.
            TarjetaCiclo(
                nivel = ciclo.nivel,
                nombre = ciclo.nombre,
                icono = ciclo.icono,
                colorIcono = ciclo.colorIcono
            )

            // Dejamos una separación entre las tarjetas.
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}