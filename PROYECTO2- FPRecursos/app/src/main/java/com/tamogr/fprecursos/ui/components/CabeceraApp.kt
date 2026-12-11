package com.tamogr.fprecursos.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tamogr.fprecursos.ui.theme.VerdeOscuro
import com.tamogr.fprecursos.ui.theme.TextoSecundario
import com.tamogr.fprecursos.R

@Composable
fun CabeceraApp() {

    // Colocamos los elementos de la cabecera uno al lado del otro.
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {

        // Reservamos un espacio cuadrado para la futura imagen del logotipo.
        // Más adelante sustituiremos este espacio por nuestra imagen.
        androidx.compose.foundation.layout.Box(
            modifier = Modifier.size(55.dp)
        )

        // Agrupamos el nombre y el eslogan en una columna.
        Column {

            // Mostramos el nombre de nuestra aplicación.
            Text(
                text = stringResource(R.string.nombre_app_cabecera),
                color = VerdeOscuro,
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold
            )

            // Mostramos el eslogan debajo del nombre.
            Text(
                text = stringResource(R.string.eslogan_app),
                color = TextoSecundario,
                fontSize = 12.sp
            )
        }
    }
}