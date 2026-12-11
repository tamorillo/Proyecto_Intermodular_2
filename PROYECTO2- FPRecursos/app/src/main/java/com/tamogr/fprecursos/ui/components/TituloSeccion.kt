package com.tamogr.fprecursos.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.tamogr.fprecursos.ui.theme.TextoPrincipal
import com.tamogr.fprecursos.ui.theme.TextoSecundario
import com.tamogr.fprecursos.R

@Composable
fun TituloSeccion(numeroCiclos: Int) {

    // Colocamos el título y el contador en una misma fila.
    Row(
        modifier = Modifier.fillMaxWidth(),

        // Separamos el título y el contador hacia los extremos.
        horizontalArrangement = Arrangement.SpaceBetween,

        // Centramos ambos elementos verticalmente.
        verticalAlignment = Alignment.CenterVertically
    ) {

        // Mostramos el título de la sección.
        Text(
            text = stringResource(R.string.titulo_ciclos_destacados),
            color = TextoPrincipal,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold
        )

        // Mostramos el número de ciclos disponibles.
        Text(
            // Mostramos el número actualizado de ciclos.
            text = stringResource(R.string.numero_ciclos, numeroCiclos),
            color = TextoSecundario,
            fontSize = 12.sp
        )
    }
}