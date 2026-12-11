package com.tamogr.fprecursos.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tamogr.fprecursos.ui.theme.VerdePetroleo
import com.tamogr.fprecursos.ui.theme.Blanco
// Permite utilizar los textos guardados en strings.xml.
import androidx.compose.ui.res.stringResource

// Permite acceder a los recursos de la aplicación.
import com.tamogr.fprecursos.R

@Composable
fun TarjetaBienvenida() {

    // Creamos una superficie que ocupará todo el ancho disponible.
    Surface(
        modifier = Modifier.fillMaxWidth(),

        // Aplicamos el color verde petróleo de nuestra paleta.
        color = VerdePetroleo,

        // Redondeamos las esquinas de la tarjeta.
        shape = RoundedCornerShape(24.dp)
    ) {

        // Organizamos los tres textos verticalmente.
        Column(
            modifier = Modifier.padding(20.dp)
        ) {

            // Texto introductorio de la tarjeta.
            Text(
                text = stringResource(R.string.bienvenida_intro),
                color = Blanco,
                fontSize = 12.sp
            )

            // Título principal de bienvenida.
            Text(
                text = stringResource(R.string.bienvenida_titulo),
                color = Blanco,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 8.dp)
            )

            // Descripción que explica el objetivo de la aplicación.
            Text(
                text = stringResource(R.string.bienvenida_descripcion),
                color = Blanco,
                fontSize = 13.sp,
                modifier = Modifier.padding(top = 6.dp)
            )
        }
    }
}