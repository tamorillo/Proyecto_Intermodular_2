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
                text = "Todo lo que necesitas para tu FP",
                color = Blanco,
                fontSize = 12.sp
            )

            // Título principal de bienvenida.
            Text(
                text = "Estudia mejor, a tu ritmo",
                color = Blanco,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 8.dp)
            )

            // Descripción que explica el objetivo de la aplicación.
            Text(
                text = "Encuentra módulos, apuntes y recursos para avanzar cada día",
                color = Blanco,
                fontSize = 13.sp,
                modifier = Modifier.padding(top = 6.dp)
            )
        }
    }
}